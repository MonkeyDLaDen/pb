package org.dromara.system.domain.vo;

import lombok.Data;

/**
 * 涓婁紶瀵硅薄淇℃伅
 *
 * @author Michelle.Chung
 */
@Data
public class SysOssUploadVo {

    /**
     * URL鍦板潃
     */
    private String url;

    /**
     * 鏂囦欢鍚?
     */
    private String fileName;

    /**
     * 瀵硅薄瀛樺偍涓婚敭
     */
    private String ossId;

}
