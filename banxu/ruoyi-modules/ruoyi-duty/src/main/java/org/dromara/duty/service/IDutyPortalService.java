package org.dromara.duty.service;

import org.dromara.duty.domain.DutyLeaveRequest;
import org.dromara.duty.domain.DutyPortalAccount;
import org.dromara.duty.domain.DutyScheduleItem;
import org.dromara.duty.domain.DutySwapRequest;

import java.util.Date;
import java.util.List;
import java.util.Map;

public interface IDutyPortalService {
    Map<String, Object> login(String tenantId, String username, String password);
    DutyPortalAccount profile(String token);
    void logout(String token);
    List<DutyScheduleItem> weekSchedule(String token, Date weekStart);
    Boolean applyLeave(String token, DutyLeaveRequest request);
    Boolean applySwap(String token, DutySwapRequest request);
}
