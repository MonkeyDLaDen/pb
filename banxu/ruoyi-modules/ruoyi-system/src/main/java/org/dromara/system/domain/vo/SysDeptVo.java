package org.dromara.system.domain.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import org.dromara.system.domain.SysDept;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 閮ㄩ棬瑙嗗浘瀵硅薄 sys_dept
 *
 * @author Michelle.Chung
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = SysDept.class)
public class SysDeptVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 閮ㄩ棬id
     */
    @ExcelProperty(value = "字段")
    private Long deptId;

    /**
     * 鐖堕儴闂╥d
     */
    private Long parentId;

    /**
     * 鐖堕儴闂ㄥ悕绉?
     */
    private String parentName;

    /**
     * 绁栫骇鍒楄〃
     */
    private String ancestors;

    /**
     * 閮ㄩ棬鍚嶇О
     */
    @ExcelProperty(value = "字段")
    private String deptName;

    /**
     * 閮ㄩ棬绫诲埆缂栫爜
     */
    @ExcelProperty(value = "字段")
    private String deptCategory;

    /**
     * 鏄剧ず椤哄簭
     */
    private Integer orderNum;

    /**
     * 璐熻矗浜篒D
     */
    private Long leader;

    /**
     * 璐熻矗浜?
     */
    @ExcelProperty(value = "字段")
    private String leaderName;

    /**
     * 鑱旂郴鐢佃瘽
     */
    @ExcelProperty(value = "字段")
    private String phone;

    /**
     * 閭
     */
    @ExcelProperty(value = "字段")
    private String email;

    /**
     * 閮ㄩ棬鐘舵€侊紙0姝ｅ父 1鍋滅敤锛?
     */
    @ExcelProperty(value = "字段", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "sys_normal_disable")
    private String status;

    /**
     * 鍒涘缓鏃堕棿
     */
    @ExcelProperty(value = "字段")
    private Date createTime;

    /**
     * 瀛愰儴闂?
     */
    private List<SysDeptVo> children = new ArrayList<>();

}
