package org.dromara.common.oss.properties;

import lombok.Data;

/**
 * OSS瀵硅薄瀛樺偍 閰嶇疆灞炴€?
 *
 * @author Lion Li
 */
@Data
public class OssProperties {

    /**
     * 绉熸埛id
     */
    private String tenantId;

    /**
     * 璁块棶绔欑偣
     */
    private String endpoint;

    /**
     * 鑷畾涔夊煙鍚?
     */
    private String domain;

    /**
     * 鍓嶇紑
     */
    private String prefix;

    /**
     * ACCESS_KEY
     */
    private String accessKey;

    /**
     * SECRET_KEY
     */
    private String secretKey;

    /**
     * 瀛樺偍绌洪棿鍚?
     */
    private String bucketName;

    /**
     * 瀛樺偍鍖哄煙
     */
    private String region;

    /**
     * 鏄惁https锛圷=鏄?N=鍚︼級
     */
    private String isHttps;

    /**
     * 妗舵潈闄愮被鍨?0private 1public 2custom)
     */
    private String accessPolicy;

}
