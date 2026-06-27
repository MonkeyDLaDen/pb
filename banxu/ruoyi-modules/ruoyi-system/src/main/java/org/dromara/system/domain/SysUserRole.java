package org.dromara.system.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 鐢ㄦ埛鍜岃鑹插叧鑱?sys_user_role
 *
 * @author Lion Li
 */

@Data
@TableName("sys_user_role")
public class SysUserRole {

    /**
     * 鐢ㄦ埛ID
     */
    @TableId(type = IdType.INPUT)
    private Long userId;

    /**
     * 瑙掕壊ID
     */
    private Long roleId;

}
