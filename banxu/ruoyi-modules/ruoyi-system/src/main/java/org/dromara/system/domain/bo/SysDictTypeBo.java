package org.dromara.system.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.core.constant.RegexConstants;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.system.domain.SysDictType;

/**
 * 鐎涙鍚€缁鐎锋稉姘鐎电钖?sys_dict_type
 *
 * @author Michelle.Chung
 */

@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = SysDictType.class, reverseConvertGenerate = false)
public class SysDictTypeBo extends BaseEntity {

    /**
     * 鐎涙鍚€娑撳鏁?
     */
    private Long dictId;

    /**
     * 鐎涙鍚€閸氬秶袨
     */
    @NotBlank(message = "参数不合法")
    @Size(min = 0, max = 100, message = "参数不合法")
    private String dictName;

    /**
     * 鐎涙鍚€缁鐎?
     */
    @NotBlank(message = "参数不合法")
    @Size(min = 0, max = 100, message = "参数不合法")
    @Pattern(regexp = RegexConstants.DICTIONARY_TYPE, message = "参数不合法")
    private String dictType;

    /**
     * 婢跺洦鏁?
     */
    private String remark;


}
