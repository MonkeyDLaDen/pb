package org.dromara.system.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 瑙掕壊鍜岄儴闂ㄥ叧鑱?sys_role_dept
 *
 * @author Lion Li
 */

@Data
@TableName("sys_role_dept")
public class SysRoleDept {

    /**
     * 瑙掕壊ID
     */
    @TableId(type = IdType.INPUT)
    private Long roleId;

    /**
     * 閮ㄩ棬ID
     */
    private Long deptId;

}
