package org.dromara.system.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import org.dromara.common.tenant.core.TenantEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;


/**
 * 閫氱煡鍏憡琛?sys_notice
 *
 * @author Lion Li
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_notice")
public class SysNotice extends TenantEntity {

    /**
     * 鍏憡ID
     */
    @TableId(value = "notice_id")
    private Long noticeId;

    /**
     * 鍏憡鏍囬
     */
    private String noticeTitle;

    /**
     * 鍏憡绫诲瀷锛?閫氱煡 2鍏憡锛?
     */
    private String noticeType;

    /**
     * 鍏憡鍐呭
     */
    private String noticeContent;

    /**
     * 鍏憡鐘舵€侊紙0姝ｅ父 1鍏抽棴锛?
     */
    private String status;

    /**
     * 澶囨敞
     */
    private String remark;

}
