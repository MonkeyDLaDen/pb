package org.dromara.duty.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.web.core.BaseController;
import org.dromara.duty.domain.*;
import org.dromara.duty.mapper.*;
import org.dromara.duty.service.IDutyScheduleService;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;

@RequiredArgsConstructor
@RestController
@RequestMapping("/duty")
public class DutyScheduleController extends BaseController {

    private final DutyScheduleTaskMapper taskMapper;
    private final DutyScheduleItemMapper itemMapper;
    private final DutyLeaveRequestMapper leaveMapper;
    private final DutySwapRequestMapper swapMapper;
    private final IDutyScheduleService scheduleService;

    @SaCheckPermission("duty:schedule:list")
    @GetMapping("/schedule/list")
    public TableDataInfo<DutyScheduleTask> taskList(DutyScheduleTask query, PageQuery pageQuery) {
        return TableDataInfo.build(taskMapper.selectPage(pageQuery.build(), Wrappers.<DutyScheduleTask>lambdaQuery()
            .eq(query.getGroupId() != null, DutyScheduleTask::getGroupId, query.getGroupId())
            .eq(query.getTaskStatus() != null, DutyScheduleTask::getTaskStatus, query.getTaskStatus())
            .orderByDesc(DutyScheduleTask::getCreateTime)));
    }

    @SaCheckPermission("duty:schedule:add")
    @PostMapping("/schedule")
    public R<Void> addTask(@RequestBody DutyScheduleTask data) {
        data.setTaskStatus(data.getTaskStatus() == null ? "draft" : data.getTaskStatus());
        return toAjax(taskMapper.insert(data));
    }

    @SaCheckPermission("duty:schedule:edit")
    @PutMapping("/schedule")
    public R<Void> editTask(@RequestBody DutyScheduleTask data) {
        return toAjax(taskMapper.updateById(data));
    }

    @SaCheckPermission("duty:schedule:remove")
    @DeleteMapping("/schedule/{ids}")
    public R<Void> removeTask(@PathVariable Long[] ids) {
        return toAjax(taskMapper.deleteByIds(Arrays.asList(ids)));
    }

    @SaCheckPermission("duty:schedule:generate")
    @PostMapping("/schedule/{taskId}/generate")
    public R<Integer> generate(@PathVariable Long taskId) {
        return R.ok(scheduleService.generateDraft(taskId).size());
    }

    @SaCheckPermission("duty:schedule:submit")
    @PostMapping("/schedule/{taskId}/submit")
    public R<Void> submit(@PathVariable Long taskId) {
        return toAjax(scheduleService.submit(taskId));
    }

    @SaCheckPermission("duty:audit:approve")
    @PostMapping("/schedule/{taskId}/approve")
    public R<Void> approve(@PathVariable Long taskId) {
        return toAjax(scheduleService.approve(taskId));
    }

    @SaCheckPermission("duty:audit:reject")
    @PostMapping("/schedule/{taskId}/reject")
    public R<Void> reject(@PathVariable Long taskId, @RequestParam(required = false) String remark) {
        return toAjax(scheduleService.reject(taskId, remark));
    }

    @SaCheckPermission("duty:schedule:list")
    @GetMapping("/schedule/item/list")
    public TableDataInfo<DutyScheduleItem> itemList(DutyScheduleItem query, PageQuery pageQuery) {
        return TableDataInfo.build(itemMapper.selectPage(pageQuery.build(), Wrappers.<DutyScheduleItem>lambdaQuery()
            .eq(query.getTaskId() != null, DutyScheduleItem::getTaskId, query.getTaskId())
            .eq(query.getGroupId() != null, DutyScheduleItem::getGroupId, query.getGroupId())
            .between(query.getParams().get("beginDate") != null && query.getParams().get("endDate") != null,
                DutyScheduleItem::getDutyDate, query.getParams().get("beginDate"), query.getParams().get("endDate"))
            .orderByAsc(DutyScheduleItem::getDutyDate)));
    }

    @SaCheckPermission("duty:schedule:edit")
    @PutMapping("/schedule/item")
    public R<Void> editItem(@RequestBody DutyScheduleItem data) {
        data.setItemSource("manual");
        return toAjax(itemMapper.updateById(data));
    }

    @SaCheckPermission("duty:leave:list")
    @GetMapping("/leave/list")
    public TableDataInfo<DutyLeaveRequest> leaveList(DutyLeaveRequest query, PageQuery pageQuery) {
        return TableDataInfo.build(leaveMapper.selectPage(pageQuery.build(), Wrappers.<DutyLeaveRequest>lambdaQuery()
            .eq(query.getRequestStatus() != null, DutyLeaveRequest::getRequestStatus, query.getRequestStatus())
            .orderByDesc(DutyLeaveRequest::getCreateTime)));
    }

    @SaCheckPermission("duty:leave:approve")
    @PutMapping("/leave")
    public R<Void> editLeave(@RequestBody DutyLeaveRequest data) {
        return toAjax(leaveMapper.updateById(data));
    }

    @SaCheckPermission("duty:swap:list")
    @GetMapping("/swap/list")
    public TableDataInfo<DutySwapRequest> swapList(DutySwapRequest query, PageQuery pageQuery) {
        return TableDataInfo.build(swapMapper.selectPage(pageQuery.build(), Wrappers.<DutySwapRequest>lambdaQuery()
            .eq(query.getRequestStatus() != null, DutySwapRequest::getRequestStatus, query.getRequestStatus())
            .orderByDesc(DutySwapRequest::getCreateTime)));
    }

    @SaCheckPermission("duty:swap:approve")
    @PutMapping("/swap")
    public R<Void> editSwap(@RequestBody DutySwapRequest data) {
        return toAjax(swapMapper.updateById(data));
    }
}
