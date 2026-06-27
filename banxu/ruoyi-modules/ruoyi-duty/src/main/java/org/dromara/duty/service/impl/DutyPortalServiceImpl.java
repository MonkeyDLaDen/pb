package org.dromara.duty.service.impl;

import cn.dev33.satoken.secure.BCrypt;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.duty.domain.*;
import org.dromara.duty.mapper.*;
import org.dromara.duty.service.IDutyPortalService;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@RequiredArgsConstructor
@Service
public class DutyPortalServiceImpl implements IDutyPortalService {

    private static final Map<String, Long> TOKENS = new ConcurrentHashMap<>();

    private final DutyPortalAccountMapper accountMapper;
    private final DutyScheduleTaskMapper taskMapper;
    private final DutyScheduleItemMapper itemMapper;
    private final DutyLeaveRequestMapper leaveMapper;
    private final DutySwapRequestMapper swapMapper;

    @Override
    public Map<String, Object> login(String tenantId, String username, String password) {
        DutyPortalAccount account = accountMapper.selectOne(Wrappers.<DutyPortalAccount>lambdaQuery()
            .eq(DutyPortalAccount::getTenantId, tenantId).eq(DutyPortalAccount::getUsername, username));
        if (account == null || !"0".equals(account.getStatus()) || !BCrypt.checkpw(password, account.getPassword())) {
            throw new ServiceException("用户端账号或密码错误");
        }
        String token = UUID.randomUUID().toString().replace("-", "");
        TOKENS.put(token, account.getId());
        account.setLastLoginTime(new Date());
        accountMapper.updateById(account);
        Map<String, Object> result = new HashMap<>();
        result.put("access_token", token);
        result.put("memberId", account.getMemberId());
        result.put("tenantId", account.getTenantId());
        return result;
    }

    @Override
    public DutyPortalAccount profile(String token) {
        return account(token);
    }

    @Override
    public void logout(String token) {
        TOKENS.remove(token);
    }

    @Override
    public List<DutyScheduleItem> weekSchedule(String token, Date weekStart) {
        DutyPortalAccount account = account(token);
        LocalDate start = toLocalDate(weekStart);
        Date end = java.sql.Date.valueOf(start.plusDays(6));
        List<Long> publishedTaskIds = taskMapper.selectList(Wrappers.<DutyScheduleTask>lambdaQuery()
                .eq(DutyScheduleTask::getTenantId, account.getTenantId())
                .eq(DutyScheduleTask::getTaskStatus, "published"))
            .stream().map(DutyScheduleTask::getId).toList();
        if (publishedTaskIds.isEmpty()) {
            return List.of();
        }
        return itemMapper.selectList(Wrappers.<DutyScheduleItem>lambdaQuery()
            .eq(DutyScheduleItem::getTenantId, account.getTenantId())
            .in(DutyScheduleItem::getTaskId, publishedTaskIds)
            .between(DutyScheduleItem::getDutyDate, weekStart, end)
            .orderByAsc(DutyScheduleItem::getDutyDate));
    }

    @Override
    public Boolean applyLeave(String token, DutyLeaveRequest request) {
        DutyPortalAccount account = account(token);
        DutyScheduleItem item = visibleOwnScheduleItem(account, request.getScheduleItemId());
        request.setMemberId(account.getMemberId());
        request.setTenantId(account.getTenantId());
        request.setLeaveDate(item.getDutyDate());
        request.setRequestSource("portal");
        request.setRequestStatus("pending");
        return leaveMapper.insert(request) > 0;
    }

    @Override
    public Boolean applySwap(String token, DutySwapRequest request) {
        DutyPortalAccount account = account(token);
        visibleOwnScheduleItem(account, request.getScheduleItemId());
        request.setFromMemberId(account.getMemberId());
        request.setTenantId(account.getTenantId());
        request.setRequestSource("portal");
        request.setRequestStatus("pending");
        return swapMapper.insert(request) > 0;
    }

    private DutyPortalAccount account(String token) {
        Long accountId = TOKENS.get(token);
        if (accountId == null) {
            throw new ServiceException("用户端登录已失效");
        }
        DutyPortalAccount account = accountMapper.selectById(accountId);
        if (account == null || !"0".equals(account.getStatus())) {
            throw new ServiceException("用户端账号不可用");
        }
        return account;
    }

    private DutyScheduleItem visibleOwnScheduleItem(DutyPortalAccount account, Long scheduleItemId) {
        if (scheduleItemId == null) {
            throw new ServiceException("请选择值班记录");
        }
        DutyScheduleItem item = itemMapper.selectById(scheduleItemId);
        if (item == null
            || !Objects.equals(item.getTenantId(), account.getTenantId())
            || !Objects.equals(item.getMemberId(), account.getMemberId())) {
            throw new ServiceException("只能提交自己的值班申请");
        }
        DutyScheduleTask task = taskMapper.selectById(item.getTaskId());
        if (task == null
            || !Objects.equals(task.getTenantId(), account.getTenantId())
            || !"published".equals(task.getTaskStatus())) {
            throw new ServiceException("只能提交已发布排班的申请");
        }
        return item;
    }

    private LocalDate toLocalDate(Date date) {
        return Instant.ofEpochMilli(date.getTime()).atZone(ZoneId.systemDefault()).toLocalDate();
    }
}
