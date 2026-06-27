package org.dromara.system.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import org.dromara.common.tenant.core.TenantEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 宀椾綅琛?sys_post
 *
 * @author Lion Li
 */

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_post")
public class SysPost extends TenantEntity {

    /**
     * 宀椾綅搴忓彿
     */
    @TableId(value = "post_id")
    private Long postId;

    /**
     * 閮ㄩ棬id
     */
    private Long deptId;

    /**
     * 宀椾綅缂栫爜
     */
    private String postCode;

    /**
     * 宀椾綅鍚嶇О
     */
    private String postName;

    /**
     * 宀椾綅绫诲埆缂栫爜
     */
    private String postCategory;

    /**
     * 宀椾綅鎺掑簭
     */
    private Integer postSort;

    /**
     * 鐘舵€侊紙0姝ｅ父 1鍋滅敤锛?
     */
    private String status;

    /**
     * 澶囨敞
     */
    private String remark;

}
