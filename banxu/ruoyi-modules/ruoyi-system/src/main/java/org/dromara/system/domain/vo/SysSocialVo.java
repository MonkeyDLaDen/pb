package org.dromara.system.domain.vo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.system.domain.SysSocial;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;


/**
 * 绀句細鍖栧叧绯昏鍥惧璞?sys_social
 *
 * @author thiszhc
 */
@Data
@AutoMapper(target = SysSocial.class)
public class SysSocialVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 涓婚敭
     */
    private Long id;

    /**
     * 鐢ㄦ埛ID
     */
    private Long userId;

    /**
     * 绉熸埛ID
     */
    private String tenantId;

    /**
     * 鐨勫敮涓€ID
     */
    private String authId;

    /**
     * 鐢ㄦ埛鏉ユ簮
     */
    private String source;

    /**
     * 鐢ㄦ埛鐨勬巿鏉冧护鐗?
     */
    private String accessToken;

    /**
     * 鐢ㄦ埛鐨勬巿鏉冧护鐗岀殑鏈夋晥鏈燂紝閮ㄥ垎骞冲彴鍙兘娌℃湁
     */
    private int expireIn;

    /**
     * 鍒锋柊浠ょ墝锛岄儴鍒嗗钩鍙板彲鑳芥病鏈?
     */
    private String refreshToken;

    /**
     * 鐢ㄦ埛鐨?open id
     */
    private String openId;

    /**
     * 鎺堟潈鐨勭涓夋柟璐﹀彿
     */
    private String userName;

    /**
     * 鎺堟潈鐨勭涓夋柟鏄电О
     */
    private String nickName;

    /**
     * 鎺堟潈鐨勭涓夋柟閭
     */
    private String email;

    /**
     * 鎺堟潈鐨勭涓夋柟澶村儚鍦板潃
     */
    private String avatar;


    /**
     * 骞冲彴鐨勬巿鏉冧俊鎭紝閮ㄥ垎骞冲彴鍙兘娌℃湁
     */
    private String accessCode;

    /**
     * 鐢ㄦ埛鐨?unionid
     */
    private String unionId;

    /**
     * 鎺堜簣鐨勬潈闄愶紝閮ㄥ垎骞冲彴鍙兘娌℃湁
     */
    private String scope;

    /**
     * 涓埆骞冲彴鐨勬巿鏉冧俊鎭紝閮ㄥ垎骞冲彴鍙兘娌℃湁
     */
    private String tokenType;

    /**
     * id token锛岄儴鍒嗗钩鍙板彲鑳芥病鏈?
     */
    private String idToken;

    /**
     * 灏忕背骞冲彴鐢ㄦ埛鐨勯檮甯﹀睘鎬э紝閮ㄥ垎骞冲彴鍙兘娌℃湁
     */
    private String macAlgorithm;

    /**
     * 灏忕背骞冲彴鐢ㄦ埛鐨勯檮甯﹀睘鎬э紝閮ㄥ垎骞冲彴鍙兘娌℃湁
     */
    private String macKey;

    /**
     * 鐢ㄦ埛鐨勬巿鏉僣ode锛岄儴鍒嗗钩鍙板彲鑳芥病鏈?
     */
    private String code;

    /**
     * Twitter骞冲彴鐢ㄦ埛鐨勯檮甯﹀睘鎬э紝閮ㄥ垎骞冲彴鍙兘娌℃湁
     */
    private String oauthToken;

    /**
     * Twitter骞冲彴鐢ㄦ埛鐨勯檮甯﹀睘鎬э紝閮ㄥ垎骞冲彴鍙兘娌℃湁
     */
    private String oauthTokenSecret;

    /**
     * 鍒涘缓鏃堕棿
     */
    private Date createTime;
}
