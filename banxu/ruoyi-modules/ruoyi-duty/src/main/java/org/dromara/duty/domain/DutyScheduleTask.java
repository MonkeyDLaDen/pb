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
@TableName("duty_schedule_task")
public class DutyScheduleTask extends TenantEntity {
    @Serial
    private static final long serialVersionUID = 1L;
    @TableId
    private Long id;
    private Long groupId;
    private Long ruleId;
    private Date startDate;
    private Date endDate;
    private String taskStatus;
    private Long auditBy;
    private Date publishTime;
    private String remark;
    @TableLogic
    private Long delFlag;
}
