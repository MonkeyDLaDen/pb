package org.dromara.system.domain.vo;

import org.dromara.system.domain.SysClient;
import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;


/**
 * 鎺堟潈绠＄悊瑙嗗浘瀵硅薄 sys_client
 *
 * @author Michelle.Chung
 * @date 2023-05-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = SysClient.class)
public class SysClientVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ExcelProperty(value = "字段")
    private Long id;

    /**
     * 瀹㈡埛绔痠d
     */
    @ExcelProperty(value = "字段")
    private String clientId;

    /**
     * 瀹㈡埛绔痥ey
     */
    @ExcelProperty(value = "字段")
    private String clientKey;

    /**
     * 瀹㈡埛绔閽?
     */
    @ExcelProperty(value = "字段")
    private String clientSecret;

    /**
     * 鎺堟潈绫诲瀷
     */
    @ExcelProperty(value = "字段")
    private List<String> grantTypeList;

    /**
     * 鎺堟潈绫诲瀷
     */
    private String grantType;

    /**
     * 璁惧绫诲瀷
     */
    private String deviceType;

    /**
     * token娲昏穬瓒呮椂鏃堕棿
     */
    @ExcelProperty(value = "字段")
    private Long activeTimeout;

    /**
     * token鍥哄畾瓒呮椂鏃堕棿
     */
    @ExcelProperty(value = "字段")
    private Long timeout;

    /**
     * 鐘舵€侊紙0姝ｅ父 1鍋滅敤锛?
     */
    @ExcelProperty(value = "字段", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "0=正常,1=停用")
    private String status;


}
