package org.dromara.system.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import org.dromara.common.tenant.core.TenantEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 鍙傛暟閰嶇疆琛?sys_config
 *
 * @author Lion Li
 */

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_config")
public class SysConfig extends TenantEntity {

    /**
     * 鍙傛暟涓婚敭
     */
    @TableId(value = "config_id")
    private Long configId;

    /**
     * 鍙傛暟鍚嶇О
     */
    private String configName;

    /**
     * 鍙傛暟閿悕
     */
    private String configKey;

    /**
     * 鍙傛暟閿€?
     */
    private String configValue;

    /**
     * 绯荤粺鍐呯疆锛圷鏄?N鍚︼級
     */
    private String configType;

    /**
     * 澶囨敞
     */
    private String remark;

}
