package org.dromara.duty.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.secure.BCrypt;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.web.core.BaseController;
import org.dromara.duty.domain.*;
import org.dromara.duty.mapper.*;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/duty")
public class DutyBasicController extends BaseController {

    private final DutyRoleMapper roleMapper;
    private final DutyGroupMapper groupMapper;
    private final DutyMemberMapper memberMapper;
    private final DutyMemberRoleMapper memberRoleMapper;
    private final DutyRuleTemplateMapper ruleMapper;
    private final DutyPortalAccountMapper accountMapper;

    @SaCheckPermission("duty:role:list")
    @GetMapping("/role/list")
    public TableDataInfo<DutyRole> roleList(DutyRole query, PageQuery pageQuery) {
        return page(roleMapper, Wrappers.<DutyRole>lambdaQuery()
            .like(query.getRoleName() != null, DutyRole::getRoleName, query.getRoleName())
            .eq(query.getStatus() != null, DutyRole::getStatus, query.getStatus()), pageQuery);
    }

    @SaCheckPermission("duty:role:add")
    @PostMapping("/role")
    public R<Void> addRole(@RequestBody DutyRole data) {
        return toAjax(roleMapper.insert(data));
    }

    @SaCheckPermission("duty:role:edit")
    @PutMapping("/role")
    public R<Void> editRole(@RequestBody DutyRole data) {
        return toAjax(roleMapper.updateById(data));
    }

    @SaCheckPermission("duty:role:remove")
    @DeleteMapping("/role/{ids}")
    public R<Void> removeRole(@PathVariable Long[] ids) {
        return toAjax(roleMapper.deleteByIds(Arrays.asList(ids)));
    }

    @SaCheckPermission("duty:member:list")
    @GetMapping("/member/list")
    public TableDataInfo<DutyMember> memberList(DutyMember query, PageQuery pageQuery) {
        return page(memberMapper, Wrappers.<DutyMember>lambdaQuery()
            .eq(query.getGroupId() != null, DutyMember::getGroupId, query.getGroupId())
            .eq(query.getDeptId() != null, DutyMember::getDeptId, query.getDeptId())
            .eq(query.getStatus() != null, DutyMember::getStatus, query.getStatus()), pageQuery);
    }

    @SaCheckPermission("duty:member:add")
    @PostMapping("/member")
    public R<Void> addMember(@RequestBody DutyMember data) {
        return toAjax(memberMapper.insert(data));
    }

    @SaCheckPermission("duty:member:edit")
    @PutMapping("/member")
    public R<Void> editMember(@RequestBody DutyMember data) {
        return toAjax(memberMapper.updateById(data));
    }

    @SaCheckPermission("duty:member:remove")
    @DeleteMapping("/member/{ids}")
    public R<Void> removeMember(@PathVariable Long[] ids) {
        return toAjax(memberMapper.deleteByIds(Arrays.asList(ids)));
    }

    @SaCheckPermission("duty:member:edit")
    @PostMapping("/member/{memberId}/roles")
    public R<Void> saveMemberRoles(@PathVariable Long memberId, @RequestBody List<Long> roleIds) {
        memberRoleMapper.delete(Wrappers.<DutyMemberRole>lambdaQuery().eq(DutyMemberRole::getMemberId, memberId));
        for (Long roleId : roleIds) {
            DutyMemberRole item = new DutyMemberRole();
            item.setMemberId(memberId);
            item.setRoleId(roleId);
            memberRoleMapper.insert(item);
        }
        return R.ok();
    }

    @SaCheckPermission("duty:rule:list")
    @GetMapping("/rule/list")
    public TableDataInfo<DutyRuleTemplate> ruleList(DutyRuleTemplate query, PageQuery pageQuery) {
        return page(ruleMapper, Wrappers.<DutyRuleTemplate>lambdaQuery()
            .like(query.getRuleName() != null, DutyRuleTemplate::getRuleName, query.getRuleName())
            .eq(query.getStatus() != null, DutyRuleTemplate::getStatus, query.getStatus()), pageQuery);
    }

    @SaCheckPermission("duty:rule:add")
    @PostMapping("/rule")
    public R<Void> addRule(@RequestBody DutyRuleTemplate data) {
        defaults(data);
        return toAjax(ruleMapper.insert(data));
    }

    @SaCheckPermission("duty:rule:edit")
    @PutMapping("/rule")
    public R<Void> editRule(@RequestBody DutyRuleTemplate data) {
        defaults(data);
        return toAjax(ruleMapper.updateById(data));
    }

    @SaCheckPermission("duty:rule:remove")
    @DeleteMapping("/rule/{ids}")
    public R<Void> removeRule(@PathVariable Long[] ids) {
        return toAjax(ruleMapper.deleteByIds(Arrays.asList(ids)));
    }

    @SaCheckPermission("duty:portalAccount:list")
    @GetMapping("/portalAccount/list")
    public TableDataInfo<DutyPortalAccount> accountList(DutyPortalAccount query, PageQuery pageQuery) {
        return page(accountMapper, Wrappers.<DutyPortalAccount>lambdaQuery()
            .eq(query.getMemberId() != null, DutyPortalAccount::getMemberId, query.getMemberId())
            .like(query.getUsername() != null, DutyPortalAccount::getUsername, query.getUsername()), pageQuery);
    }

    @SaCheckPermission("duty:portalAccount:add")
    @PostMapping("/portalAccount")
    public R<Void> addAccount(@RequestBody DutyPortalAccount data) {
        data.setPassword(BCrypt.hashpw(data.getPassword()));
        data.setStatus(data.getStatus() == null ? "0" : data.getStatus());
        return toAjax(accountMapper.insert(data));
    }

    @SaCheckPermission("duty:portalAccount:edit")
    @PutMapping("/portalAccount")
    public R<Void> editAccount(@RequestBody DutyPortalAccount data) {
        if (data.getPassword() != null && !data.getPassword().startsWith("$2")) {
            data.setPassword(BCrypt.hashpw(data.getPassword()));
        }
        return toAjax(accountMapper.updateById(data));
    }

    @SaCheckPermission("duty:portalAccount:remove")
    @DeleteMapping("/portalAccount/{ids}")
    public R<Void> removeAccount(@PathVariable Long[] ids) {
        return toAjax(accountMapper.deleteByIds(Arrays.asList(ids)));
    }

    @SaCheckPermission("duty:group:list")
    @GetMapping("/group/list")
    public TableDataInfo<DutyGroup> groupList(DutyGroup query, PageQuery pageQuery) {
        return page(groupMapper, Wrappers.<DutyGroup>lambdaQuery()
            .like(query.getGroupName() != null, DutyGroup::getGroupName, query.getGroupName()), pageQuery);
    }

    @SaCheckPermission("duty:group:edit")
    @PostMapping("/group")
    public R<Void> saveGroup(@RequestBody DutyGroup data) {
        return toAjax(data.getId() == null ? groupMapper.insert(data) : groupMapper.updateById(data));
    }

    private <T> TableDataInfo<T> page(BaseMapper<T> mapper, LambdaQueryWrapper<T> query, PageQuery pageQuery) {
        return TableDataInfo.build(mapper.selectPage(pageQuery.build(), query));
    }

    private void defaults(DutyRuleTemplate data) {
        data.setWeekdayRoleRequired(data.getWeekdayRoleRequired() == null ? 1 : data.getWeekdayRoleRequired());
        data.setHolidayRoleRequired(data.getHolidayRoleRequired() == null ? 1 : data.getHolidayRoleRequired());
        data.setWeekendRequiredCount(data.getWeekendRequiredCount() == null ? 1 : data.getWeekendRequiredCount());
        data.setSeparateWeekendStat(data.getSeparateWeekendStat() == null ? 1 : data.getSeparateWeekendStat());
        data.setAvoidSameWeekRepeat(data.getAvoidSameWeekRepeat() == null ? 1 : data.getAvoidSameWeekRepeat());
        data.setConflictPolicy(data.getConflictPolicy() == null ? "mark" : data.getConflictPolicy());
        data.setStatus(data.getStatus() == null ? "0" : data.getStatus());
    }
}
