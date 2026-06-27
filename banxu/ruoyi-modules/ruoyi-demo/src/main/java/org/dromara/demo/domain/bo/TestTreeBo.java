package org.dromara.demo.domain.bo;

import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.demo.domain.TestTree;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 娴嬭瘯鏍戣〃涓氬姟瀵硅薄 test_tree
 *
 * @author Lion Li
 * @date 2021-07-26
 */

@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = TestTree.class, reverseConvertGenerate = false)
public class TestTreeBo extends BaseEntity {

    /**
     * 涓婚敭
     */
    @NotNull(message = "参数不合法", groups = {EditGroup.class})
    private Long id;

    /**
     * 鐖禝D
     */
    private Long parentId;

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
     * 鏍戣妭鐐瑰悕
     */
    @NotBlank(message = "参数不合法", groups = {AddGroup.class, EditGroup.class})
    private String treeName;

}
