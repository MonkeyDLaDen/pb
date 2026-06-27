package org.dromara.system.domain.vo;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.dromara.common.sensitive.annotation.Sensitive;
import org.dromara.common.sensitive.core.SensitiveStrategy;
import org.dromara.common.translation.annotation.Translation;
import org.dromara.common.translation.constant.TransConstant;
import org.dromara.system.domain.SysUser;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;
import java.util.List;


/**
 * 鐢ㄦ埛淇℃伅瑙嗗浘瀵硅薄 sys_user
 *
 * @author Michelle.Chung
 */
@Data
@AutoMapper(target = SysUser.class)
public class SysUserVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 鐢ㄦ埛ID
     */
    private Long userId;

    /**
     * 绉熸埛ID
     */
    private String tenantId;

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
    @Sensitive(strategy = SensitiveStrategy.EMAIL, perms = "system:user:edit")
    private String email;

    /**
     * 鎵嬫満鍙风爜
     */
    @Sensitive(strategy = SensitiveStrategy.PHONE, perms = "system:user:edit")
    private String phonenumber;

    /**
     * 鐢ㄦ埛鎬у埆锛?鐢?1濂?2鏈煡锛?
     */
    private String sex;

    /**
     * 澶村儚鍦板潃
     */
    @Translation(type = TransConstant.OSS_ID_TO_URL)
    private Long avatar;

    /**
     * 瀵嗙爜
     */
    @JsonIgnore
    @JsonProperty
    private String password;

    /**
     * 璐﹀彿鐘舵€侊紙0姝ｅ父 1鍋滅敤锛?
     */
    private String status;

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

    /**
     * 鍒涘缓鏃堕棿
     */
    private Date createTime;

    /**
     * 閮ㄩ棬鍚?
     */
    @Translation(type = TransConstant.DEPT_ID_TO_NAME, mapper = "deptId")
    private String deptName;

    /**
     * 瑙掕壊瀵硅薄
     */
    private List<SysRoleVo> roles;

    /**
     * 瑙掕壊缁?
     */
    private Long[] roleIds;

    /**
     * 宀椾綅缁?
     */
    private Long[] postIds;

    /**
     * 鏁版嵁鏉冮檺 褰撳墠瑙掕壊ID
     */
    private Long roleId;

}
