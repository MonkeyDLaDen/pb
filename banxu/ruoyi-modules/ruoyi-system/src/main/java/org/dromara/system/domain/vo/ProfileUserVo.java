package org.dromara.system.domain.vo;

import lombok.Data;
import org.dromara.common.translation.annotation.Translation;
import org.dromara.common.translation.constant.TransConstant;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;


/**
 * 鐢ㄦ埛淇℃伅瑙嗗浘瀵硅薄 sys_user
 *
 * @author Lion Li
 */
@Data
public class ProfileUserVo implements Serializable {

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
    private String email;

    /**
     * 鎵嬫満鍙风爜
     */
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
     * 鏈€鍚庣櫥褰旾P
     */
    private String loginIp;

    /**
     * 鏈€鍚庣櫥褰曟椂闂?
     */
    private Date loginDate;

    /**
     * 閮ㄩ棬鍚?
     */
    @Translation(type = TransConstant.DEPT_ID_TO_NAME, mapper = "deptId")
    private String deptName;

}
