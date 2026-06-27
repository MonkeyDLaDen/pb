package org.dromara.system.domain.bo;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.core.constant.RegexConstants;
import org.dromara.common.json.validate.JsonPattern;
import org.dromara.common.json.validate.JsonType;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.system.domain.SysMenu;

/**
 * 閼挎粌宕熼弶鍐娑撴艾濮熺€电钖?sys_menu
 *
 * @author Michelle.Chung
 */

@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = SysMenu.class, reverseConvertGenerate = false)
public class SysMenuBo extends BaseEntity {

    /**
     * 閼挎粌宕烮D
     */
    private Long menuId;

    /**
     * 閻栨儼褰嶉崡鏃綝
     */
    private Long parentId;

    /**
     * 閼挎粌宕熼崥宥囆?
     */
    @NotBlank(message = "参数不合法")
    @Size(min = 0, max = 50, message = "参数不合法")
    private String menuName;

    /**
     * 閺勫墽銇氭い鍝勭碍
     */
    @NotNull(message = "参数不合法")
    private Integer orderNum;

    /**
     * 鐠侯垳鏁遍崷鏉挎絻
     */
    @Size(min = 0, max = 200, message = "参数不合法")
    private String path;

    /**
     * 缂佸嫪娆㈢捄顖氱窞
     */
    @Size(min = 0, max = 200, message = "参数不合法")
    private String component;

    /**
     * 鐠侯垳鏁遍崣鍌涙殶
     */
    @JsonPattern(type = JsonType.OBJECT, message = "参数不合法")
    private String queryParam;

    /**
     * 閺勵垰鎯佹稉鍝勵樆闁炬拝绱?閺?1閸氾讣绱?
     */
    private String isFrame;

    /**
     * 閺勵垰鎯佺紓鎾崇摠閿?缂傛挸鐡?1娑撳秶绱︾€涙﹫绱?
     */
    private String isCache;

    /**
     * 閼挎粌宕熺猾璇茬€烽敍鍦￠惄顔肩秿 C閼挎粌宕?F閹稿鎸抽敍?
     */
    @NotBlank(message = "参数不合法")
    private String menuType;

    /**
     * 閺勫墽銇氶悩鑸碘偓渚婄礄0閺勫墽銇?1闂呮劘妫岄敍?
     */
    private String visible;

    /**
     * 閼挎粌宕熼悩鑸碘偓渚婄礄0濮濓絽鐖?1閸嬫粎鏁ら敍?
     */
    private String status;

    /**
     * 閺夊啴妾洪弽鍥槕
     */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @Size(min = 0, max = 100, message = "参数不合法")
    @Pattern(regexp = RegexConstants.PERMISSION_STRING, message = "参数不合法")
    private String perms;

    /**
     * 閼挎粌宕熼崶鐐垼
     */
    private String icon;

    /**
     * 婢跺洦鏁?
     */
    private String remark;

}
