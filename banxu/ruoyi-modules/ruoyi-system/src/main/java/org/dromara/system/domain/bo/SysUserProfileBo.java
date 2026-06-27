package org.dromara.system.domain.bo;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.dromara.common.core.constant.RegexConstants;
import org.dromara.common.core.xss.Xss;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.sensitive.annotation.Sensitive;
import org.dromara.common.sensitive.core.SensitiveStrategy;

/**
 * 娑擃亙姹夋穱鈩冧紖娑撴艾濮熸径鍕倞
 *
 * @author Michelle.Chung
 */

@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class SysUserProfileBo extends BaseEntity {

    /**
     * 閻劍鍩涢弰鐢敌?
     */
    @Xss(message = "参数不合法")
    @Size(min = 0, max = 30, message = "参数不合法")
    private String nickName;

    /**
     * 閻劍鍩涢柇顔绢唸
     */
    @Sensitive(strategy = SensitiveStrategy.EMAIL)
    @Email(message = "参数不合法")
    @Size(min = 0, max = 50, message = "参数不合法")
    private String email;

    /**
     * 閹靛婧€閸欓鐖?
     */
    @Pattern(regexp = RegexConstants.MOBILE, message = "参数不合法")
    @Sensitive(strategy = SensitiveStrategy.PHONE)
    private String phonenumber;

    /**
     * 閻劍鍩涢幀褍鍩嗛敍?閻?1婵?2閺堫亞鐓￠敍?
     */
    private String sex;

}
