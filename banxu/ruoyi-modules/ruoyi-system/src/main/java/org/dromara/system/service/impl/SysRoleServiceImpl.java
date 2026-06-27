package org.dromara.system.service.impl;

import cn.dev33.satoken.exception.NotLoginException;
import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.constant.CacheNames;
import org.dromara.common.core.constant.SystemConstants;
import org.dromara.common.core.constant.TenantConstants;
import org.dromara.common.core.domain.model.LoginUser;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.service.RoleService;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StreamUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.domain.SysRole;
import org.dromara.system.domain.SysRoleDept;
import org.dromara.system.domain.SysRoleMenu;
import org.dromara.system.domain.SysUserRole;
import org.dromara.system.domain.bo.SysRoleBo;
import org.dromara.system.domain.vo.SysRoleVo;
import org.dromara.system.mapper.SysRoleDeptMapper;
import org.dromara.system.mapper.SysRoleMapper;
import org.dromara.system.mapper.SysRoleMenuMapper;
import org.dromara.system.mapper.SysUserRoleMapper;
import org.dromara.system.service.ISysRoleService;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

/**
 * 鐟欐帟澹?娑撴艾濮熺仦鍌氼槱閻?
 *
 * @author Lion Li
 */
@RequiredArgsConstructor
@Service
public class SysRoleServiceImpl implements ISysRoleService, RoleService {

    private final SysRoleMapper baseMapper;
    private final SysRoleMenuMapper roleMenuMapper;
    private final SysUserRoleMapper userRoleMapper;
    private final SysRoleDeptMapper roleDeptMapper;

    /**
     * 閸掑棝銆夐弻銉嚄鐟欐帟澹婇崚妤勩€?
     *
     * @param role      閺屻儴顕楅弶鈥叉
     * @param pageQuery 閸掑棝銆夐崣鍌涙殶
     * @return 鐟欐帟澹婇崚鍡涖€夐崚妤勩€?
     */
    @Override
    public TableDataInfo<SysRoleVo> selectPageRoleList(SysRoleBo role, PageQuery pageQuery) {
        Page<SysRoleVo> page = baseMapper.selectPageRoleList(pageQuery.build(), this.buildQueryWrapper(role));
        return TableDataInfo.build(page);
    }

    /**
     * 閺嶈宓侀弶鈥叉閺屻儴顕楃憴鎺曞閺佺増宓?
     *
     * @param role 鐟欐帟澹婃穱鈩冧紖
     * @return 鐟欐帟澹婇弫鐗堝祦闂嗗棗鎮庢穱鈩冧紖
     */
    @Override
    public List<SysRoleVo> selectRoleList(SysRoleBo role) {
        return baseMapper.selectRoleList(this.buildQueryWrapper(role));
    }

    private Wrapper<SysRole> buildQueryWrapper(SysRoleBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<SysRole> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(ObjectUtil.isNotNull(bo.getRoleId()), SysRole::getRoleId, bo.getRoleId())
            .like(StringUtils.isNotBlank(bo.getRoleName()), SysRole::getRoleName, bo.getRoleName())
            .eq(StringUtils.isNotBlank(bo.getStatus()), SysRole::getStatus, bo.getStatus())
            .like(StringUtils.isNotBlank(bo.getRoleKey()), SysRole::getRoleKey, bo.getRoleKey())
            .between(params.get("beginTime") != null && params.get("endTime") != null,
                SysRole::getCreateTime, params.get("beginTime"), params.get("endTime"))
            .orderByAsc(SysRole::getRoleSort).orderByAsc(SysRole::getCreateTime);
        return wrapper;
    }

    /**
     * 閺嶈宓侀悽銊﹀煕ID閺屻儴顕楃憴鎺曞
     *
     * @param userId 閻劍鍩汭D
     * @return 鐟欐帟澹婇崚妤勩€?
     */
    @Override
    public List<SysRoleVo> selectRolesByUserId(Long userId) {
        return baseMapper.selectRolesByUserId(userId);
    }

    /**
     * 閺嶈宓侀悽銊﹀煕ID閺屻儴顕楃憴鎺曞閸掓銆?閸栧懎鎯堢悮顐ｅ房閺夊啰濮搁幀?
     *
     * @param userId 閻劍鍩汭D
     * @return 鐟欐帟澹婇崚妤勩€?
     */
    @Override
    public List<SysRoleVo> selectRolesAuthByUserId(Long userId) {
        List<SysRoleVo> userRoles = baseMapper.selectRolesByUserId(userId);
        List<SysRoleVo> roles = selectRoleAll();
        // 娴ｈ法鏁ashSet閹绘劙鐝弻銉﹀閺佸牏宸?
        Set<Long> userRoleIds = StreamUtils.toSet(userRoles, SysRoleVo::getRoleId);
        for (SysRoleVo role : roles) {
            if (userRoleIds.contains(role.getRoleId())) {
                role.setFlag(true);
            }
        }
        return roles;
    }

    /**
     * 閺嶈宓侀悽銊﹀煕ID閺屻儴顕楅弶鍐
     *
     * @param userId 閻劍鍩汭D
     * @return 閺夊啴妾洪崚妤勩€?
     */
    @Override
    public Set<String> selectRolePermissionByUserId(Long userId) {
        List<SysRoleVo> perms = baseMapper.selectRolesByUserId(userId);
        Set<String> permsSet = new HashSet<>();
        for (SysRoleVo perm : perms) {
            if (ObjectUtil.isNotNull(perm)) {
                permsSet.addAll(StringUtils.splitList(perm.getRoleKey().trim()));
            }
        }
        return permsSet;
    }

    /**
     * 閺屻儴顕楅幍鈧張澶庮潡閼?
     *
     * @return 鐟欐帟澹婇崚妤勩€?
     */
    @Override
    public List<SysRoleVo> selectRoleAll() {
        return this.selectRoleList(new SysRoleBo());
    }

    /**
     * 閺嶈宓侀悽銊﹀煕ID閼惧嘲褰囩憴鎺曞闁瀚ㄥ鍡楀灙鐞?
     *
     * @param userId 閻劍鍩汭D
     * @return 闁鑵戠憴鎺曞ID閸掓銆?
     */
    @Override
    public List<Long> selectRoleListByUserId(Long userId) {
        List<SysRoleVo> list = baseMapper.selectRolesByUserId(userId);
        return StreamUtils.toList(list, SysRoleVo::getRoleId);
    }

    /**
     * 闁俺绻冪憴鎺曞ID閺屻儴顕楃憴鎺曞
     *
     * @param roleId 鐟欐帟澹奍D
     * @return 鐟欐帟澹婄€电钖勬穱鈩冧紖
     */
    @Override
    public SysRoleVo selectRoleById(Long roleId) {
        return baseMapper.selectRoleById(roleId);
    }

    /**
     * 闁俺绻冪憴鎺曞ID娑撳弶鐓＄拠銏ｎ潡閼?
     *
     * @param roleIds 鐟欐帟澹奍D娑?
     * @return 鐟欐帟澹婇崚妤勩€冩穱鈩冧紖
     */
    @Override
    public List<SysRoleVo> selectRoleByIds(List<Long> roleIds) {
        return baseMapper.selectRoleList(new LambdaQueryWrapper<SysRole>()
            .eq(SysRole::getStatus, SystemConstants.NORMAL)
            .in(CollUtil.isNotEmpty(roleIds), SysRole::getRoleId, roleIds));
    }

    /**
     * 閺嶏繝鐛欑憴鎺曞閸氬秶袨閺勵垰鎯侀崬顖欑
     *
     * @param role 鐟欐帟澹婃穱鈩冧紖
     * @return 缂佹挻鐏?
     */
    @Override
    public boolean checkRoleNameUnique(SysRoleBo role) {
        boolean exist = baseMapper.exists(new LambdaQueryWrapper<SysRole>()
            .eq(SysRole::getRoleName, role.getRoleName())
            .ne(ObjectUtil.isNotNull(role.getRoleId()), SysRole::getRoleId, role.getRoleId()));
        return !exist;
    }

    /**
     * 閺嶏繝鐛欑憴鎺曞閺夊啴妾洪弰顖氭儊閸烆垯绔?
     *
     * @param role 鐟欐帟澹婃穱鈩冧紖
     * @return 缂佹挻鐏?
     */
    @Override
    public boolean checkRoleKeyUnique(SysRoleBo role) {
        boolean exist = baseMapper.exists(new LambdaQueryWrapper<SysRole>()
            .eq(SysRole::getRoleKey, role.getRoleKey())
            .ne(ObjectUtil.isNotNull(role.getRoleId()), SysRole::getRoleId, role.getRoleId()));
        return !exist;
    }

    /**
     * 閺嶏繝鐛欑憴鎺曞閺勵垰鎯侀崗浣筋啅閹垮秳缍?
     *
     * @param role 鐟欐帟澹婃穱鈩冧紖
     */
    @Override
    public void checkRoleAllowed(SysRoleBo role) {
        if (ObjectUtil.isNotNull(role.getRoleId()) && LoginHelper.isSuperAdmin(role.getRoleId())) {
            throw new ServiceException("操作失败");
        }
        String[] keys = new String[]{TenantConstants.SUPER_ADMIN_ROLE_KEY, TenantConstants.TENANT_ADMIN_ROLE_KEY};
        // 閺傛澘顤冩稉宥呭帒鐠侀晲濞囬悽?缁狅紕鎮婇崨妯荤垼鐠囧棛顑?
        if (ObjectUtil.isNull(role.getRoleId())
            && StringUtils.equalsAny(role.getRoleKey(), keys)) {
            throw new ServiceException("娑撳秴鍘戠拋闀愬▏閻劎閮寸紒鐔峰敶缂冾喚顓搁悶鍡楁喅鐟欐帟澹婇弽鍥槕缁?");
        }
        // 娣囶喗鏁兼稉宥呭帒鐠侀晲鎱ㄩ弨?缁狅紕鎮婇崨妯荤垼鐠囧棛顑?
        if (ObjectUtil.isNotNull(role.getRoleId())) {
            SysRole sysRole = baseMapper.selectById(role.getRoleId());
            // 婵″倹鐏夐弽鍥槕缁楋缚绗夐惄鍝ョ搼 閸掋倖鏌囨稉杞版叏閺€閫涚啊缁狅紕鎮婇崨妯荤垼鐠囧棛顑?
            if (!StringUtils.equals(sysRole.getRoleKey(), role.getRoleKey())) {
                if (StringUtils.equalsAny(sysRole.getRoleKey(), keys)) {
                    throw new ServiceException("娑撳秴鍘戠拋闀愭叏閺€鍦兇缂佺喎鍞寸純顔绢吀閻炲棗鎲崇憴鎺曞閺嶅洩鐦戠粭?");
                } else if (StringUtils.equalsAny(role.getRoleKey(), keys)) {
                    throw new ServiceException("娑撳秴鍘戠拋闀愬▏閻劎閮寸紒鐔峰敶缂冾喚顓搁悶鍡楁喅鐟欐帟澹婇弽鍥槕缁?");
                }
            }
        }
    }

    /**
     * 閺嶏繝鐛欑憴鎺曞閺勵垰鎯侀張澶嬫殶閹诡喗娼堥梽?
     *
     * @param roleId 鐟欐帟澹奿d
     */
    @Override
    public void checkRoleDataScope(Long roleId) {
        if (ObjectUtil.isNull(roleId)) {
            return;
        }
        this.checkRoleDataScope(Collections.singletonList(roleId));
    }

    /**
     * 閺嶏繝鐛欑憴鎺曞閺勵垰鎯侀張澶嬫殶閹诡喗娼堥梽?
     *
     * @param roleIds 鐟欐帟澹奍D閸掓銆冮敍鍫熸暜閹镐椒绱堕崡鏇氶嚋ID閿?
     */
    @Override
    public void checkRoleDataScope(List<Long> roleIds) {
        if (CollUtil.isEmpty(roleIds) || LoginHelper.isSuperAdmin()) {
            return;
        }
        long count = baseMapper.selectRoleCount(roleIds);
        if (count != roleIds.size()) {
            throw new ServiceException("操作失败");
        }
    }

    /**
     * 闁俺绻冪憴鎺曞ID閺屻儴顕楃憴鎺曞娴ｈ法鏁ら弫浼村櫤
     *
     * @param roleId 鐟欐帟澹奍D
     * @return 缂佹挻鐏?
     */
    @Override
    public long countUserRoleByRoleId(Long roleId) {
        return userRoleMapper.selectCount(new LambdaQueryWrapper<SysUserRole>().eq(SysUserRole::getRoleId, roleId));
    }

    /**
     * 閺傛澘顤冩穱婵嗙摠鐟欐帟澹婃穱鈩冧紖
     *
     * @param bo 鐟欐帟澹婃穱鈩冧紖
     * @return 缂佹挻鐏?
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertRole(SysRoleBo bo) {
        SysRole role = MapstructUtils.convert(bo, SysRole.class);
        // 閺傛澘顤冪憴鎺曞娣団剝浼?
        baseMapper.insert(role);
        bo.setRoleId(role.getRoleId());
        return insertRoleMenu(bo);
    }

    /**
     * 娣囶喗鏁兼穱婵嗙摠鐟欐帟澹婃穱鈩冧紖
     *
     * @param bo 鐟欐帟澹婃穱鈩冧紖
     * @return 缂佹挻鐏?
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateRole(SysRoleBo bo) {
        SysRole role = MapstructUtils.convert(bo, SysRole.class);

        if (SystemConstants.DISABLE.equals(role.getStatus()) && this.countUserRoleByRoleId(role.getRoleId()) > 0) {
            throw new ServiceException("鐟欐帟澹婂鎻掑瀻闁板稄绱濇稉宥堝厴缁備胶鏁?");
        }
        // 娣囶喗鏁肩憴鎺曞娣団剝浼?
        baseMapper.updateById(role);
        // 閸掔娀娅庣憴鎺曞娑撳氦褰嶉崡鏇炲彠閼?
        roleMenuMapper.delete(new LambdaQueryWrapper<SysRoleMenu>().eq(SysRoleMenu::getRoleId, role.getRoleId()));
        return insertRoleMenu(bo);
    }

    /**
     * 娣囶喗鏁肩憴鎺曞閻樿埖鈧?
     *
     * @param roleId 鐟欐帟澹奍D
     * @param status 鐟欐帟澹婇悩鑸碘偓?
     * @return 缂佹挻鐏?
     */
    @Override
    public int updateRoleStatus(Long roleId, String status) {
        if (SystemConstants.DISABLE.equals(status) && this.countUserRoleByRoleId(roleId) > 0) {
            throw new ServiceException("鐟欐帟澹婂鎻掑瀻闁板稄绱濇稉宥堝厴缁備胶鏁?");
        }
        return baseMapper.update(null,
            new LambdaUpdateWrapper<SysRole>()
                .set(SysRole::getStatus, status)
                .eq(SysRole::getRoleId, roleId));
    }

    /**
     * 娣囶喗鏁奸弫鐗堝祦閺夊啴妾烘穱鈩冧紖
     *
     * @param bo 鐟欐帟澹婃穱鈩冧紖
     * @return 缂佹挻鐏?
     */
    @CacheEvict(cacheNames = CacheNames.SYS_ROLE_CUSTOM, key = "#bo.roleId")
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int authDataScope(SysRoleBo bo) {
        SysRole role = MapstructUtils.convert(bo, SysRole.class);
        // 娣囶喗鏁肩憴鎺曞娣団剝浼?
        baseMapper.updateById(role);
        // 閸掔娀娅庣憴鎺曞娑撳酣鍎撮梻銊ュ彠閼?
        roleDeptMapper.delete(new LambdaQueryWrapper<SysRoleDept>().eq(SysRoleDept::getRoleId, role.getRoleId()));
        // 閺傛澘顤冪憴鎺曞閸滃矂鍎撮梻銊や繆閹垽绱欓弫鐗堝祦閺夊啴妾洪敍?
        return insertRoleDept(bo);
    }

    /**
     * 閺傛澘顤冪憴鎺曞閼挎粌宕熸穱鈩冧紖
     *
     * @param role 鐟欐帟澹婄€电钖?
     */
    private int insertRoleMenu(SysRoleBo role) {
        int rows = 1;
        // 閺傛澘顤冮悽銊﹀煕娑撳氦顫楅懝鑼吀閻?
        List<SysRoleMenu> list = new ArrayList<>();
        for (Long menuId : role.getMenuIds()) {
            SysRoleMenu rm = new SysRoleMenu();
            rm.setRoleId(role.getRoleId());
            rm.setMenuId(menuId);
            list.add(rm);
        }
        if (CollUtil.isNotEmpty(list)) {
            rows = roleMenuMapper.insertBatch(list) ? list.size() : 0;
        }
        return rows;
    }

    /**
     * 閺傛澘顤冪憴鎺曞闁劑妫穱鈩冧紖(閺佺増宓侀弶鍐)
     *
     * @param role 鐟欐帟澹婄€电钖?
     */
    private int insertRoleDept(SysRoleBo role) {
        int rows = 1;
        // 閺傛澘顤冪憴鎺曞娑撳酣鍎撮梻顭掔礄閺佺増宓侀弶鍐閿涘顓搁悶?
        List<SysRoleDept> list = new ArrayList<>();
        for (Long deptId : role.getDeptIds()) {
            SysRoleDept rd = new SysRoleDept();
            rd.setRoleId(role.getRoleId());
            rd.setDeptId(deptId);
            list.add(rd);
        }
        if (CollUtil.isNotEmpty(list)) {
            rows = roleDeptMapper.insertBatch(list) ? list.size() : 0;
        }
        return rows;
    }

    /**
     * 闁俺绻冪憴鎺曞ID閸掔娀娅庣憴鎺曞
     *
     * @param roleId 鐟欐帟澹奍D
     * @return 缂佹挻鐏?
     */
    @CacheEvict(cacheNames = CacheNames.SYS_ROLE_CUSTOM, key = "#roleId")
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteRoleById(Long roleId) {
        // 閸掔娀娅庣憴鎺曞娑撳氦褰嶉崡鏇炲彠閼?
        roleMenuMapper.delete(new LambdaQueryWrapper<SysRoleMenu>().eq(SysRoleMenu::getRoleId, roleId));
        // 閸掔娀娅庣憴鎺曞娑撳酣鍎撮梻銊ュ彠閼?
        roleDeptMapper.delete(new LambdaQueryWrapper<SysRoleDept>().eq(SysRoleDept::getRoleId, roleId));
        return baseMapper.deleteById(roleId);
    }

    /**
     * 閹靛綊鍣洪崚鐘绘珟鐟欐帟澹婃穱鈩冧紖
     *
     * @param roleIds 闂団偓鐟曚礁鍨归梽銈囨畱鐟欐帟澹奍D
     * @return 缂佹挻鐏?
     */
    @CacheEvict(cacheNames = CacheNames.SYS_ROLE_CUSTOM, allEntries = true)
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteRoleByIds(List<Long> roleIds) {
        this.checkRoleDataScope(roleIds);
        List<SysRole> roles = baseMapper.selectByIds(roleIds);
        for (SysRole role : roles) {
            checkRoleAllowed(BeanUtil.toBean(role, SysRoleBo.class));
            if (countUserRoleByRoleId(role.getRoleId()) > 0) {
                throw new ServiceException(String.format("%1$s瀹告彃鍨庨柊宥忕礉娑撳秷鍏橀崚鐘绘珟!", role.getRoleName()));
            }
        }
        // 閸掔娀娅庣憴鎺曞娑撳氦褰嶉崡鏇炲彠閼?
        roleMenuMapper.delete(new LambdaQueryWrapper<SysRoleMenu>().in(SysRoleMenu::getRoleId, roleIds));
        // 閸掔娀娅庣憴鎺曞娑撳酣鍎撮梻銊ュ彠閼?
        roleDeptMapper.delete(new LambdaQueryWrapper<SysRoleDept>().in(SysRoleDept::getRoleId, roleIds));
        return baseMapper.deleteByIds(roleIds);
    }

    /**
     * 閸欐牗绉烽幒鍫熸綀閻劍鍩涚憴鎺曞
     *
     * @param userRole 閻劍鍩涢崪宀冾潡閼规彃鍙ч懕鏂句繆閹?
     * @return 缂佹挻鐏?
     */
    @Override
    public int deleteAuthUser(SysUserRole userRole) {
        if (LoginHelper.getUserId().equals(userRole.getUserId())) {
            throw new ServiceException("娑撳秴鍘戠拋闀愭叏閺€鐟扮秼閸撳秶鏁ら幋鐤潡閼?");
        }
        int rows = userRoleMapper.delete(new LambdaQueryWrapper<SysUserRole>()
            .eq(SysUserRole::getRoleId, userRole.getRoleId())
            .eq(SysUserRole::getUserId, userRole.getUserId()));
        if (rows > 0) {
            cleanOnlineUser(List.of(userRole.getUserId()));
        }
        return rows;
    }

    /**
     * 閹靛綊鍣洪崣鏍ㄧХ閹哄牊娼堥悽銊﹀煕鐟欐帟澹?
     *
     * @param roleId  鐟欐帟澹奍D
     * @param userIds 闂団偓鐟曚礁褰囧☉鍫熷房閺夊啰娈戦悽銊﹀煕閺佺増宓両D
     * @return 缂佹挻鐏?
     */
    @Override
    public int deleteAuthUsers(Long roleId, Long[] userIds) {
        List<Long> ids = List.of(userIds);
        if (ids.contains(LoginHelper.getUserId())) {
            throw new ServiceException("娑撳秴鍘戠拋闀愭叏閺€鐟扮秼閸撳秶鏁ら幋鐤潡閼?");
        }
        int rows = userRoleMapper.delete(new LambdaQueryWrapper<SysUserRole>()
            .eq(SysUserRole::getRoleId, roleId)
            .in(SysUserRole::getUserId, ids));
        if (rows > 0) {
            cleanOnlineUser(ids);
        }
        return rows;
    }

    /**
     * 閹靛綊鍣洪柅澶嬪閹哄牊娼堥悽銊﹀煕鐟欐帟澹?
     *
     * @param roleId  鐟欐帟澹奍D
     * @param userIds 闂団偓鐟曚焦宸块弶鍐畱閻劍鍩涢弫鐗堝祦ID
     * @return 缂佹挻鐏?
     */
    @Override
    public int insertAuthUsers(Long roleId, Long[] userIds) {
        // 閺傛澘顤冮悽銊﹀煕娑撳氦顫楅懝鑼吀閻?
        int rows = 1;
        List<Long> ids = List.of(userIds);
        if (ids.contains(LoginHelper.getUserId())) {
            throw new ServiceException("娑撳秴鍘戠拋闀愭叏閺€鐟扮秼閸撳秶鏁ら幋鐤潡閼?");
        }
        List<SysUserRole> list = StreamUtils.toList(ids, userId -> {
            SysUserRole ur = new SysUserRole();
            ur.setUserId(userId);
            ur.setRoleId(roleId);
            return ur;
        });
        if (CollUtil.isNotEmpty(list)) {
            rows = userRoleMapper.insertBatch(list) ? list.size() : 0;
        }
        if (rows > 0) {
            cleanOnlineUser(ids);
        }
        return rows;
    }

    /**
     * 閺嶈宓佺憴鎺曞ID濞撳懘娅庣拠銉潡閼规彃鍙ч懕鏃傛畱閹碘偓閺堝婀痪璺ㄦ暏閹撮娈戦惂璇茬秿閻樿埖鈧緤绱欓煪銏犲毉閸︺劎鍤庨悽銊﹀煕閿?
     *
     * <p>
     * 閸忓牆鍨介弬顓☆潡閼瑰弶妲搁崥锔剧拨鐎规氨鏁ら幋鍑ょ礉閼汇儲妫ょ紒鎴濈暰閸掓瑧娲块幒銉ㄧ箲閸?
     * 閻掕泛鎮楅柆宥呭坊瑜版挸澧犻幍鈧張澶婃躬缁剧笍oken閿涘本鐓￠幍鐐閺堝顕氱憴鎺曞閻ㄥ嫮鏁ら幋宄拌嫙瀵搫鍩楅惂璇插毉
     * 濞夈劍鍓伴敍姘躬缁捐法鏁ら幋鐑藉櫤鏉╁洤銇囬弮璁圭礉閹垮秳缍旈崣顖濆厴鐎佃壈鍤?Redis 闂冭顢ｉ敍宀勬付鐠嬨劍鍘х拫鍐暏
     * </p>
     *
     * @param roleId 鐟欐帟澹奍D
     */
    @Override
    public void cleanOnlineUserByRole(Long roleId) {
        // 婵″倹鐏夌憴鎺曞閺堫亞绮︾€规氨鏁ら幋?閻╁瓨甯存潻鏂挎礀
        Long num = userRoleMapper.selectCount(new LambdaQueryWrapper<SysUserRole>().eq(SysUserRole::getRoleId, roleId));
        if (num == 0) {
            return;
        }
        List<String> keys = StpUtil.searchTokenValue("", 0, -1, false);
        if (CollUtil.isEmpty(keys)) {
            return;
        }
        // 鐟欐帟澹婇崗瀹犱粓閻ㄥ嫬婀痪璺ㄦ暏閹寸兘鍣烘潻鍥с亣娴兼艾顕遍懛纾杄dis闂冭顢ｉ崡锟犮€?鐠嬨劍鍘ч幙宥勭稊
        keys.parallelStream().forEach(key -> {
            String token = StringUtils.substringAfterLast(key, ":");
            // 婵″倹鐏夊鑼病鏉╁洦婀￠崚娆掔儲鏉?
            if (StpUtil.stpLogic.getTokenActiveTimeoutByToken(token) < -1) {
                return;
            }
            LoginUser loginUser = LoginHelper.getLoginUser(token);
            if (ObjectUtil.isNull(loginUser) || CollUtil.isEmpty(loginUser.getRoles())) {
                return;
            }
            if (loginUser.getRoles().stream().anyMatch(r -> r.getRoleId().equals(roleId))) {
                try {
                    StpUtil.logoutByTokenValue(token);
                } catch (NotLoginException ignored) {
                }
            }
        });
    }

    /**
     * 閺嶈宓侀悽銊﹀煕ID閸掓銆冨〒鍛存珟鐎电懓绨查崷銊у殠閻劍鍩涢惃鍕瑜版洜濮搁幀渚婄礄闊垹鍤幐鍥х暰閻劍鍩涢敍?
     *
     * <p>
     * 闁秴宸昏ぐ鎾冲閹碘偓閺堝婀痪绺弌ken閿涘苯灏柊宥囨暏閹寸īD閸掓銆冩稉顓犳畱閻劍鍩涢敍灞藉繁閸掑墎娅ラ崙?
     * 濞夈劍鍓伴敍姘躬缁捐法鏁ら幋鐑藉櫤鏉╁洤銇囬弮璁圭礉閹垮秳缍旈崣顖濆厴鐎佃壈鍤?Redis 闂冭顢ｉ敍宀勬付鐠嬨劍鍘х拫鍐暏
     * </p>
     *
     * @param userIds 闂団偓鐟曚焦绔婚梽銈囨畱閻劍鍩汭D閸掓銆?
     */
    @Override
    public void cleanOnlineUser(List<Long> userIds) {
        List<String> keys = StpUtil.searchTokenValue("", 0, -1, false);
        if (CollUtil.isEmpty(keys)) {
            return;
        }
        // 鐟欐帟澹婇崗瀹犱粓閻ㄥ嫬婀痪璺ㄦ暏閹寸兘鍣烘潻鍥с亣娴兼艾顕遍懛纾杄dis闂冭顢ｉ崡锟犮€?鐠嬨劍鍘ч幙宥勭稊
        keys.parallelStream().forEach(key -> {
            String token = StringUtils.substringAfterLast(key, ":");
            // 婵″倹鐏夊鑼病鏉╁洦婀￠崚娆掔儲鏉?
            if (StpUtil.stpLogic.getTokenActiveTimeoutByToken(token) < -1) {
                return;
            }
            LoginUser loginUser = LoginHelper.getLoginUser(token);
            if (ObjectUtil.isNull(loginUser)) {
                return;
            }
            if (userIds.contains(loginUser.getUserId())) {
                try {
                    StpUtil.logoutByTokenValue(token);
                } catch (NotLoginException ignored) {
                }
            }
        });
    }

    /**
     * 閺嶈宓佺憴鎺曞 ID 閸掓銆冮弻銉嚄鐟欐帟澹婇崥宥囆為弰鐘茬殸閸忓磭閮?
     *
     * @param roleIds 鐟欐帟澹?ID 閸掓銆?
     * @return Map閿涘苯鍙炬稉?key 娑撻缚顫楅懝?ID閿涘瘉alue 娑撳搫顕惔鏃傛畱鐟欐帟澹婇崥宥囆?
     */
    @Override
    public Map<Long, String> selectRoleNamesByIds(List<Long> roleIds) {
        if (CollUtil.isEmpty(roleIds)) {
            return Collections.emptyMap();
        }
        List<SysRole> list = baseMapper.selectList(
            new LambdaQueryWrapper<SysRole>()
                .select(SysRole::getRoleId, SysRole::getRoleName)
                .in(SysRole::getRoleId, roleIds)
        );
        return StreamUtils.toMap(list, SysRole::getRoleId, SysRole::getRoleName);
    }

}
