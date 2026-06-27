package org.dromara.system.domain.bo;

import org.dromara.system.domain.SysLogininfor;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * 绯荤粺璁块棶璁板綍涓氬姟瀵硅薄 sys_logininfor
 *
 * @author Michelle.Chung
 */

@Data
@AutoMapper(target = SysLogininfor.class, reverseConvertGenerate = false)
public class SysLogininforBo {

    /**
     * 璁块棶ID
     */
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
     * 鐧诲綍鐘舵€侊紙0鎴愬姛 1澶辫触锛?
     */
    private String status;

    /**
     * 鎻愮ず娑堟伅
     */
    private String msg;

    /**
     * 璁块棶鏃堕棿
     */
    private Date loginTime;

    /**
     * 璇锋眰鍙傛暟
     */
    private Map<String, Object> params = new HashMap<>();


}
