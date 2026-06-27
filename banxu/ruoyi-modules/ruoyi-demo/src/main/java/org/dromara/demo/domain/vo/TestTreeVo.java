package org.dromara.demo.domain.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import org.dromara.demo.domain.TestTree;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;


/**
 * 娴嬭瘯鏍戣〃瑙嗗浘瀵硅薄 test_tree
 *
 * @author Lion Li
 * @date 2021-07-26
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = TestTree.class)
public class TestTreeVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 涓婚敭
     */
    private Long id;

    /**
     * 鐖秈d
     */
    @ExcelProperty(value = "字段")
    private Long parentId;

    /**
     * 閮ㄩ棬id
     */
    @ExcelProperty(value = "字段")
    private Long deptId;

    /**
     * 鐢ㄦ埛id
     */
    @ExcelProperty(value = "字段")
    private Long userId;

    /**
     * 鏍戣妭鐐瑰悕
     */
    @ExcelProperty(value = "字段")
    private String treeName;

    /**
     * 鍒涘缓鏃堕棿
     */
    @ExcelProperty(value = "字段")
    private Date createTime;


}
