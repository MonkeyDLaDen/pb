package org.dromara.system.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.BaseEntity;

/**
 * 瀵硅薄瀛樺偍閰嶇疆瀵硅薄 sys_oss_config
 *
 * @author Lion Li
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_oss_config")
public class SysOssConfig extends BaseEntity {

    /**
     * 涓婚敭
     */
    @TableId(value = "oss_config_id")
    private Long ossConfigId;

    /**
     * 閰嶇疆key
     */
    private String configKey;

    /**
     * accessKey
     */
    private String accessKey;

    /**
     * 绉橀挜
     */
    private String secretKey;

    /**
     * 妗跺悕绉?
     */
    private String bucketName;

    /**
     * 鍓嶇紑
     */
    private String prefix;

    /**
     * 璁块棶绔欑偣
     */
    private String endpoint;

    /**
     * 鑷畾涔夊煙鍚?
     */
    private String domain;

    /**
     * 鏄惁https锛?鍚?1鏄級
     */
    private String isHttps;

    /**
     * 鍩?
     */
    private String region;

    /**
     * 鏄惁榛樿锛?=鏄?1=鍚︼級
     */
    private String status;

    /**
     * 鎵╁睍瀛楁
     */
    private String ext1;

    /**
     * 澶囨敞
     */
    private String remark;

    /**
     * 妗舵潈闄愮被鍨?0private 1public 2custom)
     */
    private String accessPolicy;
}
