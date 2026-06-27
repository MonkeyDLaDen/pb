package org.dromara.system.domain.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import org.dromara.system.domain.SysDictType;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;


/**
 * 瀛楀吀绫诲瀷瑙嗗浘瀵硅薄 sys_dict_type
 *
 * @author Michelle.Chung
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = SysDictType.class)
public class SysDictTypeVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 瀛楀吀涓婚敭
     */
    @ExcelProperty(value = "字段")
    private Long dictId;

    /**
     * 瀛楀吀鍚嶇О
     */
    @ExcelProperty(value = "字段")
    private String dictName;

    /**
     * 瀛楀吀绫诲瀷
     */
    @ExcelProperty(value = "字段")
    private String dictType;

    /**
     * 澶囨敞
     */
    @ExcelProperty(value = "字段")
    private String remark;

    /**
     * 鍒涘缓鏃堕棿
     */
    @ExcelProperty(value = "字段")
    private Date createTime;

}
