package org.dromara.system.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.system.domain.SysDept;

/**
 * 闁劑妫稉姘鐎电钖?sys_dept
 *
 * @author Michelle.Chung
 */

@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = SysDept.class, reverseConvertGenerate = false)
public class SysDeptBo extends BaseEntity {

    /**
     * 闁劑妫琲d
     */
    private Long deptId;

    /**
     * 閻栧爼鍎撮梻鈫朌
     */
    private Long parentId;

    /**
     * 闁劑妫崥宥囆?
     */
    @NotBlank(message = "参数不合法")
    @Size(min = 0, max = 30, message = "参数不合法")
    private String deptName;

    /**
     * 闁劑妫猾璇插焼缂傛牜鐖?
     */
    @Size(min = 0, max = 100, message = "参数不合法")
    private String deptCategory;

    /**
     * 閺勫墽銇氭い鍝勭碍
     */
    @NotNull(message = "参数不合法")
    private Integer orderNum;

    /**
     * 鐠愮喕鐭楁禍?
     */
    private Long leader;

    /**
     * 閼辨梻閮撮悽浣冪樈
     */
    @Size(min = 0, max = 11, message = "参数不合法")
    private String phone;

    /**
     * 闁喚顔?
     */
    @Email(message = "参数不合法")
    @Size(min = 0, max = 50, message = "参数不合法")
    private String email;

    /**
     * 闁劑妫悩鑸碘偓渚婄礄0濮濓絽鐖?1閸嬫粎鏁ら敍?
     */
    private String status;

    /**
     * 瑜版帒鐫橀柈銊╂，id閿涘牓鍎撮梻銊︾埐閿?
     */
    private Long belongDeptId;

}
