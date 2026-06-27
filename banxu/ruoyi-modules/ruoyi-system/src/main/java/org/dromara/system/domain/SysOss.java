package org.dromara.system.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import org.dromara.common.tenant.core.TenantEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * OSS瀵硅薄瀛樺偍瀵硅薄
 *
 * @author Lion Li
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_oss")
public class SysOss extends TenantEntity {

    /**
     * 瀵硅薄瀛樺偍涓婚敭
     */
    @TableId(value = "oss_id")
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
