package org.dromara.system.domain;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.io.Serial;

import org.dromara.common.mybatis.core.domain.BaseEntity;

/**
 * 绉熸埛濂楅瀵硅薄 sys_tenant_package
 *
 * @author Michelle.Chung
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_tenant_package")
public class SysTenantPackage extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 绉熸埛濂楅id
     */
    @TableId(value = "package_id")
    private Long packageId;

    /**
     * 濂楅鍚嶇О
     */
    private String packageName;

    /**
     * 鍏宠仈鑿滃崟id
     */
    private String menuIds;

    /**
     * 澶囨敞
     */
    private String remark;

    /**
     * 鑿滃崟鏍戦€夋嫨椤规槸鍚﹀叧鑱旀樉绀猴紙 0锛氱埗瀛愪笉浜掔浉鍏宠仈鏄剧ず 1锛氱埗瀛愪簰鐩稿叧鑱旀樉绀猴級
     */
    private Boolean menuCheckStrictly;

    /**
     * 鐘舵€侊紙0姝ｅ父 1鍋滅敤锛?
     */
    private String status;

    /**
     * 鍒犻櫎鏍囧織锛?浠ｈ〃瀛樺湪 1浠ｈ〃鍒犻櫎锛?
     */
    @TableLogic
    private String delFlag;

}
