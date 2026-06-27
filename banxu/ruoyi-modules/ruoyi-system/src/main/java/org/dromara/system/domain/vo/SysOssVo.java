package org.dromara.system.domain.vo;

import org.dromara.common.translation.annotation.Translation;
import org.dromara.common.translation.constant.TransConstant;
import org.dromara.system.domain.SysOss;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * OSS瀵硅薄瀛樺偍瑙嗗浘瀵硅薄 sys_oss
 *
 * @author Lion Li
 */
@Data
@AutoMapper(target = SysOss.class)
public class SysOssVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 瀵硅薄瀛樺偍涓婚敭
     */
    private Long ossId;

    /**
     * 鏂囦欢鍚?
     */
    private String fileName;

    /**
     * 鍘熷悕
     */
    private String originalName;

    /**
     * 鏂囦欢鍚庣紑鍚?
     */
    private String fileSuffix;

    /**
     * URL鍦板潃
     */
    private String url;

    /**
     * 鎵╁睍瀛楁
     */
    private String ext1;

    /**
     * 鍒涘缓鏃堕棿
     */
    private Date createTime;

    /**
     * 涓婁紶浜?
     */
    private Long createBy;

    /**
     * 涓婁紶浜哄悕绉?
     */
    @Translation(type = TransConstant.USER_ID_TO_NAME, mapper = "createBy")
    private String createByName;

    /**
     * 鏈嶅姟鍟?
     */
    private String service;


}
