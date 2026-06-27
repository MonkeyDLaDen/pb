package org.dromara.duty.service.impl;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.duty.domain.*;
import org.dromara.duty.mapper.*;
import org.dromara.duty.service.IDutyScheduleService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.*;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class DutyScheduleServiceImpl implements IDutyScheduleService {

    private final DutyScheduleTaskMapper taskMapper;
    private final DutyScheduleItemMapper itemMapper;
    private final DutyRuleTemplateMapper ruleMapper;
    private final DutyRoleMapper roleMapper;
    private final DutyMemberMapper memberMapper;
    private final DutyMemberRoleMapper memberRoleMapper;
    private final DutyCalendarMapper calendarMapper;
    private final DutyLeaveRequestMapper leaveMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<DutyScheduleItem> generateDraft(Long taskId) {
        DutyScheduleTask task = Optional.ofNullable(taskMapper.selectById(taskId))
            .orElseThrow(() -> new ServiceException("排班任务不存在"));
        DutyRuleTemplate rule = Optional.ofNullable(ruleMapper.selectById(task.getRuleId()))
            .orElseThrow(() -> new ServiceException("排班规则不存在"));

        itemMapper.delete(Wrappers.<DutyScheduleItem>lambdaQuery().eq(DutyScheduleItem::getTaskId, taskId));

        List<DutyRole> roles = roleMapper.selectList(Wrappers.<DutyRole>lambdaQuery()
            .eq(DutyRole::getStatus, "0").orderByAsc(DutyRole::getRoleSort));
        List<DutyMember> members = memberMapper.selectList(Wrappers.<DutyMember>lambdaQuery()
            .eq(DutyMember::getGroupId, task.getGroupId()).eq(DutyMember::getStatus, "0").orderByAsc(DutyMember::getRotateOrder));
        Map<Long, Set<Long>> roleMembers = memberRoleMapper.selectList(Wrappers.<DutyMemberRole>lambdaQuery())
            .stream().collect(Collectors.groupingBy(DutyMemberRole::getRoleId,
                Collectors.mapping(DutyMemberRole::getMemberId, Collectors.toSet())));
        Set<String> leaveKeys = leaveMapper.selectList(Wrappers.<DutyLeaveRequest>lambdaQuery()
                .eq(DutyLeaveRequest::getRequestStatus, "approved"))
            .stream().map(r -> key(r.getMemberId(), toLocalDate(r.getLeaveDate()))).collect(Collectors.toSet());

        Map<LocalDate, String> dateTypes = calendarMapper.selectList(Wrappers.<DutyCalendar>lambdaQuery()
                .between(DutyCalendar::getDutyDate, task.getStartDate(), task.getEndDate()))
            .stream().collect(Collectors.toMap(c -> toLocalDate(c.getDutyDate()), DutyCalendar::getDateType, (a, b) -> b));
        Map<Long, Long> regularCount = countByDutyType(task.getGroupId(), "regular");
        Map<Long, Long> weekendCount = countByDutyType(task.getGroupId(), "weekend");
        Map<String, Long> weekCount = new HashMap<>();
        List<DutyScheduleItem> result = new ArrayList<>();

        for (LocalDate date = toLocalDate(task.getStartDate()); !date.isAfter(toLocalDate(task.getEndDate())); date = date.plusDays(1)) {
            String dateType = dateTypes.getOrDefault(date, isWeekend(date) ? "weekend" : "workday");
            if ("weekend".equals(dateType)) {
                DutyMember chosen = chooseMember(members, weekendCount, weekCount, leaveKeys, date, null);
                DutyScheduleItem item = buildItem(task, date, dateType, "weekend", null,
                    chosen);
                if (chosen != null) {
                    weekCount.merge(key(chosen.getId(), weekStart(date)), 1L, Long::sum);
                    weekendCount.merge(chosen.getId(), 1L, Long::sum);
                }
                result.add(item);
            } else {
                for (DutyRole role : roles) {
                    Set<Long> capable = roleMembers.getOrDefault(role.getId(), Collections.emptySet());
                    DutyMember chosen = chooseMember(members, regularCount, weekCount, leaveKeys, date, capable);
                    DutyScheduleItem item = buildItem(task, date, dateType, "regular", role.getId(),
                        chosen);
                    if (chosen != null) {
                        weekCount.merge(key(chosen.getId(), weekStart(date)), 1L, Long::sum);
                        regularCount.merge(chosen.getId(), 1L, Long::sum);
                    }
                    result.add(item);
                }
            }
        }
        if (!result.isEmpty()) {
            itemMapper.insertBatch(result);
        }
        task.setTaskStatus("draft");
        taskMapper.updateById(task);
        return result;
    }

    @Override
    public Boolean submit(Long taskId) {
        return updateStatus(taskId, "pending", null);
    }

    @Override
    public Boolean approve(Long taskId) {
        DutyScheduleTask task = taskMapper.selectById(taskId);
        task.setTaskStatus("published");
        task.setPublishTime(new Date());
        return taskMapper.updateById(task) > 0;
    }

    @Override
    public Boolean reject(Long taskId, String remark) {
        return updateStatus(taskId, "rejected", remark);
    }

    private Boolean updateStatus(Long taskId, String status, String remark) {
        DutyScheduleTask task = taskMapper.selectById(taskId);
        task.setTaskStatus(status);
        task.setRemark(remark);
        return taskMapper.updateById(task) > 0;
    }

    private Map<Long, Long> countByDutyType(Long groupId, String dutyType) {
        return itemMapper.selectList(Wrappers.<DutyScheduleItem>lambdaQuery()
                .eq(DutyScheduleItem::getGroupId, groupId).eq(DutyScheduleItem::getDutyType, dutyType)
                .isNotNull(DutyScheduleItem::getMemberId))
            .stream().collect(Collectors.groupingBy(DutyScheduleItem::getMemberId, Collectors.counting()));
    }

    private DutyMember chooseMember(List<DutyMember> members, Map<Long, Long> counts, Map<String, Long> weekCount,
                                    Set<String> leaveKeys, LocalDate date, Set<Long> capable) {
        return members.stream()
            .filter(m -> capable == null || capable.contains(m.getId()))
            .filter(m -> !leaveKeys.contains(key(m.getId(), date)))
            .min(Comparator
                .comparingLong((DutyMember m) -> weekCount.getOrDefault(key(m.getId(), weekStart(date)), 0L))
                .thenComparingLong(m -> counts.getOrDefault(m.getId(), 0L))
                .thenComparing(DutyMember::getRotateOrder, Comparator.nullsLast(Integer::compareTo)))
            .orElse(null);
    }

    private DutyScheduleItem buildItem(DutyScheduleTask task, LocalDate date, String dateType, String dutyType, Long roleId, DutyMember member) {
        DutyScheduleItem item = new DutyScheduleItem();
        item.setTaskId(task.getId());
        item.setGroupId(task.getGroupId());
        item.setDutyDate(java.sql.Date.valueOf(date));
        item.setDateType(dateType);
        item.setDutyType(dutyType);
        item.setRoleId(roleId);
        item.setItemSource("auto");
        if (member == null) {
            item.setConflictFlag(1);
            item.setConflictReason(roleId == null ? "周末无人可排" : "角色人员不足或均不可排");
        } else {
            item.setMemberId(member.getId());
            item.setUserId(member.getUserId());
            item.setConflictFlag(0);
        }
        return item;
    }

    private static boolean isWeekend(LocalDate date) {
        DayOfWeek day = date.getDayOfWeek();
        return day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY;
    }

    private static LocalDate weekStart(LocalDate date) {
        return date.with(DayOfWeek.MONDAY);
    }

    private static String key(Long memberId, LocalDate date) {
        return memberId + ":" + date;
    }

    private static LocalDate toLocalDate(Date date) {
        return Instant.ofEpochMilli(date.getTime()).atZone(ZoneId.systemDefault()).toLocalDate();
    }
}
