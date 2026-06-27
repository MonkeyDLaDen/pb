package org.dromara.system.domain.bo;

import org.dromara.common.log.event.OperLogEvent;
import org.dromara.system.domain.SysOperLog;
import io.github.linpeilie.annotations.AutoMapper;
import io.github.linpeilie.annotations.AutoMappers;
import lombok.Data;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * 鎿嶄綔鏃ュ織璁板綍涓氬姟瀵硅薄 sys_oper_log
 *
 * @author Michelle.Chung
 * @date 2023-02-07
 */

@Data
@AutoMappers({
    @AutoMapper(target = SysOperLog.class, reverseConvertGenerate = false),
    @AutoMapper(target = OperLogEvent.class)
})
public class SysOperLogBo {

    /**
     * 鏃ュ織涓婚敭
     */
    private Long operId;

    /**
     * 绉熸埛缂栧彿
     */
    private String tenantId;

    /**
     * 妯″潡鏍囬
     */
    private String title;

    /**
     * 涓氬姟绫诲瀷锛?鍏跺畠 1鏂板 2淇敼 3鍒犻櫎锛?
     */
    private Integer businessType;

    /**
     * 涓氬姟绫诲瀷鏁扮粍
     */
    private Integer[] businessTypes;

    /**
     * 鏂规硶鍚嶇О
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
     * 璇锋眰URL
     */
    private String operUrl;

    /**
     * 涓绘満鍦板潃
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

    /**
     * 璇锋眰鍙傛暟
     */
    private Map<String, Object> params = new HashMap<>();

}
