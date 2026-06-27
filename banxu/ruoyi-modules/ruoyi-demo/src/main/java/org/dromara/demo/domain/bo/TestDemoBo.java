package org.dromara.demo.domain.bo;

import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.demo.domain.TestDemo;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * 娴嬭瘯鍗曡〃涓氬姟瀵硅薄 test_demo
 *
 * @author Lion Li
 * @date 2021-07-26
 */

@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = TestDemo.class, reverseConvertGenerate = false)
public class TestDemoBo extends BaseEntity {

    /**
     * 涓婚敭
     */
    @NotNull(message = "参数不合法", groups = {EditGroup.class})
    private Long id;

    /**
     * 閮ㄩ棬id
     */
    @NotNull(message = "参数不合法", groups = {AddGroup.class, EditGroup.class})
    private Long deptId;

    /**
     * 鐢ㄦ埛id
     */
    @NotNull(message = "参数不合法", groups = {AddGroup.class, EditGroup.class})
    private Long userId;

    /**
     * 鎺掑簭鍙?
     */
    @NotNull(message = "参数不合法", groups = {AddGroup.class, EditGroup.class})
    private Integer orderNum;

    /**
     * key閿?
     */
    @NotBlank(message = "参数不合法", groups = {AddGroup.class, EditGroup.class})
    private String testKey;

    /**
     * 鍊?
     */
    @NotBlank(message = "参数不合法", groups = {AddGroup.class, EditGroup.class})
    private String value;

    /**
     * 鐗堟湰
     */
    private Long version;

}
