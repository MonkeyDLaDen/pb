package org.dromara.system.domain.bo;

import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.system.domain.SysOssConfig;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 鐎电钖勭€涙ê鍋嶉柊宥囩枂娑撴艾濮熺€电钖?sys_oss_config
 *
 * @author Lion Li
 * @author 鐎涖倛鍨烽悜鐔兼处
 * @date 2021-08-13
 */

@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = SysOssConfig.class, reverseConvertGenerate = false)
public class SysOssConfigBo extends BaseEntity {

    /**
     * 娑撳鏁?
     */
    @NotNull(message = "参数不合法")
    private Long ossConfigId;

    /**
     * 闁板秶鐤唊ey
     */
    @NotBlank(message = "参数不合法", groups = {AddGroup.class, EditGroup.class})
    @Size(min = 2, max = 100, message = "参数不合法")
    private String configKey;

    /**
     * accessKey
     */
    @NotBlank(message = "参数不合法", groups = {AddGroup.class, EditGroup.class})
    @Size(min = 2, max = 100, message = "参数不合法")
    private String accessKey;

    /**
     * 缁夋﹢鎸?
     */
    @NotBlank(message = "参数不合法", groups = {AddGroup.class, EditGroup.class})
    @Size(min = 2, max = 100, message = "参数不合法")
    private String secretKey;

    /**
     * 濡楄泛鎮曠粔?
     */
    @NotBlank(message = "参数不合法")
    @Size(min = 2, max = 100, message = "参数不合法")
    private String bucketName;

    /**
     * 閸撳秶绱?
     */
    private String prefix;

    /**
     * 鐠佸潡妫剁粩娆戝仯
     */
    @NotBlank(message = "参数不合法", groups = {AddGroup.class, EditGroup.class})
    @Size(min = 2, max = 100, message = "参数不合法")
    private String endpoint;

    /**
     * 閼奉亜鐣炬稊澶婄厵閸?
     */
    private String domain;

    /**
     * 閺勵垰鎯乭ttps閿涘湻=閺?N=閸氾讣绱?
     */
    private String isHttps;

    /**
     * 閺勵垰鎯佹妯款吇閿?=閺?1=閸氾讣绱?
     */
    private String status;

    /**
     * 閸?
     */
    private String region;

    /**
     * 閹碘晛鐫嶇€涙顔?
     */
    private String ext1;

    /**
     * 婢跺洦鏁?
     */
    private String remark;

    /**
     * 濡楄埖娼堥梽鎰閸?0private 1public 2custom)
     */
    @NotBlank(message = "参数不合法")
    private String accessPolicy;

}
