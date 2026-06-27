package org.dromara.system.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.tenant.core.TenantEntity;

import java.io.Serial;
import java.util.ArrayList;
import java.util.List;

/**
 * 閮ㄩ棬琛?sys_dept
 *
 * @author Lion Li
 */

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_dept")
public class SysDept extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 閮ㄩ棬ID
     */
    @TableId(value = "dept_id")
    private Long deptId;

    /**
     * 鐖堕儴闂↖D
     */
    private Long parentId;

    /**
     * 閮ㄩ棬鍚嶇О
     */
    private String deptName;

    /**
     * 閮ㄩ棬绫诲埆缂栫爜
     */
    private String deptCategory;

    /**
     * 鏄剧ず椤哄簭
     */
    private Integer orderNum;

    /**
     * 璐熻矗浜?
     */
    private Long leader;

    /**
     * 鑱旂郴鐢佃瘽
     */
    private String phone;

    /**
     * 閭
     */
    private String email;

    /**
     * 閮ㄩ棬鐘舵€?0姝ｅ父,1鍋滅敤
     */
    private String status;

    /**
     * 鍒犻櫎鏍囧織锛?浠ｈ〃瀛樺湪 1浠ｈ〃鍒犻櫎锛?
     */
    @TableLogic
    private String delFlag;

    /**
     * 绁栫骇鍒楄〃
     */
    private String ancestors;

    /**
     * 瀛愰儴闂?
     */
    @TableField(exist = false)
    private List<SysDept> children = new ArrayList<>();

}
