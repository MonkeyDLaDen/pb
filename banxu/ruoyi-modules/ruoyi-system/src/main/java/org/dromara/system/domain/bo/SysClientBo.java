package org.dromara.system.domain.bo;

import org.dromara.system.domain.SysClient;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.util.List;

/**
 * 閹哄牊娼堢粻锛勬倞娑撴艾濮熺€电钖?sys_client
 *
 * @author Michelle.Chung
 * @date 2023-05-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = SysClient.class, reverseConvertGenerate = false)
public class SysClientBo extends BaseEntity {

    /**
     * id
     */
    @NotNull(message = "参数不合法", groups = { EditGroup.class })
    private Long id;

    /**
     * 鐎广垺鍩涚粩鐥燿
     */
    private String clientId;

    /**
     * 鐎广垺鍩涚粩鐥y
     */
    @NotBlank(message = "参数不合法", groups = { AddGroup.class, EditGroup.class })
    private String clientKey;

    /**
     * 鐎广垺鍩涚粩顖滎潩闁?
     */
    @NotBlank(message = "参数不合法")
    private String clientSecret;

    /**
     * 閹哄牊娼堢猾璇茬€?
     */
    @NotNull(message = "参数不合法")
    private List<String> grantTypeList;

    /**
     * 閹哄牊娼堢猾璇茬€?
     */
    private String grantType;

    /**
     * 鐠佹儳顦猾璇茬€?
     */
    private String deviceType;

    /**
     * token濞叉槒绌搾鍛閺冨爼妫?
     */
    private Long activeTimeout;

    /**
     * token閸ュ搫鐣剧搾鍛閺冨爼妫?
     */
    private Long timeout;

    /**
     * 閻樿埖鈧緤绱?濮濓絽鐖?1閸嬫粎鏁ら敍?
     */
    private String status;


}
