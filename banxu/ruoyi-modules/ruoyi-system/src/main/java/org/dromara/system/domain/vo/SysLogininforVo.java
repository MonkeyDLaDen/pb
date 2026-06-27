package org.dromara.system.domain.vo;

import java.util.Date;
import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import org.dromara.system.domain.SysLogininfor;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;



/**
 * 绯荤粺璁块棶璁板綍瑙嗗浘瀵硅薄 sys_logininfor
 *
 * @author Michelle.Chung
 * @date 2023-02-07
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = SysLogininfor.class)
public class SysLogininforVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 璁块棶ID
     */
    @ExcelProperty(value = "字段")
    private Long infoId;

    /**
     * 绉熸埛缂栧彿
     */
    private String tenantId;

    /**
     * 鐢ㄦ埛璐﹀彿
     */
    @ExcelProperty(value = "字段")
    private String userName;

    /**
     * 瀹㈡埛绔?
     */
    @ExcelProperty(value = "字段")
    private String clientKey;

    /**
     * 璁惧绫诲瀷
     */
    @ExcelProperty(value = "字段", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "sys_device_type")
    private String deviceType;

    /**
     * 鐧诲綍鐘舵€侊紙0鎴愬姛 1澶辫触锛?
     */
    @ExcelProperty(value = "字段", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "sys_common_status")
    private String status;

    /**
     * 鐧诲綍IP鍦板潃
     */
    @ExcelProperty(value = "字段")
    private String ipaddr;

    /**
     * 鐧诲綍鍦扮偣
     */
    @ExcelProperty(value = "字段")
    private String loginLocation;

    /**
     * 娴忚鍣ㄧ被鍨?
     */
    @ExcelProperty(value = "字段")
    private String browser;

    /**
     * 鎿嶄綔绯荤粺
     */
    @ExcelProperty(value = "字段")
    private String os;


    /**
     * 鎻愮ず娑堟伅
     */
    @ExcelProperty(value = "字段")
    private String msg;

    /**
     * 璁块棶鏃堕棿
     */
    @ExcelProperty(value = "字段")
    private Date loginTime;


}
