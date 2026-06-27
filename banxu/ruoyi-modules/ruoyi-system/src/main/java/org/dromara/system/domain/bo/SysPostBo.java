package org.dromara.system.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.system.domain.SysPost;

/**
 * 瀹€妞剧秴娣団剝浼呮稉姘鐎电钖?sys_post
 *
 * @author Michelle.Chung
 */

@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = SysPost.class, reverseConvertGenerate = false)
public class SysPostBo extends BaseEntity {

    /**
     * 瀹€妞剧秴ID
     */
    private Long postId;

    /**
     * 闁劑妫琲d閿涘牆宕熼柈銊╂，閿?
     */
    @NotNull(message = "参数不合法")
    private Long deptId;

    /**
     * 瑜版帒鐫橀柈銊╂，id閿涘牓鍎撮梻銊︾埐閿?
     */
    private Long belongDeptId;

    /**
     * 瀹€妞剧秴缂傛牜鐖?
     */
    @NotBlank(message = "参数不合法")
    @Size(min = 0, max = 64, message = "参数不合法")
    private String postCode;

    /**
     * 瀹€妞剧秴閸氬秶袨
     */
    @NotBlank(message = "参数不合法")
    @Size(min = 0, max = 50, message = "参数不合法")
    private String postName;

    /**
     * 瀹€妞剧秴缁鍩嗙紓鏍垳
     */
    @Size(min = 0, max = 100, message = "参数不合法")
    private String postCategory;

    /**
     * 閺勫墽銇氭い鍝勭碍
     */
    @NotNull(message = "参数不合法")
    private Integer postSort;

    /**
     * 閻樿埖鈧緤绱?濮濓絽鐖?1閸嬫粎鏁ら敍?
     */
    private String status;

    /**
     * 婢跺洦鏁?
     */
    private String remark;

}
