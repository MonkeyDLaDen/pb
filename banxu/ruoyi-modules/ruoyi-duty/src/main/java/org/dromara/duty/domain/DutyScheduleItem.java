package org.dromara.duty.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.tenant.core.TenantEntity;

import java.io.Serial;
import java.util.Date;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("duty_schedule_item")
public class DutyScheduleItem extends TenantEntity {
    @Serial
    private static final long serialVersionUID = 1L;
    @TableId
    private Long id;
    private Long taskId;
    private Long groupId;
    private Date dutyDate;
    private String dateType;
    private String dutyType;
    private Long roleId;
    private Long memberId;
    private Long userId;
    private String itemSource;
    private Integer conflictFlag;
    private String conflictReason;
    @TableLogic
    private Long delFlag;
}
