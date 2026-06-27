package org.dromara.duty.service;

import org.dromara.duty.domain.DutyScheduleItem;

import java.util.List;

public interface IDutyScheduleService {
    List<DutyScheduleItem> generateDraft(Long taskId);
    Boolean submit(Long taskId);
    Boolean approve(Long taskId);
    Boolean reject(Long taskId, String remark);
}
