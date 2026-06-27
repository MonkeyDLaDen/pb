package org.dromara.system.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * 绯荤粺璁块棶璁板綍琛?sys_logininfor
 *
 * @author Lion Li
 */

@Data
@TableName("sys_logininfor")
public class SysLogininfor implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    @TableId(value = "info_id")
    private Long infoId;

    /**
     * 绉熸埛缂栧彿
     */
    private String tenantId;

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
     * 鐧诲綍鐘舵€?0鎴愬姛 1澶辫触
     */
    private String status;

    /**
     * 鐧诲綍IP鍦板潃
     */
    private String ipaddr;

    /**
     * 鐧诲綍鍦扮偣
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
     * 鎻愮ず娑堟伅
     */
    private String msg;

    /**
     * 璁块棶鏃堕棿
     */
    private Date loginTime;

}
