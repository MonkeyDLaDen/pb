package org.dromara.system.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import org.dromara.common.tenant.core.TenantEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * 瑙掕壊琛?sys_role
 *
 * @author Lion Li
 */

@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("sys_role")
public class SysRole extends TenantEntity {

    /**
     * 瑙掕壊ID
     */
    @TableId(value = "role_id")
    private Long roleId;

    /**
     * 瑙掕壊鍚嶇О
     */
    private String roleName;

    /**
     * 瑙掕壊鏉冮檺
     */
    private String roleKey;

    /**
     * 瑙掕壊鎺掑簭
     */
    private Integer roleSort;

    /**
     * 鏁版嵁鑼冨洿锛?锛氬叏閮ㄦ暟鎹潈闄?2锛氳嚜瀹氭暟鎹潈闄?3锛氭湰閮ㄩ棬鏁版嵁鏉冮檺 4锛氭湰閮ㄩ棬鍙婁互涓嬫暟鎹潈闄?5锛氫粎鏈汉鏁版嵁鏉冮檺 6锛氶儴闂ㄥ強浠ヤ笅鎴栨湰浜烘暟鎹潈闄愶級
     */
    private String dataScope;

    /**
     * 鑿滃崟鏍戦€夋嫨椤规槸鍚﹀叧鑱旀樉绀猴紙 0锛氱埗瀛愪笉浜掔浉鍏宠仈鏄剧ず 1锛氱埗瀛愪簰鐩稿叧鑱旀樉绀猴級
     */
    private Boolean menuCheckStrictly;

    /**
     * 閮ㄩ棬鏍戦€夋嫨椤规槸鍚﹀叧鑱旀樉绀猴紙0锛氱埗瀛愪笉浜掔浉鍏宠仈鏄剧ず 1锛氱埗瀛愪簰鐩稿叧鑱旀樉绀?锛?
     */
    private Boolean deptCheckStrictly;

    /**
     * 瑙掕壊鐘舵€侊紙0姝ｅ父 1鍋滅敤锛?
     */
    private String status;

    /**
     * 鍒犻櫎鏍囧織锛?浠ｈ〃瀛樺湪 1浠ｈ〃鍒犻櫎锛?
     */
    @TableLogic
    private String delFlag;

    /**
     * 澶囨敞
     */
    private String remark;

    public SysRole(Long roleId) {
        this.roleId = roleId;
    }

}
