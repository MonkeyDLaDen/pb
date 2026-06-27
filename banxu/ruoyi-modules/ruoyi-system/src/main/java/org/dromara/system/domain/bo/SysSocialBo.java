package org.dromara.system.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.tenant.core.TenantEntity;
import org.dromara.system.domain.SysSocial;

/**
 * 缁€鍙ョ窗閸栨牕鍙х化璁崇瑹閸斺€愁嚠鐠?sys_social
 *
 * @author Lion Li
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = SysSocial.class, reverseConvertGenerate = false)
public class SysSocialBo extends TenantEntity {

    /**
     * 娑撳鏁?
     */
    @NotNull(message = "参数不合法")
    private Long id;

    /**
     * 鐠併倛鐦夐崬顖欑ID
     */
    @NotBlank(message = "参数不合法", groups = { AddGroup.class, EditGroup.class })
    private String authId;

    /**
     * 閻劍鍩涢弶銉︾爱
     */
    @NotBlank(message = "参数不合法", groups = { AddGroup.class, EditGroup.class })
    private String source;

    /**
     * 閻劍鍩涢惃鍕房閺夊啩鎶ら悧?
     */
    @NotBlank(message = "参数不合法")
    private String accessToken;

    /**
     * 閻劍鍩涢惃鍕房閺夊啩鎶ら悧宀€娈戦張澶嬫櫏閺堢噦绱濋柈銊ュ瀻楠炲啿褰撮崣顖濆厴濞屸剝婀?
     */
    private int expireIn;

    /**
     * 閸掗攱鏌婃禒銈囧閿涘矂鍎撮崚鍡楅挬閸欐澘褰查懗鑺ョ梾閺?
     */
    private String refreshToken;

    /**
     * 楠炲啿褰撮崬顖欑id
     */
    private String openId;

    /**
     * 閻劍鍩涢惃?ID
     */
    @NotBlank(message = "参数不合法", groups = { AddGroup.class, EditGroup.class })
    private Long userId;

    /**
     * 楠炲啿褰撮惃鍕房閺夊啩淇婇幁顖ょ礉闁劌鍨庨獮鍐插酱閸欘垵鍏樺▽鈩冩箒
     */
    private String accessCode;

    /**
     * 閻劍鍩涢惃?unionid
     */
    private String unionId;

    /**
     * 閹哄牅绨ｉ惃鍕綀闂勬劧绱濋柈銊ュ瀻楠炲啿褰撮崣顖濆厴濞屸剝婀?
     */
    private String scope;

    /**
     * 閹哄牊娼堥惃鍕儑娑撳鏌熺拹锕€褰?
     */
    private String userName;

    /**
     * 閹哄牊娼堥惃鍕儑娑撳鏌熼弰鐢敌?
     */
    private String nickName;

    /**
     * 閹哄牊娼堥惃鍕儑娑撳鏌熼柇顔绢唸
     */
    private String email;

    /**
     * 閹哄牊娼堥惃鍕儑娑撳鏌熸径鏉戝剼閸︽澘娼?
     */
    private String avatar;

    /**
     * 娑擃亜鍩嗛獮鍐插酱閻ㄥ嫭宸块弶鍐т繆閹垽绱濋柈銊ュ瀻楠炲啿褰撮崣顖濆厴濞屸剝婀?
     */
    private String tokenType;

    /**
     * id token閿涘矂鍎撮崚鍡楅挬閸欐澘褰查懗鑺ョ梾閺?
     */
    private String idToken;

    /**
     * 鐏忓繒鑳岄獮鍐插酱閻劍鍩涢惃鍕鐢箑鐫橀幀褝绱濋柈銊ュ瀻楠炲啿褰撮崣顖濆厴濞屸剝婀?
     */
    private String macAlgorithm;

    /**
     * 鐏忓繒鑳岄獮鍐插酱閻劍鍩涢惃鍕鐢箑鐫橀幀褝绱濋柈銊ュ瀻楠炲啿褰撮崣顖濆厴濞屸剝婀?
     */
    private String macKey;

    /**
     * 閻劍鍩涢惃鍕房閺夊儯ode閿涘矂鍎撮崚鍡楅挬閸欐澘褰查懗鑺ョ梾閺?
     */
    private String code;

    /**
     * Twitter楠炲啿褰撮悽銊﹀煕閻ㄥ嫰妾敮锕€鐫橀幀褝绱濋柈銊ュ瀻楠炲啿褰撮崣顖濆厴濞屸剝婀?
     */
    private String oauthToken;

    /**
     * Twitter楠炲啿褰撮悽銊﹀煕閻ㄥ嫰妾敮锕€鐫橀幀褝绱濋柈銊ュ瀻楠炲啿褰撮崣顖濆厴濞屸剝婀?
     */
    private String oauthTokenSecret;



}
