package org.dromara.system.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 瑙掕壊鍜岃彍鍗曞叧鑱?sys_role_menu
 *
 * @author Lion Li
 */

@Data
@TableName("sys_role_menu")
public class SysRoleMenu {

    /**
     * 瑙掕壊ID
     */
    @TableId(type = IdType.INPUT)
    private Long roleId;

    /**
     * 鑿滃崟ID
     */
    private Long menuId;

}
