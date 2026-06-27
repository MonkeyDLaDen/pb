package org.dromara.system.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.util.Date;

/**
 * 绉熸埛瀵硅薄 sys_tenant
 *
 * @author Michelle.Chung
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_tenant")
public class SysTenant extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 绉熸埛缂栧彿
     */
    private String tenantId;

    /**
     * 鑱旂郴浜?
     */
    private String contactUserName;

    /**
     * 鑱旂郴鐢佃瘽
     */
    private String contactPhone;

    /**
     * 浼佷笟鍚嶇О
     */
    private String companyName;

    /**
     * 缁熶竴绀句細淇＄敤浠ｇ爜
     */
    private String licenseNumber;

    /**
     * 鍦板潃
     */
    private String address;

    /**
     * 鍩熷悕
     */
    private String domain;

    /**
     * 浼佷笟绠€浠?
     */
    private String intro;

    /**
     * 澶囨敞
     */
    private String remark;

    /**
     * 绉熸埛濂楅缂栧彿
     */
    private Long packageId;

    /**
     * 杩囨湡鏃堕棿
     */
    private Date expireTime;

    /**
     * 鐢ㄦ埛鏁伴噺锛?1涓嶉檺鍒讹級
     */
    private Long accountCount;

    /**
     * 绉熸埛鐘舵€侊紙0姝ｅ父 1鍋滅敤锛?
     */
    private String status;

    /**
     * 鍒犻櫎鏍囧織锛?浠ｈ〃瀛樺湪 1浠ｈ〃鍒犻櫎锛?
     */
    @TableLogic
    private String delFlag;

}
