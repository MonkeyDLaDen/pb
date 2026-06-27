package org.dromara.demo.domain.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import cn.idev.excel.annotation.format.DateTimeFormat;
import org.dromara.common.excel.annotation.ExcelNotation;
import org.dromara.common.excel.annotation.ExcelRequired;
import org.dromara.common.translation.annotation.Translation;
import org.dromara.common.translation.constant.TransConstant;
import org.dromara.demo.domain.TestDemo;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;


/**
 * 娴嬭瘯鍗曡〃瑙嗗浘瀵硅薄 test_demo
 *
 * @author Lion Li
 * @date 2021-07-26
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = TestDemo.class)
public class TestDemoVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 涓婚敭
     */
    @ExcelProperty(value = "字段")
    private Long id;

    /**
     * 閮ㄩ棬id
     */
    @ExcelRequired
    @ExcelProperty(value = "字段")
    private Long deptId;

    /**
     * 鐢ㄦ埛id
     */
    @ExcelRequired
    @ExcelProperty(value = "字段", index = 5)
    private Long userId;

    /**
     * 鎺掑簭鍙?
     */
    @ExcelRequired
    @ExcelProperty(value = "字段")
    private Integer orderNum;

    /**
     * key閿?
     */
    @ExcelNotation(value = "娴嬭瘯key")
    @ExcelProperty(value = "字段")
    private String testKey;

    /**
     * 鍊?
     */
    @ExcelNotation(value = "娴嬭瘯value")
    @ExcelProperty(value = "字段")
    private String value;

    /**
     * 鍒涘缓鏃堕棿
     */
    @ExcelRequired
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    @ExcelProperty(value = "字段")
    private Date createTime;

    /**
     * 鍒涘缓浜?
     */
    @ExcelProperty(value = "字段")
    private Long createBy;

    /**
     * 鍒涘缓浜鸿处鍙?
     */
    @Translation(type = TransConstant.USER_ID_TO_NAME, mapper = "createBy")
    @ExcelProperty(value = "字段")
    private String createByName;

    /**
     * 鏇存柊鏃堕棿
     */
    @ExcelProperty(value = "字段")
    private Date updateTime;

    /**
     * 鏇存柊浜?
     */
    @ExcelProperty(value = "字段")
    private Long updateBy;

    /**
     * 鏇存柊浜鸿处鍙?
     */
    @Translation(type = TransConstant.USER_ID_TO_NAME, mapper = "updateBy")
    @ExcelProperty(value = "字段")
    private String updateByName;

    /**
     * 鐗堟湰
     */
    private Long version;

}
