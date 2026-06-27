package org.dromara.system.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.system.domain.SysTenant;

import java.util.Date;

/**
 * 缁夌喐鍩涙稉姘鐎电钖?sys_tenant
 *
 * @author Michelle.Chung
 */

@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = SysTenant.class, reverseConvertGenerate = false)
public class SysTenantBo extends BaseEntity {

    /**
     * id
     */
    @NotNull(message = "参数不合法", groups = { EditGroup.class })
    private Long id;

    /**
     * 缁夌喐鍩涚紓鏍у娇
     */
    private String tenantId;

    /**
     * 閼辨梻閮存禍?
     */
    @NotBlank(message = "参数不合法")
    private String contactUserName;

    /**
     * 閼辨梻閮撮悽浣冪樈
     */
    @NotBlank(message = "参数不合法", groups = { AddGroup.class, EditGroup.class })
    private String contactPhone;

    /**
     * 娴间椒绗熼崥宥囆?
     */
    @NotBlank(message = "参数不合法")
    private String companyName;

    /**
     * 閻劍鍩涢崥宥忕礄閸掓稑缂撶化鑽ょ埠閻劍鍩涢敍?
     */
    @NotBlank(message = "参数不合法")
    private String username;

    /**
     * 鐎靛棛鐖滈敍鍫濆灡瀵よ櫣閮寸紒鐔烘暏閹村嚖绱?
     */
    @NotBlank(message = "参数不合法")
//    @Pattern(regexp = RegexConstants.PASSWORD, message = "参数不合法", groups = { AddGroup.class })
    private String password;

    /**
     * 缂佺喍绔寸粈鍙ョ窗娣囷紕鏁ゆ禒锝囩垳
     */
    private String licenseNumber;

    /**
     * 閸︽澘娼?
     */
    private String address;

    /**
     * 閸╃喎鎮?
     */
    private String domain;

    /**
     * 娴间椒绗熺粻鈧禒?
     */
    private String intro;

    /**
     * 婢跺洦鏁?
     */
    private String remark;

    /**
     * 缁夌喐鍩涙總妤咁樀缂傛牕褰?
     */
    @NotNull(message = "参数不合法", groups = { AddGroup.class })
    private Long packageId;

    /**
     * 鏉╁洦婀￠弮鍫曟？
     */
    private Date expireTime;

    /**
     * 閻劍鍩涢弫浼村櫤閿?1娑撳秹妾洪崚璁圭礆
     */
    private Long accountCount;

    /**
     * 缁夌喐鍩涢悩鑸碘偓渚婄礄0濮濓絽鐖?1閸嬫粎鏁ら敍?
     */
    private String status;


}
