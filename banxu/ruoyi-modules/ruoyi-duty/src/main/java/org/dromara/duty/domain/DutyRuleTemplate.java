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
@TableName("duty_rule_template")
public class DutyRuleTemplate extends TenantEntity {
    @Serial
    private static final long serialVersionUID = 1L;
    @TableId
    private Long id;
    private String ruleName;
    private Integer weekdayRoleRequired;
    private Integer holidayRoleRequired;
    private Integer weekendRequiredCount;
    private Integer separateWeekendStat;
    private Integer avoidSameWeekRepeat;
    private String conflictPolicy;
    private String status;
    private String remark;
    @TableLogic
    private Long delFlag;
}
