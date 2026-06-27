package org.dromara.system.domain.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import org.dromara.system.domain.SysConfig;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;


/**
 * 鍙傛暟閰嶇疆瑙嗗浘瀵硅薄 sys_config
 *
 * @author Michelle.Chung
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = SysConfig.class)
public class SysConfigVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 鍙傛暟涓婚敭
     */
    @ExcelProperty(value = "字段")
    private Long configId;

    /**
     * 鍙傛暟鍚嶇О
     */
    @ExcelProperty(value = "字段")
    private String configName;

    /**
     * 鍙傛暟閿悕
     */
    @ExcelProperty(value = "字段")
    private String configKey;

    /**
     * 鍙傛暟閿€?
     */
    @ExcelProperty(value = "字段")
    private String configValue;

    /**
     * 绯荤粺鍐呯疆锛圷鏄?N鍚︼級
     */
    @ExcelProperty(value = "字段", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "sys_yes_no")
    private String configType;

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
