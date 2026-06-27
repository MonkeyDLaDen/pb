package org.dromara.system.domain.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import org.dromara.system.domain.SysTenantPackage;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;


/**
 * 绉熸埛濂楅瑙嗗浘瀵硅薄 sys_tenant_package
 *
 * @author Michelle.Chung
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = SysTenantPackage.class)
public class SysTenantPackageVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 绉熸埛濂楅id
     */
    @ExcelProperty(value = "字段")
    private Long packageId;

    /**
     * 濂楅鍚嶇О
     */
    @ExcelProperty(value = "字段")
    private String packageName;

    /**
     * 鍏宠仈鑿滃崟id
     */
    @ExcelProperty(value = "字段")
    private String menuIds;

    /**
     * 澶囨敞
     */
    @ExcelProperty(value = "字段")
    private String remark;

    /**
     * 鑿滃崟鏍戦€夋嫨椤规槸鍚﹀叧鑱旀樉绀?
     */
    @ExcelProperty(value = "字段")
    private Boolean menuCheckStrictly;

    /**
     * 鐘舵€侊紙0姝ｅ父 1鍋滅敤锛?
     */
    @ExcelProperty(value = "字段", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "0=正常,1=停用")
    private String status;


}
