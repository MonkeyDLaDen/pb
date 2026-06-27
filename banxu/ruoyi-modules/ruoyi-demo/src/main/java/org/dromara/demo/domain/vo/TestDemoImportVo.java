package org.dromara.demo.domain.vo;

import cn.idev.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.dromara.demo.domain.TestDemo;

/**
 * 娴嬭瘯鍗曡〃涓氬姟瀵硅薄 test_demo
 *
 * @author Lion Li
 * @date 2021-07-26
 */
@Data
@AutoMapper(target = TestDemo.class)
public class TestDemoImportVo {

    /**
     * 閮ㄩ棬id
     */
    @NotNull(message = "参数不合法")
    @ExcelProperty(value = "字段")
    private Long deptId;

    /**
     * 鐢ㄦ埛id
     */
    @NotNull(message = "参数不合法")
    @ExcelProperty(value = "字段")
    private Long userId;

    /**
     * 鎺掑簭鍙?
     */
    @NotNull(message = "参数不合法")
    @ExcelProperty(value = "字段")
    private Long orderNum;

    /**
     * key閿?
     */
    @NotBlank(message = "参数不合法")
    @ExcelProperty(value = "字段")
    private String testKey;

    /**
     * 鍊?
     */
    @NotBlank(message = "参数不合法")
    @ExcelProperty(value = "字段")
    private String value;

}
