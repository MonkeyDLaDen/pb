package org.dromara.system.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.dromara.common.core.constant.SystemConstants;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.system.domain.SysRole;

/**
 * 鐟欐帟澹婃穱鈩冧紖娑撴艾濮熺€电钖?sys_role
 *
 * @author Michelle.Chung
 */

@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = SysRole.class, reverseConvertGenerate = false)
public class SysRoleBo extends BaseEntity {

    /**
     * 鐟欐帟澹奍D
     */
    private Long roleId;

    /**
     * 鐟欐帟澹婇崥宥囆?
     */
    @NotBlank(message = "参数不合法")
    @Size(min = 0, max = 30, message = "参数不合法")
    private String roleName;

    /**
     * 鐟欐帟澹婇弶鍐鐎涙顑佹稉?
     */
    @NotBlank(message = "参数不合法")
    @Size(min = 0, max = 100, message = "参数不合法")
    private String roleKey;

    /**
     * 閺勫墽銇氭い鍝勭碍
     */
    @NotNull(message = "参数不合法")
    private Integer roleSort;

    /**
     * 閺佺増宓侀懠鍐ㄦ纯閿?閿涙艾鍙忛柈銊︽殶閹诡喗娼堥梽?2閿涙俺鍤滅€规碍鏆熼幑顔芥綀闂?3閿涙碍婀伴柈銊╂，閺佺増宓侀弶鍐 4閿涙碍婀伴柈銊╂，閸欏﹣浜掓稉瀣殶閹诡喗娼堥梽?5閿涙矮绮庨張顑挎眽閺佺増宓侀弶鍐 6閿涙岸鍎撮梻銊ュ挤娴犮儰绗呴幋鏍ㄦ拱娴滅儤鏆熼幑顔芥綀闂勬劧绱?
     */
    private String dataScope;

    /**
     * 閼挎粌宕熼弽鎴︹偓澶嬪妞よ妲搁崥锕€鍙ч懕鏃€妯夌粈?
     */
    private Boolean menuCheckStrictly;

    /**
     * 闁劑妫弽鎴︹偓澶嬪妞よ妲搁崥锕€鍙ч懕鏃€妯夌粈?
     */
    private Boolean deptCheckStrictly;

    /**
     * 鐟欐帟澹婇悩鑸碘偓渚婄礄0濮濓絽鐖?1閸嬫粎鏁ら敍?
     */
    private String status;

    /**
     * 婢跺洦鏁?
     */
    private String remark;

    /**
     * 閼挎粌宕熺紒?
     */
    private Long[] menuIds;

    /**
     * 闁劑妫紒鍕剁礄閺佺増宓侀弶鍐閿?
     */
    private Long[] deptIds;

    public SysRoleBo(Long roleId) {
        this.roleId = roleId;
    }

    public boolean isSuperAdmin() {
        return SystemConstants.SUPER_ADMIN_ID.equals(this.roleId);
    }

}
