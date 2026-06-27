package org.dromara.duty.portal;

import cn.dev33.satoken.annotation.SaIgnore;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.duty.domain.DutyLeaveRequest;
import org.dromara.duty.domain.DutyScheduleItem;
import org.dromara.duty.domain.DutySwapRequest;
import org.dromara.duty.service.IDutyPortalService;
import org.springframework.web.bind.annotation.*;

import java.sql.Date;
import java.util.List;

@SaIgnore
@RequiredArgsConstructor
@RestController
@RequestMapping("/portal/duty")
public class PortalDutyController {

    private final IDutyPortalService portalService;

    @GetMapping("/schedule/week")
    public R<List<DutyScheduleItem>> week(@RequestHeader("Portal-Token") String token, @RequestParam String weekStart) {
        return R.ok(portalService.weekSchedule(token, Date.valueOf(weekStart)));
    }

    @PostMapping("/leave")
    public R<Void> leave(@RequestHeader("Portal-Token") String token, @RequestBody DutyLeaveRequest request) {
        return R.ok(portalService.applyLeave(token, request) ? null : null);
    }

    @PostMapping("/swap")
    public R<Void> swap(@RequestHeader("Portal-Token") String token, @RequestBody DutySwapRequest request) {
        return R.ok(portalService.applySwap(token, request) ? null : null);
    }
}
