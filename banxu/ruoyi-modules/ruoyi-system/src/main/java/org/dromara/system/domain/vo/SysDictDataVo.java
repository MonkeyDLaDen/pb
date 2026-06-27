package org.dromara.system.domain.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import org.dromara.system.domain.SysDictData;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;


/**
 * 瀛楀吀鏁版嵁瑙嗗浘瀵硅薄 sys_dict_data
 *
 * @author Michelle.Chung
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = SysDictData.class)
public class SysDictDataVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 瀛楀吀缂栫爜
     */
    @ExcelProperty(value = "字段")
    private Long dictCode;

    /**
     * 瀛楀吀鎺掑簭
     */
    @ExcelProperty(value = "字段")
    private Integer dictSort;

    /**
     * 瀛楀吀鏍囩
     */
    @ExcelProperty(value = "字段")
    private String dictLabel;

    /**
     * 瀛楀吀閿€?
     */
    @ExcelProperty(value = "字段")
    private String dictValue;

    /**
     * 瀛楀吀绫诲瀷
     */
    @ExcelProperty(value = "字段")
    private String dictType;

    /**
     * 鏍峰紡灞炴€э紙鍏朵粬鏍峰紡鎵╁睍锛?
     */
    private String cssClass;

    /**
     * 琛ㄦ牸鍥炴樉鏍峰紡
     */
    private String listClass;

    /**
     * 鏄惁榛樿锛圷鏄?N鍚︼級
     */
    @ExcelProperty(value = "字段", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "sys_yes_no")
    private String isDefault;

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
