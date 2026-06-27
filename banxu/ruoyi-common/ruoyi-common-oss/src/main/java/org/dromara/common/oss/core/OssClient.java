package org.dromara.common.oss.core;

import cn.hutool.core.io.IoUtil;
import cn.hutool.core.util.IdUtil;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.constant.Constants;
import org.dromara.common.core.utils.DateUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.core.utils.file.FileUtils;
import org.dromara.common.oss.constant.OssConstant;
import org.dromara.common.oss.entity.UploadResult;
import org.dromara.common.oss.enums.AccessPolicyType;
import org.dromara.common.oss.exception.OssException;
import org.dromara.common.oss.properties.OssProperties;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.core.async.AsyncResponseTransformer;
import software.amazon.awssdk.core.async.BlockingInputStreamAsyncRequestBody;
import software.amazon.awssdk.core.async.ResponsePublisher;
import software.amazon.awssdk.http.nio.netty.NettyNioAsyncHttpClient;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3AsyncClient;
import software.amazon.awssdk.services.s3.S3Configuration;
import software.amazon.awssdk.services.s3.model.GetObjectResponse;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;
import software.amazon.awssdk.transfer.s3.S3TransferManager;
import software.amazon.awssdk.transfer.s3.model.*;
import software.amazon.awssdk.transfer.s3.progress.LoggingTransferListener;

import java.io.*;
import java.net.URI;
import java.net.URL;
import java.nio.channels.Channels;
import java.nio.channels.WritableByteChannel;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;

/**
 * S3 瀛樺偍鍗忚 鎵€鏈夊吋瀹筍3鍗忚鐨勪簯鍘傚晢鍧囨敮鎸?
 * 闃块噷浜?鑵捐浜?涓冪墰浜?minio
 *
 * @author AprilWind
 */
@Slf4j
public class OssClient {

    /**
     * 鏈嶅姟鍟?
     */
    private final String configKey;

    /**
     * 閰嶇疆灞炴€?
     */
    private final OssProperties properties;

    /**
     * Amazon S3 寮傛瀹㈡埛绔?
     */
    private final S3AsyncClient client;

    /**
     * 鐢ㄤ簬绠＄悊 S3 鏁版嵁浼犺緭鐨勯珮绾у伐鍏?
     */
    private final S3TransferManager transferManager;

    /**
     * AWS S3 棰勭鍚?URL 鐨勭敓鎴愬櫒
     */
    private final S3Presigner presigner;

    /**
     * 鏋勯€犳柟娉?
     *
     * @param configKey     閰嶇疆閿?
     * @param ossProperties Oss閰嶇疆灞炴€?
     */
    public OssClient(String configKey, OssProperties ossProperties) {
        this.configKey = configKey;
        this.properties = ossProperties;
        try {
            // 鍒涘缓 AWS 璁よ瘉淇℃伅
            StaticCredentialsProvider credentialsProvider = StaticCredentialsProvider.create(
                AwsBasicCredentials.create(properties.getAccessKey(), properties.getSecretKey()));

            // MinIO 浣跨敤 HTTPS 闄愬埗浣跨敤鍩熷悕璁块棶锛岀珯鐐瑰～鍩熷悕銆傞渶瑕佸惎鐢ㄨ矾寰勬牱寮忚闂?
            boolean isStyle = !StringUtils.containsAny(properties.getEndpoint(), OssConstant.CLOUD_SERVICE);

            // 鍒涘缓AWS鍩轰簬 Netty 鐨?S3 瀹㈡埛绔?
            this.client = S3AsyncClient.builder()
                .credentialsProvider(credentialsProvider)
                .endpointOverride(URI.create(getEndpoint()))
                .region(of())
                .forcePathStyle(isStyle)
                .httpClient(NettyNioAsyncHttpClient.builder()
                    .connectionTimeout(Duration.ofSeconds(60))
                    .connectionAcquisitionTimeout(Duration.ofSeconds(30))
                    .maxConcurrency(100)
                    .maxPendingConnectionAcquires(1000)
                    .build())
                .build();

            //AWS鍩轰簬 CRT 鐨?S3 AsyncClient 瀹炰緥鐢ㄤ綔 S3 浼犺緭绠＄悊鍣ㄧ殑搴曞眰瀹㈡埛绔?
            this.transferManager = S3TransferManager.builder().s3Client(this.client).build();

            // 鍒涘缓 S3 閰嶇疆瀵硅薄
            S3Configuration config = S3Configuration.builder().chunkedEncodingEnabled(false)
                .pathStyleAccessEnabled(isStyle).build();

            // 鍒涘缓 棰勭鍚?URL 鐨勭敓鎴愬櫒 瀹炰緥锛岀敤浜庣敓鎴?S3 棰勭鍚?URL
            this.presigner = S3Presigner.builder()
                .region(of())
                .credentialsProvider(credentialsProvider)
                .endpointOverride(URI.create(getDomain()))
                .serviceConfiguration(config)
                .build();

        } catch (Exception e) {
            if (e instanceof OssException) {
                throw e;
            }
            throw new OssException("閰嶇疆閿欒! 璇锋鏌ョ郴缁熼厤缃?[" + e.getMessage() + "]");
        }
    }

    /**
     * 涓婁紶鏂囦欢鍒?Amazon S3锛屽苟杩斿洖涓婁紶缁撴灉
     *
     * @param filePath    鏈湴鏂囦欢璺緞
     * @param key         鍦?Amazon S3 涓殑瀵硅薄閿?
     * @param md5Digest   鏈湴鏂囦欢鐨?MD5 鍝堝笇鍊硷紙鍙€夛級
     * @param contentType 鏂囦欢鍐呭绫诲瀷
     * @return UploadResult 鍖呭惈涓婁紶鍚庣殑鏂囦欢淇℃伅
     * @throws OssException 濡傛灉涓婁紶澶辫触锛屾姏鍑鸿嚜瀹氫箟寮傚父
     */
    public UploadResult upload(Path filePath, String key, String md5Digest, String contentType) {
        try {
            // 鏋勫缓涓婁紶璇锋眰瀵硅薄
            FileUpload fileUpload = transferManager.uploadFile(
                x -> {
                    x.source(filePath).putObjectRequest(
                        y -> y.bucket(properties.getBucketName())
                            .key(key)
                            .contentMD5(StringUtils.isNotEmpty(md5Digest) ? md5Digest : null)
                            .contentType(contentType)
                            // 鐢ㄤ簬璁剧疆瀵硅薄鐨勮闂帶鍒跺垪琛紙ACL锛夈€備笉鍚屼簯鍘傚晢瀵笰CL鐨勬敮鎸佸拰瀹炵幇鏂瑰紡鏈夋墍涓嶅悓锛?
                            // 鍥犳鏍规嵁鍏蜂綋鐨勪簯鏈嶅姟鎻愪緵鍟嗭紝浣犲彲鑳介渶瑕佽繘琛屼笉鍚岀殑閰嶇疆锛堣嚜琛屽紑鍚紝闃块噷浜戞湁acl鏉冮檺閰嶇疆锛岃吘璁簯娌℃湁acl鏉冮檺閰嶇疆锛?
                            //.acl(getAccessPolicy().getObjectCannedACL())
                            .build()
                    );
                    if (log.isDebugEnabled()) {
                        x.addTransferListener(LoggingTransferListener.create());
                    }
                }
            );
            // 绛夊緟涓婁紶瀹屾垚骞惰幏鍙栦笂浼犵粨鏋?
            CompletedFileUpload uploadResult = fileUpload.completionFuture().join();
            String eTag = uploadResult.response().eTag();

            // 鎻愬彇涓婁紶缁撴灉涓殑 ETag锛屽苟鏋勫缓涓€涓嚜瀹氫箟鐨?UploadResult 瀵硅薄
            return UploadResult.builder().url(getUrl() + StringUtils.SLASH + key).filename(key).eTag(eTag).build();
        } catch (Exception e) {
            // 鎹曡幏寮傚父骞舵姏鍑鸿嚜瀹氫箟寮傚父
            throw new OssException("涓婁紶鏂囦欢澶辫触锛岃妫€鏌ラ厤缃俊鎭?[" + e.getMessage() + "]");
        } finally {
            // 鏃犺涓婁紶鏄惁鎴愬姛锛屾渶缁堥兘浼氬垹闄や复鏃舵枃浠?
            FileUtils.del(filePath);
        }
    }

    /**
     * 涓婁紶 InputStream 鍒?Amazon S3
     *
     * @param inputStream 瑕佷笂浼犵殑杈撳叆娴?
     * @param key         鍦?Amazon S3 涓殑瀵硅薄閿?
     * @param length      杈撳叆娴佺殑闀垮害
     * @param contentType 鏂囦欢鍐呭绫诲瀷
     * @return UploadResult 鍖呭惈涓婁紶鍚庣殑鏂囦欢淇℃伅
     * @throws OssException 濡傛灉涓婁紶澶辫触锛屾姏鍑鸿嚜瀹氫箟寮傚父
     */
    public UploadResult upload(InputStream inputStream, String key, Long length, String contentType) {
        // 濡傛灉杈撳叆娴佷笉鏄?ByteArrayInputStream锛屽垯灏嗗叾璇诲彇涓哄瓧鑺傛暟缁勫啀鍒涘缓 ByteArrayInputStream
        if (!(inputStream instanceof ByteArrayInputStream)) {
            inputStream = new ByteArrayInputStream(IoUtil.readBytes(inputStream));
        }
        try {
            // 鍒涘缓寮傛璇锋眰浣擄紙length濡傛灉涓虹┖浼氭姤閿欙級
            BlockingInputStreamAsyncRequestBody body = BlockingInputStreamAsyncRequestBody.builder()
                .contentLength(length)
                .subscribeTimeout(Duration.ofSeconds(120))
                .build();

            // 浣跨敤 transferManager 杩涜涓婁紶
            Upload upload = transferManager.upload(
                x -> {
                    x.requestBody(body).putObjectRequest(
                        y -> y.bucket(properties.getBucketName())
                            .key(key)
                            .contentType(contentType)
                            // 鐢ㄤ簬璁剧疆瀵硅薄鐨勮闂帶鍒跺垪琛紙ACL锛夈€備笉鍚屼簯鍘傚晢瀵笰CL鐨勬敮鎸佸拰瀹炵幇鏂瑰紡鏈夋墍涓嶅悓锛?
                            // 鍥犳鏍规嵁鍏蜂綋鐨勪簯鏈嶅姟鎻愪緵鍟嗭紝浣犲彲鑳介渶瑕佽繘琛屼笉鍚岀殑閰嶇疆锛堣嚜琛屽紑鍚紝闃块噷浜戞湁acl鏉冮檺閰嶇疆锛岃吘璁簯娌℃湁acl鏉冮檺閰嶇疆锛?
                            //.acl(getAccessPolicy().getObjectCannedACL())
                            .build()
                    );
                    if (log.isDebugEnabled()) {
                        x.addTransferListener(LoggingTransferListener.create());
                    }
                }
            );

            // 灏嗚緭鍏ユ祦鍐欏叆璇锋眰浣?
            body.writeInputStream(inputStream);

            // 绛夊緟鏂囦欢涓婁紶鎿嶄綔瀹屾垚
            CompletedUpload uploadResult = upload.completionFuture().join();
            String eTag = uploadResult.response().eTag();

            // 鎻愬彇涓婁紶缁撴灉涓殑 ETag锛屽苟鏋勫缓涓€涓嚜瀹氫箟鐨?UploadResult 瀵硅薄
            return UploadResult.builder().url(getUrl() + StringUtils.SLASH + key).filename(key).eTag(eTag).build();
        } catch (Exception e) {
            throw new OssException("涓婁紶鏂囦欢澶辫触锛岃妫€鏌ラ厤缃俊鎭?[" + e.getMessage() + "]");
        }
    }

    /**
     * 涓嬭浇鏂囦欢浠?Amazon S3 鍒颁复鏃剁洰褰?
     *
     * @param path 鏂囦欢鍦?Amazon S3 涓殑瀵硅薄閿?
     * @return 涓嬭浇鍚庣殑鏂囦欢鍦ㄦ湰鍦扮殑涓存椂璺緞
     * @throws OssException 濡傛灉涓嬭浇澶辫触锛屾姏鍑鸿嚜瀹氫箟寮傚父
     */
    public Path fileDownload(String path) {
        // 鏋勫缓涓存椂鏂囦欢
        Path tempFilePath = FileUtils.createTempFile().toPath();
        // 浣跨敤 S3TransferManager 涓嬭浇鏂囦欢
        FileDownload downloadFile = transferManager.downloadFile(
            x -> {
                x.destination(tempFilePath).getObjectRequest(
                    y -> y.bucket(properties.getBucketName())
                        .key(removeBaseUrl(path))
                        .build()
                );
                if (log.isDebugEnabled()) {
                    x.addTransferListener(LoggingTransferListener.create());
                }
            }
        );
        // 绛夊緟鏂囦欢涓嬭浇鎿嶄綔瀹屾垚
        downloadFile.completionFuture().join();
        return tempFilePath;
    }

    /**
     * 涓嬭浇鏂囦欢浠?Amazon S3 鍒?杈撳嚭娴?
     *
     * @param key      鏂囦欢鍦?Amazon S3 涓殑瀵硅薄閿?
     * @param out      杈撳嚭娴?
     * @param consumer 鑷畾涔夊鐞嗛€昏緫
     * @throws OssException 濡傛灉涓嬭浇澶辫触锛屾姏鍑鸿嚜瀹氫箟寮傚父
     */
    public void download(String key, OutputStream out, Consumer<Long> consumer) {
        try {
            this.download(key, consumer).writeTo(out);
        } catch (Exception e) {
            throw new OssException("鏂囦欢涓嬭浇澶辫触锛岄敊璇俊鎭?[" + e.getMessage() + "]");
        }
    }

    /**
     * 涓嬭浇鏂囦欢浠?Amazon S3 鍒?杈撳嚭娴?
     *
     * @param key                   鏂囦欢鍦?Amazon S3 涓殑瀵硅薄閿?
     * @param contentLengthConsumer 鏂囦欢澶у皬娑堣垂鑰呭嚱鏁?
     * @return 鍐欏嚭璁㈤槄鍣?
     * @throws OssException 濡傛灉涓嬭浇澶辫触锛屾姏鍑鸿嚜瀹氫箟寮傚父
     */
    public WriteOutSubscriber<OutputStream> download(String key, Consumer<Long> contentLengthConsumer) {
        try {
            DownloadRequest.TypedBuilder<ResponsePublisher<GetObjectResponse>> typedBuilder = DownloadRequest.builder()
                // 浣跨敤鍙戝竷璁㈤槄杞崲鍣?
                .responseTransformer(AsyncResponseTransformer.toPublisher())
                // 鏂囦欢瀵硅薄
                .getObjectRequest(y -> y.bucket(properties.getBucketName()).key(key).build());
            if (log.isDebugEnabled()) {
                typedBuilder.addTransferListener(LoggingTransferListener.create());
            }

            // 浣跨敤 S3TransferManager 涓嬭浇鏂囦欢
            Download<ResponsePublisher<GetObjectResponse>> publisherDownload = transferManager.download(typedBuilder.build());
            // 鑾峰彇涓嬭浇鍙戝竷璁㈤槄杞崲鍣?
            ResponsePublisher<GetObjectResponse> publisher = publisherDownload.completionFuture().join().result();
            // 鎵ц鏂囦欢澶у皬娑堣垂鑰呭嚱鏁?
            Optional.ofNullable(contentLengthConsumer)
                .ifPresent(lengthConsumer -> lengthConsumer.accept(publisher.response().contentLength()));

            // 鏋勫缓鍐欏嚭璁㈤槄鍣ㄥ璞?
            return out -> {
                // 鍒涘缓鍙啓鍏ョ殑瀛楄妭閫氶亾
                try (WritableByteChannel channel = Channels.newChannel(out)) {
                    // 璁㈤槄鏁版嵁
                    publisher.subscribe(byteBuffer -> {
                        while (byteBuffer.hasRemaining()) {
                            try {
                                channel.write(byteBuffer);
                            } catch (IOException e) {
                                throw new RuntimeException(e);
                            }
                        }
                    }).join();
                }
            };
        } catch (Exception e) {
            throw new OssException("鏂囦欢涓嬭浇澶辫触锛岄敊璇俊鎭?[" + e.getMessage() + "]");
        }
    }

    /**
     * 鍒犻櫎浜戝瓨鍌ㄦ湇鍔′腑鎸囧畾璺緞涓嬫枃浠?
     *
     * @param path 鎸囧畾璺緞
     */
    public void delete(String path) {
        try {
            client.deleteObject(
                x -> x.bucket(properties.getBucketName())
                    .key(removeBaseUrl(path))
                    .build());
        } catch (Exception e) {
            throw new OssException("鍒犻櫎鏂囦欢澶辫触锛岃妫€鏌ラ厤缃俊鎭?[" + e.getMessage() + "]");
        }
    }

    /**
     * 鍒涘缓涓嬭浇璇锋眰鐨勯绛惧悕URL
     *
     * @param objectKey   瀵硅薄KEY
     * @param expiredTime 閾炬帴鎺堟潈鍒版湡鏃堕棿
     */
    public String createPresignedGetUrl(String objectKey, Duration expiredTime) {
        // 浣跨敤 AWS S3 棰勭鍚?URL 鐨勭敓鎴愬櫒 鑾峰彇涓嬭浇瀵硅薄鐨勯绛惧悕 URL
        URL url = presigner.presignGetObject(
                x -> x.signatureDuration(expiredTime)
                    .getObjectRequest(
                        y -> y.bucket(properties.getBucketName())
                            .key(objectKey)
                            .build())
                    .build())
            .url();
        return url.toExternalForm();
    }

    /**
     * 鍒涘缓涓婁紶璇锋眰鐨勯绛惧悕URL
     *
     * @param objectKey   瀵硅薄KEY
     * @param expiredTime 閾炬帴鎺堟潈鍒版湡鏃堕棿
     * @param metadata    鍏冩暟鎹?
     */
    public String createPresignedPutUrl(String objectKey, Duration expiredTime, Map<String, String> metadata) {
        // 浣跨敤 AWS S3 棰勭鍚?URL 鐨勭敓鎴愬櫒 鑾峰彇涓婁紶鏂囦欢瀵硅薄鐨勯绛惧悕 URL
        URL url = presigner.presignPutObject(
                x -> x.signatureDuration(expiredTime)
                    .putObjectRequest(
                        y -> y.bucket(properties.getBucketName())
                            .key(objectKey)
                            .metadata(metadata)
                            .build())
                    .build())
            .url();
        return url.toExternalForm();
    }

    /**
     * 涓婁紶 byte[] 鏁版嵁鍒?Amazon S3锛屼娇鐢ㄦ寚瀹氱殑鍚庣紑鏋勯€犲璞￠敭銆?
     *
     * @param data   瑕佷笂浼犵殑 byte[] 鏁版嵁
     * @param suffix 瀵硅薄閿殑鍚庣紑
     * @return UploadResult 鍖呭惈涓婁紶鍚庣殑鏂囦欢淇℃伅
     * @throws OssException 濡傛灉涓婁紶澶辫触锛屾姏鍑鸿嚜瀹氫箟寮傚父
     */
    public UploadResult uploadSuffix(byte[] data, String suffix, String contentType) {
        return upload(new ByteArrayInputStream(data), getPath(properties.getPrefix(), suffix), Long.valueOf(data.length), contentType);
    }

    /**
     * 涓婁紶 InputStream 鍒?Amazon S3锛屼娇鐢ㄦ寚瀹氱殑鍚庣紑鏋勯€犲璞￠敭銆?
     *
     * @param inputStream 瑕佷笂浼犵殑杈撳叆娴?
     * @param suffix      瀵硅薄閿殑鍚庣紑
     * @param length      杈撳叆娴佺殑闀垮害
     * @return UploadResult 鍖呭惈涓婁紶鍚庣殑鏂囦欢淇℃伅
     * @throws OssException 濡傛灉涓婁紶澶辫触锛屾姏鍑鸿嚜瀹氫箟寮傚父
     */
    public UploadResult uploadSuffix(InputStream inputStream, String suffix, Long length, String contentType) {
        return upload(inputStream, getPath(properties.getPrefix(), suffix), length, contentType);
    }

    /**
     * 涓婁紶鏂囦欢鍒?Amazon S3锛屼娇鐢ㄦ寚瀹氱殑鍚庣紑鏋勯€犲璞￠敭
     *
     * @param file   瑕佷笂浼犵殑鏂囦欢
     * @param suffix 瀵硅薄閿殑鍚庣紑
     * @return UploadResult 鍖呭惈涓婁紶鍚庣殑鏂囦欢淇℃伅
     * @throws OssException 濡傛灉涓婁紶澶辫触锛屾姏鍑鸿嚜瀹氫箟寮傚父
     */
    public UploadResult uploadSuffix(File file, String suffix) {
        return upload(file.toPath(), getPath(properties.getPrefix(), suffix), null, FileUtils.getMimeType(suffix));
    }

    /**
     * 鑾峰彇鏂囦欢杈撳叆娴?
     *
     * @param path 瀹屾暣鏂囦欢璺緞
     * @return 杈撳叆娴?
     */
    public InputStream getObjectContent(String path) throws IOException {
        // 涓嬭浇鏂囦欢鍒颁复鏃剁洰褰?
        Path tempFilePath = fileDownload(path);
        // 鍒涘缓杈撳叆娴?
        InputStream inputStream = Files.newInputStream(tempFilePath);
        // 鍒犻櫎涓存椂鏂囦欢
        FileUtils.del(tempFilePath);
        // 杩斿洖瀵硅薄鍐呭鐨勮緭鍏ユ祦
        return inputStream;
    }

    /**
     * 鑾峰彇 S3 瀹㈡埛绔殑缁堢鐐?URL
     *
     * @return 缁堢鐐?URL
     */
    public String getEndpoint() {
        // 鏍规嵁閰嶇疆鏂囦欢涓殑鏄惁浣跨敤 HTTPS锛岃缃崗璁ご閮?
        String header = getIsHttps();
        // 鎷兼帴鍗忚澶撮儴鍜岀粓绔偣锛屽緱鍒板畬鏁寸殑缁堢鐐?URL
        return header + properties.getEndpoint();
    }

    /**
     * 鑾峰彇 S3 瀹㈡埛绔殑缁堢鐐?URL锛堣嚜瀹氫箟鍩熷悕锛?
     *
     * @return 缁堢鐐?URL
     */
    public String getDomain() {
        // 浠庨厤缃腑鑾峰彇鍩熷悕銆佺粓绔偣銆佹槸鍚︿娇鐢?HTTPS 绛変俊鎭?
        String domain = properties.getDomain();
        String endpoint = properties.getEndpoint();
        String header = getIsHttps();

        // 濡傛灉鏄簯鏈嶅姟鍟嗭紝鐩存帴杩斿洖鍩熷悕鎴栫粓绔偣
        if (StringUtils.containsAny(endpoint, OssConstant.CLOUD_SERVICE)) {
            return StringUtils.isNotEmpty(domain) ? header + domain : header + endpoint;
        }

        // 濡傛灉鏄?MinIO锛屽鐞嗗煙鍚嶅苟杩斿洖
        if (StringUtils.isNotEmpty(domain)) {
            return domain.startsWith(Constants.HTTPS) || domain.startsWith(Constants.HTTP) ? domain : header + domain;
        }

        // 杩斿洖缁堢鐐?
        return header + endpoint;
    }

    /**
     * 鏍规嵁浼犲叆鐨?region 鍙傛暟杩斿洖鐩稿簲鐨?AWS 鍖哄煙
     * 濡傛灉 region 鍙傛暟闈炵┖锛屼娇鐢?Region.of 鏂规硶鍒涘缓骞惰繑鍥炲搴旂殑 AWS 鍖哄煙瀵硅薄
     * 濡傛灉 region 鍙傛暟涓虹┖锛岃繑鍥炰竴涓粯璁ょ殑 AWS 鍖哄煙锛堜緥濡傦紝us-east-1锛夛紝浣滀负骞挎硾鏀寔鐨勫尯鍩?
     *
     * @return 瀵瑰簲鐨?AWS 鍖哄煙瀵硅薄锛屾垨鑰呴粯璁ょ殑骞挎硾鏀寔鐨勫尯鍩燂紙us-east-1锛?
     */
    public Region of() {
        //AWS 鍖哄煙瀛楃涓?
        String region = properties.getRegion();
        // 濡傛灉 region 鍙傛暟闈炵┖锛屼娇鐢?Region.of 鏂规硶鍒涘缓瀵瑰簲鐨?AWS 鍖哄煙瀵硅薄锛屽惁鍒欒繑鍥為粯璁ゅ尯鍩?
        return StringUtils.isNotEmpty(region) ? Region.of(region) : Region.US_EAST_1;
    }

    /**
     * 鑾峰彇浜戝瓨鍌ㄦ湇鍔＄殑URL
     *
     * @return 鏂囦欢璺緞
     */
    public String getUrl() {
        String domain = properties.getDomain();
        String endpoint = properties.getEndpoint();
        String header = getIsHttps();
        // 浜戞湇鍔″晢鐩存帴杩斿洖
        if (StringUtils.containsAny(endpoint, OssConstant.CLOUD_SERVICE)) {
            return header + (StringUtils.isNotEmpty(domain) ? domain : properties.getBucketName() + "." + endpoint);
        }
        // MinIO 鍗曠嫭澶勭悊
        if (StringUtils.isNotEmpty(domain)) {
            // 濡傛灉 domain 浠?"https://" 鎴?"http://" 寮€澶?
            return (domain.startsWith(Constants.HTTPS) || domain.startsWith(Constants.HTTP)) ?
                domain + StringUtils.SLASH + properties.getBucketName() : header + domain + StringUtils.SLASH + properties.getBucketName();
        }
        return header + endpoint + StringUtils.SLASH + properties.getBucketName();
    }

    /**
     * 鐢熸垚涓€涓鍚堢壒瀹氳鍒欑殑銆佸敮涓€鐨勬枃浠惰矾寰勩€傞€氳繃浣跨敤鏃ユ湡銆乁UID銆佸墠缂€鍜屽悗缂€绛夊厓绱犵殑缁勫悎锛岀‘淇濅簡鏂囦欢璺緞鐨勭嫭涓€鏃犱簩鎬?
     *
     * @param prefix 鍓嶇紑
     * @param suffix 鍚庣紑
     * @return 鏂囦欢璺緞
     */
    public String getPath(String prefix, String suffix) {
        // 鐢熸垚uuid
        String uuid = IdUtil.fastSimpleUUID();
        // 鐢熸垚鏃ユ湡璺緞
        String datePath = DateUtils.datePath();
        // 鎷兼帴璺緞
        String path = StringUtils.isNotEmpty(prefix) ?
            prefix + StringUtils.SLASH + datePath + StringUtils.SLASH + uuid : datePath + StringUtils.SLASH + uuid;
        return path + suffix;
    }

    /**
     * 绉婚櫎璺緞涓殑鍩虹URL閮ㄥ垎锛屽緱鍒扮浉瀵硅矾寰?
     *
     * @param path 瀹屾暣鐨勮矾寰勶紝鍖呮嫭鍩虹URL鍜岀浉瀵硅矾寰?
     * @return 鍘婚櫎鍩虹URL鍚庣殑鐩稿璺緞
     */
    public String removeBaseUrl(String path) {
        return path.replace(getUrl() + StringUtils.SLASH, "");
    }

    /**
     * 鏈嶅姟鍟?
     */
    public String getConfigKey() {
        return configKey;
    }

    /**
     * 鑾峰彇鏄惁浣跨敤 HTTPS 鐨勯厤缃紝骞惰繑鍥炵浉搴旂殑鍗忚澶撮儴銆?
     *
     * @return 鍗忚澶撮儴锛屾牴鎹槸鍚︿娇鐢?HTTPS 杩斿洖 "https://" 鎴?"http://"
     */
    public String getIsHttps() {
        return OssConstant.IS_HTTPS.equals(properties.getIsHttps()) ? Constants.HTTPS : Constants.HTTP;
    }

    /**
     * 妫€鏌ラ厤缃槸鍚︾浉鍚?
     */
    public boolean checkPropertiesSame(OssProperties properties) {
        return this.properties.equals(properties);
    }

    /**
     * 鑾峰彇褰撳墠妗舵潈闄愮被鍨?
     *
     * @return 褰撳墠妗舵潈闄愮被鍨媍ode
     */
    public AccessPolicyType getAccessPolicy() {
        return AccessPolicyType.getByType(properties.getAccessPolicy());
    }

}
