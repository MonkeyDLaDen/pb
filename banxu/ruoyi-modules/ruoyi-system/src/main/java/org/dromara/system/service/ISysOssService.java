package org.dromara.system.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.bo.SysOssBo;
import org.dromara.system.domain.vo.SysOssVo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.List;

/**
 * 鏂囦欢涓婁紶 鏈嶅姟灞?
 *
 * @author Lion Li
 */
public interface ISysOssService {

    /**
     * 鏌ヨOSS瀵硅薄瀛樺偍鍒楄〃
     *
     * @param sysOss    OSS瀵硅薄瀛樺偍鍒嗛〉鏌ヨ瀵硅薄
     * @param pageQuery 鍒嗛〉鏌ヨ瀹炰綋绫?
     * @return 缁撴灉
     */
    TableDataInfo<SysOssVo> queryPageList(SysOssBo sysOss, PageQuery pageQuery);

    /**
     * 鏍规嵁涓€缁?ossIds 鑾峰彇瀵瑰簲鐨?SysOssVo 鍒楄〃
     *
     * @param ossIds 涓€缁勬枃浠跺湪鏁版嵁搴撲腑鐨勫敮涓€鏍囪瘑闆嗗悎
     * @return 鍖呭惈 SysOssVo 瀵硅薄鐨勫垪琛?
     */
    List<SysOssVo> listByIds(Collection<Long> ossIds);

    /**
     * 鏍规嵁 ossId 浠庣紦瀛樻垨鏁版嵁搴撲腑鑾峰彇 SysOssVo 瀵硅薄
     *
     * @param ossId 鏂囦欢鍦ㄦ暟鎹簱涓殑鍞竴鏍囪瘑
     * @return SysOssVo 瀵硅薄锛屽寘鍚枃浠朵俊鎭?
     */
    SysOssVo getById(Long ossId);

    /**
     * 涓婁紶 MultipartFile 鍒板璞″瓨鍌ㄦ湇鍔★紝骞朵繚瀛樻枃浠朵俊鎭埌鏁版嵁搴?
     *
     * @param file 瑕佷笂浼犵殑 MultipartFile 瀵硅薄
     * @return 涓婁紶鎴愬姛鍚庣殑 SysOssVo 瀵硅薄锛屽寘鍚枃浠朵俊鎭?
     */
    SysOssVo upload(MultipartFile file);

    /**
     * 涓婁紶鏂囦欢鍒板璞″瓨鍌ㄦ湇鍔★紝骞朵繚瀛樻枃浠朵俊鎭埌鏁版嵁搴?
     *
     * @param file 瑕佷笂浼犵殑鏂囦欢瀵硅薄
     * @return 涓婁紶鎴愬姛鍚庣殑 SysOssVo 瀵硅薄锛屽寘鍚枃浠朵俊鎭?
     */
    SysOssVo upload(File file);

    /**
     * 鏂囦欢涓嬭浇鏂规硶锛屾敮鎸佷竴娆℃€т笅杞藉畬鏁存枃浠?
     *
     * @param ossId    OSS瀵硅薄ID
     * @param response HttpServletResponse瀵硅薄锛岀敤浜庤缃搷搴斿ご鍜屽悜瀹㈡埛绔彂閫佹枃浠跺唴瀹?
     */
    void download(Long ossId, HttpServletResponse response) throws IOException;

    /**
     * 鍒犻櫎OSS瀵硅薄瀛樺偍
     *
     * @param ids     OSS瀵硅薄ID涓?
     * @param isValid 鍒ゆ柇鏄惁闇€瑕佹牎楠?
     * @return 缁撴灉
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

}
