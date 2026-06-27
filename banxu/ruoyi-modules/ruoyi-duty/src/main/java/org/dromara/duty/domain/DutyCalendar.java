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
@TableName("duty_calendar")
public class DutyCalendar extends TenantEntity {
    @Serial
    private static final long serialVersionUID = 1L;
    @TableId
    private Long id;
    private Date dutyDate;
    private Integer yearValue;
    private String dateType;
    private String sourceType;
    private Integer manualOverride;
    private String remark;
    @TableLogic
    private Long delFlag;
}
