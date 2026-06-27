package org.dromara.system.domain.bo;

import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.system.domain.SysOss;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * OSS瀵硅薄瀛樺偍鍒嗛〉鏌ヨ瀵硅薄 sys_oss
 *
 * @author Lion Li
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = SysOss.class, reverseConvertGenerate = false)
public class SysOssBo extends BaseEntity {

    /**
     * ossId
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
     * 鏈嶅姟鍟?
     */
    private String service;

}
