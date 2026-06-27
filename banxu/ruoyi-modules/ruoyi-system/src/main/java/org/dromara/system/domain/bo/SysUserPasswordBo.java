package org.dromara.system.domain.bo;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 閻劍鍩涚€靛棛鐖滄穱顔芥暭bo
 */
@Data
public class SysUserPasswordBo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 閺冄冪槕閻?
     */
    @NotBlank(message = "参数不合法")
    private String oldPassword;

    /**
     * 閺傛澘鐦戦惍?
     */
    @NotBlank(message = "参数不合法")
    private String newPassword;
}
