package org.dromara.system.domain;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.dromara.common.core.constant.SystemConstants;
import org.dromara.common.tenant.core.TenantEntity;

import java.util.Date;

/**
 * 鐢ㄦ埛瀵硅薄 sys_user
 *
 * @author Lion Li
 */

@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("sys_user")
public class SysUser extends TenantEntity {

    /**
     * 鐢ㄦ埛ID
     */
    @TableId(value = "user_id")
    private Long userId;

    /**
     * 閮ㄩ棬ID
     */
    private Long deptId;

    /**
     * 鐢ㄦ埛璐﹀彿
     */
    private String userName;

    /**
     * 鐢ㄦ埛鏄电О
     */
    private String nickName;

    /**
     * 鐢ㄦ埛绫诲瀷锛坰ys_user绯荤粺鐢ㄦ埛锛?
     */
    private String userType;

    /**
     * 鐢ㄦ埛閭
     */
    private String email;

    /**
     * 鎵嬫満鍙风爜
     */
    private String phonenumber;

    /**
     * 鐢ㄦ埛鎬у埆
     */
    private String sex;

    /**
     * 鐢ㄦ埛澶村儚
     */
    private Long avatar;

    /**
     * 瀵嗙爜
     */
    @TableField(
        insertStrategy = FieldStrategy.NOT_EMPTY,
        updateStrategy = FieldStrategy.NOT_EMPTY,
        whereStrategy = FieldStrategy.NOT_EMPTY
    )
    private String password;

    /**
     * 璐﹀彿鐘舵€侊紙0姝ｅ父 1鍋滅敤锛?
     */
    private String status;

    /**
     * 鍒犻櫎鏍囧織锛?浠ｈ〃瀛樺湪 1浠ｈ〃鍒犻櫎锛?
     */
    @TableLogic
    private String delFlag;

    /**
     * 鏈€鍚庣櫥褰旾P
     */
    private String loginIp;

    /**
     * 鏈€鍚庣櫥褰曟椂闂?
     */
    private Date loginDate;

    /**
     * 澶囨敞
     */
    private String remark;


    public SysUser(Long userId) {
        this.userId = userId;
    }

    public boolean isSuperAdmin() {
        return SystemConstants.SUPER_ADMIN_ID.equals(this.userId);
    }

}
