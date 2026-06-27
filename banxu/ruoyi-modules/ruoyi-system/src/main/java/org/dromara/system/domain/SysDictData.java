package org.dromara.system.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.core.constant.SystemConstants;
import org.dromara.common.tenant.core.TenantEntity;

/**
 * 瀛楀吀鏁版嵁琛?sys_dict_data
 *
 * @author Lion Li
 */

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_dict_data")
public class SysDictData extends TenantEntity {

    /**
     * 瀛楀吀缂栫爜
     */
    @TableId(value = "dict_code")
    private Long dictCode;

    /**
     * 瀛楀吀鎺掑簭
     */
    private Integer dictSort;

    /**
     * 瀛楀吀鏍囩
     */
    private String dictLabel;

    /**
     * 瀛楀吀閿€?
     */
    private String dictValue;

    /**
     * 瀛楀吀绫诲瀷
     */
    private String dictType;

    /**
     * 鏍峰紡灞炴€э紙鍏朵粬鏍峰紡鎵╁睍锛?
     */
    private String cssClass;

    /**
     * 琛ㄦ牸瀛楀吀鏍峰紡
     */
    private String listClass;

    /**
     * 鏄惁榛樿锛圷鏄?N鍚︼級
     */
    private String isDefault;

    /**
     * 澶囨敞
     */
    private String remark;

    public boolean getDefault() {
        return SystemConstants.YES.equals(this.isDefault);
    }

}
