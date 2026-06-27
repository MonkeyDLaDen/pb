package org.dromara.system.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import org.dromara.common.tenant.core.TenantEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 瀛楀吀绫诲瀷琛?sys_dict_type
 *
 * @author Lion Li
 */

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_dict_type")
public class SysDictType extends TenantEntity {

    /**
     * 瀛楀吀涓婚敭
     */
    @TableId(value = "dict_id")
    private Long dictId;

    /**
     * 瀛楀吀鍚嶇О
     */
    private String dictName;

    /**
     * 瀛楀吀绫诲瀷
     */
    private String dictType;

    /**
     * 澶囨敞
     */
    private String remark;

}
