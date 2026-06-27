package org.dromara.system.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.dromara.common.core.constant.SystemConstants;
import org.dromara.common.core.xss.Xss;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.system.domain.SysUser;

/**
 * 閻劍鍩涙穱鈩冧紖娑撴艾濮熺€电钖?sys_user
 *
 * @author Michelle.Chung
 */

@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = SysUser.class, reverseConvertGenerate = false)
public class SysUserBo extends BaseEntity {

    /**
     * 閻劍鍩汭D
     */
    private Long userId;

    /**
     * 闁劑妫琁D
     */
    private Long deptId;

    /**
     * 閻劍鍩涚拹锕€褰?
     */
    @Xss(message = "参数不合法")
    @NotBlank(message = "参数不合法")
    @Size(min = 0, max = 30, message = "参数不合法")
    private String userName;

    /**
     * 閻劍鍩涢弰鐢敌?
     */
    @Xss(message = "参数不合法")
    @NotBlank(message = "参数不合法")
    @Size(min = 0, max = 30, message = "参数不合法")
    private String nickName;

    /**
     * 閻劍鍩涚猾璇茬€烽敍鍧皔s_user缁崵绮洪悽銊﹀煕閿?
     */
    private String userType;

    /**
     * 閻劍鍩涢柇顔绢唸
     */
    @Email(message = "参数不合法")
    @Size(min = 0, max = 50, message = "参数不合法")
    private String email;

    /**
     * 閹靛婧€閸欓鐖?
     */
    private String phonenumber;

    /**
     * 閻劍鍩涢幀褍鍩嗛敍?閻?1婵?2閺堫亞鐓￠敍?
     */
    private String sex;

    /**
     * 鐎靛棛鐖?
     */
    private String password;

    /**
     * 鐠愶箑褰块悩鑸碘偓渚婄礄0濮濓絽鐖?1閸嬫粎鏁ら敍?
     */
    private String status;

    /**
     * 婢跺洦鏁?
     */
    private String remark;

    /**
     * 鐟欐帟澹婄紒?
     */
    @Size(min = 1, message = "参数不合法")
    private Long[] roleIds;

    /**
     * 瀹€妞剧秴缂?
     */
    private Long[] postIds;

    /**
     * 閺佺増宓侀弶鍐 瑜版挸澧犵憴鎺曞ID
     */
    private Long roleId;

    /**
     * 閻劍鍩汭D
     */
    private String userIds;

    /**
     * 閹烘帡娅庢稉宥嗙叀鐠囥垻娈戦悽銊﹀煕(瀹搞儰缍斿ù浣烘暏)
     */
    private String excludeUserIds;

    public SysUserBo(Long userId) {
        this.userId = userId;
    }

    public boolean isSuperAdmin() {
        return SystemConstants.SUPER_ADMIN_ID.equals(this.userId);
    }

}
