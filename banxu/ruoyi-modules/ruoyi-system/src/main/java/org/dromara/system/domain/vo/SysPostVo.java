package org.dromara.system.domain.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import org.dromara.common.translation.annotation.Translation;
import org.dromara.common.translation.constant.TransConstant;
import org.dromara.system.domain.SysPost;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * 宀椾綅淇℃伅瑙嗗浘瀵硅薄 sys_post
 *
 * @author Michelle.Chung
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = SysPost.class)
public class SysPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 宀椾綅ID
     */
    @ExcelProperty(value = "字段")
    private Long postId;

    /**
     * 閮ㄩ棬id
     */
    @ExcelProperty(value = "字段")
    private Long deptId;

    /**
     * 宀椾綅缂栫爜
     */
    @ExcelProperty(value = "字段")
    private String postCode;

    /**
     * 宀椾綅鍚嶇О
     */
    @ExcelProperty(value = "字段")
    private String postName;

    /**
     * 宀椾綅绫诲埆缂栫爜
     */
    @ExcelProperty(value = "字段")
    private String postCategory;

    /**
     * 鏄剧ず椤哄簭
     */
    @ExcelProperty(value = "字段")
    private Integer postSort;

    /**
     * 鐘舵€侊紙0姝ｅ父 1鍋滅敤锛?
     */
    @ExcelProperty(value = "字段", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "sys_normal_disable")
    private String status;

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

    /**
     * 閮ㄩ棬鍚?
     */
    @Translation(type = TransConstant.DEPT_ID_TO_NAME, mapper = "deptId")
    private String deptName;

}
