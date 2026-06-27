package org.dromara.system.domain.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import org.dromara.system.domain.SysOperLog;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;


/**
 * 鎿嶄綔鏃ュ織璁板綍瑙嗗浘瀵硅薄 sys_oper_log
 *
 * @author Michelle.Chung
 * @date 2023-02-07
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = SysOperLog.class)
public class SysOperLogVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 鏃ュ織涓婚敭
     */
    @ExcelProperty(value = "字段")
    private Long operId;

    /**
     * 绉熸埛缂栧彿
     */
    private String tenantId;

    /**
     * 妯″潡鏍囬
     */
    @ExcelProperty(value = "字段")
    private String title;

    /**
     * 涓氬姟绫诲瀷锛?鍏跺畠 1鏂板 2淇敼 3鍒犻櫎锛?
     */
    @ExcelProperty(value = "字段", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "sys_oper_type")
    private Integer businessType;

    /**
     * 涓氬姟绫诲瀷鏁扮粍
     */
    private Integer[] businessTypes;

    /**
     * 鏂规硶鍚嶇О
     */
    @ExcelProperty(value = "字段")
    private String method;

    /**
     * 璇锋眰鏂瑰紡
     */
    @ExcelProperty(value = "字段")
    private String requestMethod;

    /**
     * 鎿嶄綔绫诲埆锛?鍏跺畠 1鍚庡彴鐢ㄦ埛 2鎵嬫満绔敤鎴凤級
     */
    @ExcelProperty(value = "字段", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "0=正常,1=停用")
    private Integer operatorType;

    /**
     * 鎿嶄綔浜哄憳
     */
    @ExcelProperty(value = "字段")
    private String operName;

    /**
     * 閮ㄩ棬鍚嶇О
     */
    @ExcelProperty(value = "字段")
    private String deptName;

    /**
     * 璇锋眰URL
     */
    @ExcelProperty(value = "字段")
    private String operUrl;

    /**
     * 涓绘満鍦板潃
     */
    @ExcelProperty(value = "字段")
    private String operIp;

    /**
     * 鎿嶄綔鍦扮偣
     */
    @ExcelProperty(value = "字段")
    private String operLocation;

    /**
     * 璇锋眰鍙傛暟
     */
    @ExcelProperty(value = "字段")
    private String operParam;

    /**
     * 杩斿洖鍙傛暟
     */
    @ExcelProperty(value = "字段")
    private String jsonResult;

    /**
     * 鎿嶄綔鐘舵€侊紙0姝ｅ父 1寮傚父锛?
     */
    @ExcelProperty(value = "字段", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "sys_common_status")
    private Integer status;

    /**
     * 閿欒娑堟伅
     */
    @ExcelProperty(value = "字段")
    private String errorMsg;

    /**
     * 鎿嶄綔鏃堕棿
     */
    @ExcelProperty(value = "字段")
    private Date operTime;

    /**
     * 娑堣€楁椂闂?
     */
    @ExcelProperty(value = "字段")
    private Long costTime;
}
