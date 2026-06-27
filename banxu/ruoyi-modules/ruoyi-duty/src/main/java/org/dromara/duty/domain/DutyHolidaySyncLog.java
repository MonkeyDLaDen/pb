package org.dromara.duty.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.tenant.core.TenantEntity;

import java.io.Serial;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("duty_holiday_sync_log")
public class DutyHolidaySyncLog extends TenantEntity {
    @Serial
    private static final long serialVersionUID = 1L;
    @TableId
    private Long id;
    private Integer yearValue;
    private String sourceUrl;
    private String syncStatus;
    private Integer fetchedCount;
    private String failReason;
}
