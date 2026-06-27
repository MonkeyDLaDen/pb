package org.dromara.system.domain.vo;

import java.util.Date;
import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import org.dromara.system.domain.SysTenant;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;


/**
 * 绉熸埛瑙嗗浘瀵硅薄 sys_tenant
 *
 * @author Michelle.Chung
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = SysTenant.class)
public class SysTenantVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ExcelProperty(value = "字段")
    private Long id;

    /**
     * 绉熸埛缂栧彿
     */
    @ExcelProperty(value = "字段")
    private String tenantId;

    /**
     * 鑱旂郴浜?
     */
    @ExcelProperty(value = "字段")
    private String contactUserName;

    /**
     * 鑱旂郴鐢佃瘽
     */
    @ExcelProperty(value = "字段")
    private String contactPhone;

    /**
     * 浼佷笟鍚嶇О
     */
    @ExcelProperty(value = "字段")
    private String companyName;

    /**
     * 缁熶竴绀句細淇＄敤浠ｇ爜
     */
    @ExcelProperty(value = "字段")
    private String licenseNumber;

    /**
     * 鍦板潃
     */
    @ExcelProperty(value = "字段")
    private String address;

    /**
     * 鍩熷悕
     */
    @ExcelProperty(value = "字段")
    private String domain;

    /**
     * 浼佷笟绠€浠?
     */
    @ExcelProperty(value = "字段")
    private String intro;

    /**
     * 澶囨敞
     */
    @ExcelProperty(value = "字段")
    private String remark;

    /**
     * 绉熸埛濂楅缂栧彿
     */
    @ExcelProperty(value = "字段")
    private Long packageId;

    /**
     * 杩囨湡鏃堕棿
     */
    @ExcelProperty(value = "字段")
    private Date expireTime;

    /**
     * 鐢ㄦ埛鏁伴噺锛?1涓嶉檺鍒讹級
     */
    @ExcelProperty(value = "字段")
    private Long accountCount;

    /**
     * 绉熸埛鐘舵€侊紙0姝ｅ父 1鍋滅敤锛?
     */
    @ExcelProperty(value = "字段", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "0=正常,1=停用")
    private String status;


}
