package org.dromara.system.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * 鎿嶄綔鏃ュ織璁板綍琛?oper_log
 *
 * @author Lion Li
 */

@Data
@TableName("sys_oper_log")
public class SysOperLog implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 鏃ュ織涓婚敭
     */
    @TableId(value = "oper_id")
    private Long operId;

    /**
     * 绉熸埛缂栧彿
     */
    private String tenantId;

    /**
     * 鎿嶄綔妯″潡
     */
    private String title;

    /**
     * 涓氬姟绫诲瀷锛?鍏跺畠 1鏂板 2淇敼 3鍒犻櫎锛?
     */
    private Integer businessType;

    /**
     * 璇锋眰鏂规硶
     */
    private String method;

    /**
     * 璇锋眰鏂瑰紡
     */
    private String requestMethod;

    /**
     * 鎿嶄綔绫诲埆锛?鍏跺畠 1鍚庡彴鐢ㄦ埛 2鎵嬫満绔敤鎴凤級
     */
    private Integer operatorType;

    /**
     * 鎿嶄綔浜哄憳
     */
    private String operName;

    /**
     * 閮ㄩ棬鍚嶇О
     */
    private String deptName;

    /**
     * 璇锋眰url
     */
    private String operUrl;

    /**
     * 鎿嶄綔鍦板潃
     */
    private String operIp;

    /**
     * 鎿嶄綔鍦扮偣
     */
    private String operLocation;

    /**
     * 璇锋眰鍙傛暟
     */
    private String operParam;

    /**
     * 杩斿洖鍙傛暟
     */
    private String jsonResult;

    /**
     * 鎿嶄綔鐘舵€侊紙0姝ｅ父 1寮傚父锛?
     */
    private Integer status;

    /**
     * 閿欒娑堟伅
     */
    private String errorMsg;

    /**
     * 鎿嶄綔鏃堕棿
     */
    private Date operTime;

    /**
     * 娑堣€楁椂闂?
     */
    private Long costTime;

}
