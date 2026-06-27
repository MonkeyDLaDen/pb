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
@TableName("duty_leave_request")
public class DutyLeaveRequest extends TenantEntity {
    @Serial
    private static final long serialVersionUID = 1L;
    @TableId
    private Long id;
    private Long memberId;
    private Long scheduleItemId;
    private Date leaveDate;
    private String reason;
    private String requestSource;
    private String requestStatus;
    private Long approveBy;
    private String approveRemark;
    @TableLogic
    private Long delFlag;
}
