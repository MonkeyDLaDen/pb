package org.dromara.system.domain;

import lombok.Data;

/**
 * 褰撳墠鍦ㄧ嚎浼氳瘽
 *
 * @author Lion Li
 */
@Data
public class SysUserOnline {

    /**
     * 浼氳瘽缂栧彿
     */
    private String tokenId;

    /**
     * 閮ㄩ棬鍚嶇О
     */
    private String deptName;

    /**
     * 鐢ㄦ埛璐﹀彿
     */
    private String userName;

    /**
     * 瀹㈡埛绔?
     */
    private String clientKey;

    /**
     * 璁惧绫诲瀷
     */
    private String deviceType;

    /**
     * 鐧诲綍IP鍦板潃
     */
    private String ipaddr;

    /**
     * 鐧诲綍鍦板潃
     */
    private String loginLocation;

    /**
     * 娴忚鍣ㄧ被鍨?
     */
    private String browser;

    /**
     * 鎿嶄綔绯荤粺
     */
    private String os;

    /**
     * 鐧诲綍鏃堕棿
     */
    private Long loginTime;

}
