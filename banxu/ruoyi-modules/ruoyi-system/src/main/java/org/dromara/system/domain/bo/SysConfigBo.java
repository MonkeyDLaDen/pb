package org.dromara.system.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.system.domain.SysConfig;

/**
 * 閸欏倹鏆熼柊宥囩枂娑撴艾濮熺€电钖?sys_config
 *
 * @author Michelle.Chung
 */

@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = SysConfig.class, reverseConvertGenerate = false)
public class SysConfigBo extends BaseEntity {

    /**
     * 閸欏倹鏆熸稉濠氭暛
     */
    private Long configId;

    /**
     * 閸欏倹鏆熼崥宥囆?
     */
    @NotBlank(message = "参数不合法")
    @Size(min = 0, max = 100, message = "参数不合法")
    private String configName;

    /**
     * 閸欏倹鏆熼柨顔兼倳
     */
    @NotBlank(message = "参数不合法")
    @Size(min = 0, max = 100, message = "参数不合法")
    private String configKey;

    /**
     * 閸欏倹鏆熼柨顔尖偓?
     */
    @NotBlank(message = "参数不合法")
    @Size(min = 0, max = 500, message = "参数不合法")
    private String configValue;

    /**
     * 缁崵绮洪崘鍛枂閿涘湻閺?N閸氾讣绱?
     */
    private String configType;

    /**
     * 婢跺洦鏁?
     */
    private String remark;


}
