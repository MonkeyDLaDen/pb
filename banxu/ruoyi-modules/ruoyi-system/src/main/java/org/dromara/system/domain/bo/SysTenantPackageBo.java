package org.dromara.system.domain.bo;

import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.system.domain.SysTenantPackage;
import io.github.linpeilie.annotations.AutoMapper;
import io.github.linpeilie.annotations.AutoMapping;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import org.dromara.common.mybatis.core.domain.BaseEntity;

/**
 * 缁夌喐鍩涙總妤咁樀娑撴艾濮熺€电钖?sys_tenant_package
 *
 * @author Michelle.Chung
 */

@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = SysTenantPackage.class, reverseConvertGenerate = false)
public class SysTenantPackageBo extends BaseEntity {

    /**
     * 缁夌喐鍩涙總妤咁樀id
     */
    @NotNull(message = "参数不合法", groups = { EditGroup.class })
    private Long packageId;

    /**
     * 婵傛顦甸崥宥囆?
     */
    @NotBlank(message = "参数不合法")
    private String packageName;

    /**
     * 閸忓疇浠堥懣婊冨礋id
     */
    @AutoMapping(target = "menuIds", expression = "java(org.dromara.common.core.utils.StringUtils.joinComma(source.getMenuIds()))")
    private Long[] menuIds;

    /**
     * 婢跺洦鏁?
     */
    private String remark;

    /**
     * 閼挎粌宕熼弽鎴︹偓澶嬪妞よ妲搁崥锕€鍙ч懕鏃€妯夌粈?
     */
    private Boolean menuCheckStrictly;

    /**
     * 閻樿埖鈧緤绱?濮濓絽鐖?1閸嬫粎鏁ら敍?
     */
    private String status;


}
