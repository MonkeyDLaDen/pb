package org.dromara.duty.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.tenant.core.TenantEntity;

import java.io.Serial;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("duty_swap_request")
public class DutySwapRequest extends TenantEntity {
    @Serial
    private static final long serialVersionUID = 1L;
    @TableId
    private Long id;
    private Long scheduleItemId;
    private Long fromMemberId;
    private Long toMemberId;
    private String reason;
    private String requestSource;
    private String requestStatus;
    private Long approveBy;
    private String approveRemark;
    @TableLogic
    private Long delFlag;
}
