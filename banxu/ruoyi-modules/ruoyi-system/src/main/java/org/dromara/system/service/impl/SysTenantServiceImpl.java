package org.dromara.system.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.crypto.digest.BCrypt;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.constant.CacheNames;
import org.dromara.common.core.constant.Constants;
import org.dromara.common.core.constant.SystemConstants;
import org.dromara.common.core.constant.TenantConstants;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.service.WorkflowService;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.SpringUtils;
import org.dromara.common.core.utils.StreamUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.cache.utils.CacheUtils;
import org.dromara.common.tenant.core.TenantEntity;
import org.dromara.common.tenant.helper.TenantHelper;
import org.dromara.system.domain.*;
import org.dromara.system.domain.bo.SysTenantBo;
import org.dromara.system.domain.vo.SysTenantVo;
import org.dromara.system.mapper.*;
import org.dromara.system.service.ISysTenantService;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

/**
 * 缂佸鍠愰崺姹糴rvice濞戞挻鑹炬慨鐔轰沪閸屾凹妲遍柣?
 *
 * @author Michelle.Chung
 */
@RequiredArgsConstructor
@Service
public class SysTenantServiceImpl implements ISysTenantService {

    private final SysTenantMapper baseMapper;
    private final SysTenantPackageMapper tenantPackageMapper;
    private final SysUserMapper userMapper;
    private final SysDeptMapper deptMapper;
    private final SysRoleMapper roleMapper;
    private final SysRoleMenuMapper roleMenuMapper;
    private final SysRoleDeptMapper roleDeptMapper;
    private final SysUserRoleMapper userRoleMapper;
    private final SysDictTypeMapper dictTypeMapper;
    private final SysDictDataMapper dictDataMapper;
    private final SysConfigMapper configMapper;

    /**
     * 闁哄被鍎撮妤冪矓閻旂鐓?
     */
    @Override
    public SysTenantVo queryById(Long id) {
        return baseMapper.selectVoById(id);
    }

    /**
     * 闁糕晞妗ㄧ花顒傜矓閻旂鐓旾D闁哄被鍎撮妤冪矓閻旂鐓?
     */
    @Cacheable(cacheNames = CacheNames.SYS_TENANT, key = "#tenantId")
    @Override
    public SysTenantVo queryByTenantId(String tenantId) {
        return baseMapper.selectVoOne(new LambdaQueryWrapper<SysTenant>().eq(SysTenant::getTenantId, tenantId));
    }

    /**
     * 闁哄被鍎撮妤冪矓閻旂鐓曢柛鎺擃殙閵?
     */
    @Override
    public TableDataInfo<SysTenantVo> queryPageList(SysTenantBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SysTenant> lqw = buildQueryWrapper(bo);
        Page<SysTenantVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 闁哄被鍎撮妤冪矓閻旂鐓曢柛鎺擃殙閵?
     */
    @Override
    public List<SysTenantVo> queryList(SysTenantBo bo) {
        LambdaQueryWrapper<SysTenant> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<SysTenant> buildQueryWrapper(SysTenantBo bo) {
        LambdaQueryWrapper<SysTenant> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), SysTenant::getTenantId, bo.getTenantId());
        lqw.like(StringUtils.isNotBlank(bo.getContactUserName()), SysTenant::getContactUserName, bo.getContactUserName());
        lqw.eq(StringUtils.isNotBlank(bo.getContactPhone()), SysTenant::getContactPhone, bo.getContactPhone());
        lqw.like(StringUtils.isNotBlank(bo.getCompanyName()), SysTenant::getCompanyName, bo.getCompanyName());
        lqw.eq(StringUtils.isNotBlank(bo.getLicenseNumber()), SysTenant::getLicenseNumber, bo.getLicenseNumber());
        lqw.eq(StringUtils.isNotBlank(bo.getAddress()), SysTenant::getAddress, bo.getAddress());
        lqw.eq(StringUtils.isNotBlank(bo.getIntro()), SysTenant::getIntro, bo.getIntro());
        lqw.like(StringUtils.isNotBlank(bo.getDomain()), SysTenant::getDomain, bo.getDomain());
        lqw.eq(bo.getPackageId() != null, SysTenant::getPackageId, bo.getPackageId());
        lqw.eq(bo.getExpireTime() != null, SysTenant::getExpireTime, bo.getExpireTime());
        lqw.eq(bo.getAccountCount() != null, SysTenant::getAccountCount, bo.getAccountCount());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), SysTenant::getStatus, bo.getStatus());
        lqw.orderByAsc(SysTenant::getId);
        return lqw;
    }

    /**
     * 闁哄倹婢橀·鍐矓閻旂鐓?
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean insertByBo(SysTenantBo bo) {
        SysTenant add = MapstructUtils.convert(bo, SysTenant.class);

        // 闁兼儳鍢茶ぐ鍥箥閳ь剟寮垫径宀婃匠闁规挳顥撶槐顏堝矗?
        List<String> tenantIds = baseMapper.selectObjs(
            new LambdaQueryWrapper<SysTenant>().select(SysTenant::getTenantId), x -> {
                return Convert.toStr(x);
            });
        String tenantId = generateTenantId(tenantIds);
        add.setTenantId(tenantId);
        boolean flag = baseMapper.insert(add) > 0;
        if (!flag) {
            throw new ServiceException("操作失败");
        }
        bo.setId(add.getId());

        // 闁哄秷顫夊畵浣圭附濡ゅ拋妯€闁告帗绋戠紓鎾舵喆閹烘洖顥?
        Long roleId = createTenantRole(tenantId, bo.getPackageId());

        // 闁告帗绋戠紓鎾绘焾閵娾晜锛? 闁稿浚鍓欏鍐触瀹ュ棙笑闂侇喓鍔戝Λ顒勫触瀹ュ泦?
        SysDept dept = new SysDept();
        dept.setTenantId(tenantId);
        dept.setDeptName(bo.getCompanyName());
        dept.setParentId(Constants.TOP_PARENT_ID);
        dept.setAncestors(Constants.TOP_PARENT_ID.toString());
        deptMapper.insert(dept);
        Long deptId = dept.getDeptId();

        // 閻熸瑦甯熸竟濠囧椽瀹€鍕姤闂傚倶鍔岄崣褔鎳曢弮鍥モ偓?
        SysRoleDept roleDept = new SysRoleDept();
        roleDept.setRoleId(roleId);
        roleDept.setDeptId(deptId);
        roleDeptMapper.insert(roleDept);

        // 闁告帗绋戠紓鎾跺寲閼姐倗鍩犻柣顫妽閸?
        SysUser user = new SysUser();
        user.setTenantId(tenantId);
        user.setUserName(bo.getUsername());
        user.setNickName(bo.getUsername());
        user.setPassword(BCrypt.hashpw(bo.getPassword()));
        user.setDeptId(deptId);
        userMapper.insert(user);
        //闁哄倹婢橀·鍐寲閼姐倗鍩犻柣顫妽閸╂盯宕ユ惔顖滅濮掓稒顭堥鏄忋亹閹惧啿顤呴柣顫妽閸╂稒绋夊ú顏勫姤闂傚倶鍔庡▓鎴犳嫻閻旇崵鐓戝ù?
        SysDept sd = new SysDept();
        sd.setLeader(user.getUserId());
        sd.setDeptId(deptId);
        deptMapper.updateById(sd);

        // 闁活潿鍔嶉崺娑㈠椽瀹€鍐炬健闁艰褰冮崣褔鎳曢弮鍥モ偓?
        SysUserRole userRole = new SysUserRole();
        userRole.setUserId(user.getUserId());
        userRole.setRoleId(roleId);
        userRoleMapper.insert(userRole);

        String defaultTenantId = TenantConstants.DEFAULT_TENANT_ID;
        List<SysDictType> dictTypeList = dictTypeMapper.selectList(
            new LambdaQueryWrapper<SysDictType>().eq(SysDictType::getTenantId, defaultTenantId));
        List<SysDictData> dictDataList = dictDataMapper.selectList(
            new LambdaQueryWrapper<SysDictData>().eq(SysDictData::getTenantId, defaultTenantId));
        for (SysDictType dictType : dictTypeList) {
            dictType.setDictId(null);
            dictType.setTenantId(tenantId);
            dictType.setCreateDept(null);
            dictType.setCreateBy(null);
            dictType.setCreateTime(null);
            dictType.setUpdateBy(null);
            dictType.setUpdateTime(null);
        }
        for (SysDictData dictData : dictDataList) {
            dictData.setDictCode(null);
            dictData.setTenantId(tenantId);
            dictData.setCreateDept(null);
            dictData.setCreateBy(null);
            dictData.setCreateTime(null);
            dictData.setUpdateBy(null);
            dictData.setUpdateTime(null);
        }
        dictTypeMapper.insertBatch(dictTypeList);
        dictDataMapper.insertBatch(dictDataList);

        List<SysConfig> sysConfigList = configMapper.selectList(
            new LambdaQueryWrapper<SysConfig>().eq(SysConfig::getTenantId, defaultTenantId));
        for (SysConfig config : sysConfigList) {
            config.setConfigId(null);
            config.setTenantId(tenantId);
            config.setCreateDept(null);
            config.setCreateBy(null);
            config.setCreateTime(null);
            config.setUpdateBy(null);
            config.setUpdateTime(null);
        }
        configMapper.insertBatch(sysConfigList);

        // 闁哄牜浜滅槐鎴﹀触椤栨矮绱ｅù锝嗙矋缁侊附绋夊鍡椻挃閻炴稑濂旂粭鍛村棘鐟欏嫭鎯欏ù?
        if (SpringUtils.getProperty("warm-flow.enabled", Boolean.class, false)) {
            WorkflowService workflowService = SpringUtils.getBean(WorkflowService.class);
            // 闁哄倹婢橀·鍐矓閻旂鐓曟繛缈犺兌閳昏偐鈧鐭粻?
            workflowService.syncDef(tenantId);
        }
        return true;
    }

    /**
     * 闁汇垻鍠愰崹姘辩矓閻旂鐓昳d
     *
     * @param tenantIds 鐎圭寮跺﹢浣虹矓閻旂鐓昳d闁告帗顨夐妴?
     * @return 缂佸鍠愰崺娌琩
     */
    private String generateTenantId(List<String> tenantIds) {
        // 闂傚懎绻戝┃鈧柣銏㈠枑閸?濞?
        String numbers = RandomUtil.randomNumbers(6);
        // 闁告帇鍊栭弻鍥及椤栨碍鍎婇悗娑櫭﹢顏堟晬鐏炵瓔娲ら柡瀣矊閻°劑宕烽妸銉ョ仧闂佹彃绉甸弻濠囨偨閻旂鐏?
        if (tenantIds.contains(numbers)) {
            return generateTenantId(tenantIds);
        }
        return numbers;
    }

    /**
     * 闁哄秷顫夊畵浣虹矓閻旂鐓曢柤鎸庣矊瀹曠喖宕氬☉妯肩处缂佸鍠愰崺娑氭喆閹烘洖顥?
     *
     * @param tenantId  缂佸鍠愰崺娑氱磽閺嵮冨▏
     * @param packageId 缂佸鍠愰崺娑欑附濡ゅ拋妯€id
     * @return 閻熸瑦甯熸竟濂縟
     */
    private Long createTenantRole(String tenantId, Long packageId) {
        // 闁兼儳鍢茶ぐ鍥╃矓閻旂鐓曞┑鍌涱殜椤?
        SysTenantPackage tenantPackage = tenantPackageMapper.selectById(packageId);
        if (ObjectUtil.isNull(tenantPackage)) {
            throw new ServiceException("操作失败");
        }
        // 闁兼儳鍢茶ぐ鍥ㄧ附濡ゅ拋妯€闁兼寧绮屽畷鐒沝
        List<Long> menuIds = StringUtils.splitTo(tenantPackage.getMenuIds(), Convert::toLong);

        // 闁告帗绋戠紓鎾舵喆閹烘洖顥?
        SysRole role = new SysRole();
        role.setTenantId(tenantId);
        role.setRoleName(TenantConstants.TENANT_ADMIN_ROLE_NAME);
        role.setRoleKey(TenantConstants.TENANT_ADMIN_ROLE_KEY);
        role.setRoleSort(1);
        role.setStatus(SystemConstants.NORMAL);
        roleMapper.insert(role);
        Long roleId = role.getRoleId();

        // 闁告帗绋戠紓鎾舵喆閹烘洖顥忛柤鎸庣矊瀹?
        List<SysRoleMenu> roleMenus = new ArrayList<>(menuIds.size());
        menuIds.forEach(menuId -> {
            SysRoleMenu roleMenu = new SysRoleMenu();
            roleMenu.setRoleId(roleId);
            roleMenu.setMenuId(menuId);
            roleMenus.add(roleMenu);
        });
        roleMenuMapper.insertBatch(roleMenus);

        return roleId;
    }

    /**
     * 濞ｅ浂鍠楅弫鑲╃矓閻旂鐓?
     */
    @CacheEvict(cacheNames = CacheNames.SYS_TENANT, key = "#bo.tenantId")
    @Override
    public Boolean updateByBo(SysTenantBo bo) {
        SysTenant tenant = MapstructUtils.convert(bo, SysTenant.class);
        tenant.setTenantId(null);
        tenant.setPackageId(null);
        return baseMapper.updateById(tenant) > 0;
    }

    /**
     * 濞ｅ浂鍠楅弫鑲╃矓閻旂鐓曢柣妯垮煐閳?
     *
     * @param bo 缂佸鍠愰崺娑欑┍閳╁啩绱?
     * @return 缂備焦鎸婚悘?
     */
    @CacheEvict(cacheNames = CacheNames.SYS_TENANT, key = "#bo.tenantId")
    @Override
    public int updateTenantStatus(SysTenantBo bo) {
        SysTenant tenant = new SysTenant();
        tenant.setId(bo.getId());
        tenant.setStatus(bo.getStatus());
        return baseMapper.updateById(tenant);
    }

    /**
     * 闁哄稄绻濋悰娆戠矓閻旂鐓曢柡鍕靛灠閹線宕楁担绛嬪晠闁瑰灝绉崇紞?
     *
     * @param tenantId 缂佸鍠愰崺姹璂
     */
    @Override
    public void checkTenantAllowed(String tenantId) {
        if (ObjectUtil.isNotNull(tenantId) && TenantConstants.DEFAULT_TENANT_ID.equals(tenantId)) {
            throw new ServiceException("操作失败");
        }
    }

    /**
     * 闁归潧缍婇崳娲礆閻樼粯鐝熺紒澶屽枑閸?
     */
    @CacheEvict(cacheNames = CacheNames.SYS_TENANT, allEntries = true)
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            // 闁稿鐭粩瀛樼濞戞鐟归柛鏂衡偓鑼憪闁汇劌瀚悧搴㈩殽?闁告帇鍊栭弻鍥及椤栨碍鍎婇梻鍥ｅ亾閻熸洑鐒﹂悧搴㈩殽?
            if (ids.contains(TenantConstants.SUPER_ADMIN_ID)) {
                throw new ServiceException("閻℃帒鎳愰鍝ョ矓閻旂鐓曞☉鎾崇Х閸忔﹢宕氶悩缁樼彑");
            }
        }
        return baseMapper.deleteByIds(ids) > 0;
    }

    /**
     * 闁哄稄绻濋悰娆愬娴ｉ鐟归柛姘Ф琚ㄩ柡鍕靛灠閹線宕娆戭伇
     */
    @Override
    public boolean checkCompanyNameUnique(SysTenantBo bo) {
        boolean exist = baseMapper.exists(new LambdaQueryWrapper<SysTenant>()
            .eq(SysTenant::getCompanyName, bo.getCompanyName())
            .ne(ObjectUtil.isNotNull(bo.getTenantId()), SysTenant::getTenantId, bo.getTenantId()));
        return !exist;
    }

    /**
     * 闁哄稄绻濋悰娆戞嫻閿曗偓瑜版寧鎷呭▎鎿冩澓
     */
    @Override
    public boolean checkAccountBalance(String tenantId) {
        SysTenantVo tenant = SpringUtils.getAopProxy(this).queryByTenantId(tenantId);
        // 濠碘€冲€归悘澶嬫媴濞嗘搩鏉哄☉?1濞寸媴缍€閵嗗啯绋夊澶嬵€欓柛?
        if (tenant.getAccountCount() == -1) {
            return true;
        }
        Long userNumber = userMapper.selectCount(new LambdaQueryWrapper<>());
        // 濠碘€冲€归悘澶嬫媴濞嗘搩鏉哄鍫嗗倻鑹?濞寸媴缍€閵嗗啯娼诲Ο缁樼畳闁告瑯鍨抽弫銈夊触瀹ュ鏉?
        return tenant.getAccountCount() - userNumber > 0;
    }

    /**
     * 闁哄稄绻濋悰娆撳嫉婢跺娅忛柡?
     */
    @Override
    public boolean checkExpireTime(String tenantId) {
        SysTenantVo tenant = SpringUtils.getAopProxy(this).queryByTenantId(tenantId);
        // 濠碘€冲€归悘澶愬嫉椤忓浂鍟庣紓鍐惧枦缁诲啴寮甸悢鍛婎槯闂傚倻绻濋崬顒傛偘閵娿倗鐟濋梻鍕姇閸?
        if (ObjectUtil.isNull(tenant.getExpireTime())) {
            return true;
        }
        // 濠碘€冲€归悘澶庛亹閹惧啿顤呴柡鍐ㄧ埣濡潡宕烽妸銊х畺闁哄牏鍠愬鍌炴⒒缂堢姷顓洪柛鎾崇Т閸垶鏌呭宕囩畺
        return new Date().before(tenant.getExpireTime());
    }

    /**
     * 闁告艾鏈鐐电矓閻旂鐓曞┑鍌涱殜椤?
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean syncTenantPackage(String tenantId, Long packageId) {
        SysTenantPackage tenantPackage = tenantPackageMapper.selectById(packageId);
        List<SysRole> roles = roleMapper.selectList(
            new LambdaQueryWrapper<SysRole>().eq(SysRole::getTenantId, tenantId));
        List<Long> roleIds = new ArrayList<>(roles.size() - 1);
        List<Long> menuIds = StringUtils.splitTo(tenantPackage.getMenuIds(), Convert::toLong);
        roles.forEach(item -> {
            if (TenantConstants.TENANT_ADMIN_ROLE_KEY.equals(item.getRoleKey())) {
                List<SysRoleMenu> roleMenus = new ArrayList<>(menuIds.size());
                menuIds.forEach(menuId -> {
                    SysRoleMenu roleMenu = new SysRoleMenu();
                    roleMenu.setRoleId(item.getRoleId());
                    roleMenu.setMenuId(menuId);
                    roleMenus.add(roleMenu);
                });
                roleMenuMapper.delete(new LambdaQueryWrapper<SysRoleMenu>().eq(SysRoleMenu::getRoleId, item.getRoleId()));
                roleMenuMapper.insertBatch(roleMenus);
            } else {
                roleIds.add(item.getRoleId());
            }
        });
        if (!roleIds.isEmpty()) {
            roleMenuMapper.delete(
                new LambdaQueryWrapper<SysRoleMenu>().in(SysRoleMenu::getRoleId, roleIds).notIn(!menuIds.isEmpty(), SysRoleMenu::getMenuId, menuIds));
        }
        return true;
    }

    /**
     * 闁告艾鏈鐐电矓閻旂鐓曢悗娑欘殔閸氣偓
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void syncTenantDict() {
        // 闁哄被鍎撮妤冩惥閸涱垼鍚€ 闁圭鍋撻柡鍫濐槸閻⊙囧礂閸涘﹥娈堕柟?
        List<SysDictType> dictTypeList = new ArrayList<>();
        List<SysDictData> dictDataList = new ArrayList<>();
        TenantHelper.ignore(() -> {
            dictTypeList.addAll(dictTypeMapper.selectList());
            dictDataList.addAll(dictDataMapper.selectList());
        });
        // 闁圭鍋撻柡鍫濐槺椤倝骞嬪畡鎵憻闁稿繐鎽滅悮顐﹀垂?
        Map<String, List<SysDictType>> dictTypeMap = StreamUtils.groupByKey(dictTypeList, TenantEntity::getTenantId);
        // 闁圭鍋撻柡鍫濐槺椤倝骞嬪畡鎵憻闁稿繐鎲￠弳鐔煎箲?
        Map<String, Map<String, List<SysDictData>>> dictDataMap = StreamUtils.groupBy2Key(dictDataList, TenantEntity::getTenantId, SysDictData::getDictType);

        // 濮掓稒顭堥鑽ょ矓閻旂鐓曢悗娑欘殔閸氣偓缂侇偉顕ч悗鐑藉礆濡ゅ嫨鈧?
        List<SysDictType> defaultDictTypeList = dictTypeMap.get(TenantConstants.DEFAULT_TENANT_ID);
        // 濮掓稒顭堥鑽ょ矓閻旂鐓曢悗娑欘殔閸氣偓闁轰胶澧楀畵?
        Map<String, List<SysDictData>> defaultDictDataMap = dictDataMap.get(TenantConstants.DEFAULT_TENANT_ID);

        // 闁兼儳鍢茶ぐ鍥箥閳ь剟寮垫径宀婃匠闁规挳顥撶槐顏堝矗?
        List<String> tenantIds = baseMapper.selectObjs(
            new LambdaQueryWrapper<SysTenant>().select(SysTenant::getTenantId)
                .eq(SysTenant::getStatus, SystemConstants.NORMAL), x -> {
                return Convert.toStr(x);
            });
        // 鐎垫澘鎳庨崣鍡樻償閹捐埖鐣遍悗娑欘殔閸氣偓缂侇偉顕ч悗鐑藉椽鐏炵晫鎽熼柛蹇撴啞閺嗙喖骞?
        List<SysDictType> saveTypeList = new ArrayList<>();
        List<SysDictData> saveDataList = new ArrayList<>();
        // 鐎垫澘鎳庨幃鎾愁潰閵壯勭暠缂佸鍠愰崺娑氱磽閺嵮冨▏闁挎稑鐗忛弫銈嗙鎼淬垻顏搁梻鍕╁€曢顔界鎼达綆娼抽柟鎾棑濞堟垹鈧稒顨呴崥鈧紓鍌涙尭閻°劑鏁?
        Set<String> syncTenantIds = new HashSet<>();
        // 鐎甸偊浜為獮鍡涘箥閳ь剟寮垫径宀婃匠闁规潙鍤栫槐婵囧緞閸曨厽鍊為梻鍥ｅ亾閻熸洑绀侀幃鎾愁潰閵壯勭暠闁轰胶澧楀畵?
        for (String tenantId : tenantIds) {
            // 闁圭儤甯″▍搴㈩渶濡鍚囩紒澶屽枑閸?
            if (TenantConstants.DEFAULT_TENANT_ID.equals(tenantId)) {
                continue;
            }
            // 闁哄秷顫夊畵浣诡渶濡鍚囩紒澶屽枑閸╂盯鎯冮崟顐ゆ憻闁稿繐鎽滅悮顐﹀垂鐎ｎ厾绠婚悶娑樻湰閺嗙喖骞戦鍏煎€辨慨?
            for (SysDictType dictType : defaultDictTypeList) {
                // 闁兼儳鍢茶ぐ鍥亹閹惧啿顤呯紒澶屽枑閸╂盯鎯冮崟顐ゆ憻闁稿繐鎽滅悮顐﹀垂鐎ｎ亜鐏欓悶?
                List<String> typeList = StreamUtils.toList(dictTypeMap.get(tenantId), SysDictType::getDictType);
                // 闁哄秷顫夊畵浣衡偓娑欘殔閸氣偓缂侇偉顕ч悗鐑芥嚔瀹勬澘绲垮娑欘焾椤撹崵绮旈悢绋跨厱闁汇劌瀚悺褔宕楅崨濠冩闁?
                List<SysDictData> defaultDictDataList = defaultDictDataMap.get(dictType.getDictType());
                // 闁圭儤甯″▍搴㈢▔瀹ュ浠橀悷鏇氱閹挸顫㈤妷褎鐣遍悗娑欘殔閸氣偓闁轰胶澧楀畵?
                Set<String> excludeDictDataSet = CollUtil.newHashSet();
                // 濠㈣泛瀚幃?閻庢稒锚濠€鐚紋pe濞戞挸绉撮悺銊╁捶閳虹嚰ta 闁汇劌瀚崕蹇涘礃?
                if (typeList.contains(dictType.getDictType())) {
                    // 闁兼儳鍢茶ぐ鍥╃矓閻旂鐓曢悗娑欘殔閸氣偓闁轰胶澧楀畵?
                    Optional.ofNullable(dictDataMap.get(tenantId))
                        // 闁兼儳鍢茶ぐ鍥╃矓閻旂鐓曠憸鐗堟尭婢х姷鈧稒顨呴崥鈧紒顐ヮ嚙閻庣兘鎯冮崟顐ゆ憻闁稿繐鎲￠弳鐔煎箲?
                        .map(tenantDictDataMap -> tenantDictDataMap.get(dictType.getDictType()))
                        // 濞ｅ洦绻傞悺銊р偓娑欘殔閸氣偓闁轰胶澧楀畵浣广亜閸︻厽鐣遍悗娑欘殔閸氣偓闂佹鍠栭埀顒傘€嬬槐婵嬫偨閵娿倗鑹鹃柛鎺嬪€栭弻鍥极閻楀牆绁﹂柡鍕靛灠閹線妫侀埀顒傛啺娴ｅ憡鍊辨慨?
                        .map(data -> StreamUtils.toSet(data, SysDictData::getDictValue))
                        // 婵烇綀顕ф慨鐐哄礆閻楀牆绗撻梻鍕╁€濆▔锕傚触閸粏鍘?
                        .ifPresent(excludeDictDataSet::addAll);
                } else {
                    // 闁告艾鏈鐐碘偓娑欘殔閸氣偓缂侇偉顕ч悗?
                    SysDictType type = BeanUtil.toBean(dictType, SysDictType.class);
                    type.setDictId(null);
                    type.setTenantId(tenantId);
                    type.setCreateTime(null);
                    type.setUpdateTime(null);
                    syncTenantIds.add(tenantId);
                    saveTypeList.add(type);
                }

                // 濮掓稒顭堥鑽ょ矓閻旂鐓曢悗娑欘殔閸氣偓闁轰胶澧楀畵浣圭▔瀹ュ嫯绀嬬紒灞芥惈閸熲偓闁告顕чˇ鈺呮偠?
                if (CollUtil.isNotEmpty(defaultDictDataList)) {
                    // 闁圭粯鍔曟晶鐘冲濡搫顕ч柟鐑樺浮濞呭酣宕氶妶鍡樼劷if闁哄鈧弶顐介悹鍥跺幖瑜扮偤鏁嶇仦绛嬪殸濞?&& 妤犵偞鍎兼禒鍫ュ级閳ュ弶顐介柨娑樼焷椤曟碍瀵煎Ο鍝勵嚙闁告瑯鍨禍鎺楁焼閸喖甯冲☉鎾崇Т缁烩偓閻熸洑鑳跺▓?excludeDictDataSet.contains() 闁告垼濮ら弳鐔烘嫬閸愵亝鏆?
                    boolean isExclude = CollUtil.isNotEmpty(excludeDictDataSet);
                    // 缂佹稒鐩埀顒€顦崵?dictType 閻庣數鎳撶花鏌ユ儍?data
                    for (SysDictData dictData : defaultDictDataList) {
                        // 闁圭儤甯″▍搴㈢▔瀹ュ浠橀悷鏇氱閹挸顫㈤妷褎鐣遍悗娑欘殔閸氣偓闁轰胶澧楀畵?
                        if (isExclude && excludeDictDataSet.contains(dictData.getDictValue())) {
                            continue;
                        }
                        SysDictData data = BeanUtil.toBean(dictData, SysDictData.class);
                        // 閻犱礁澧介悿鍡欌偓娑欘殔閸氣偓缂傚倹鐗滈悥婊勭▔?null
                        data.setDictCode(null);
                        data.setTenantId(tenantId);
                        data.setCreateTime(null);
                        data.setUpdateTime(null);
                        data.setCreateDept(null);
                        data.setCreateBy(null);
                        data.setUpdateBy(null);
                        syncTenantIds.add(tenantId);
                        saveDataList.add(data);
                    }
                }
            }
        }
        TenantHelper.ignore(() -> {
            if (CollUtil.isNotEmpty(saveTypeList)) {
                dictTypeMapper.insertBatch(saveTypeList);
            }
            if (CollUtil.isNotEmpty(saveDataList)) {
                dictDataMapper.insertBatch(saveDataList);
            }
        });
        for (String tenantId : syncTenantIds) {
            TenantHelper.dynamic(tenantId, () -> CacheUtils.clear(CacheNames.SYS_DICT));
        }
    }

    /**
     * 闁告艾鏈鐐电矓閻旂鐓曢柛娆忓€归弳鐔兼煀瀹ュ洨鏋?
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void syncTenantConfig() {
        // 闁哄被鍎撮妤冩惥閸涱垼鍚€ 闁圭鍋撻柡鍫濐槸瀵剟寮导鏉戝赋缂?
        List<SysConfig> configList = TenantHelper.ignore(() -> configMapper.selectList());

        // 闁圭鍋撻柡鍫濐槺椤倝骞嬪畡鏉挎闁轰椒鍗抽崢銈囩磾?
        Map<String, List<SysConfig>> configMap = StreamUtils.groupByKey(configList, TenantEntity::getTenantId);

        // 濮掓稒顭堥鑽ょ矓閻旂鐓曢悗娑欘殔閸氣偓缂侇偉顕ч悗鐑藉礆濡ゅ嫨鈧?
        List<SysConfig> defaultConfigList = configMap.get(TenantConstants.DEFAULT_TENANT_ID);

        // 闁兼儳鍢茶ぐ鍥箥閳ь剟寮垫径宀婃匠闁规挳顥撶槐顏堝矗?
        List<String> tenantIds = baseMapper.selectObjs(
            new LambdaQueryWrapper<SysTenant>().select(SysTenant::getTenantId)
                .eq(SysTenant::getStatus, SystemConstants.NORMAL), x -> {
                return Convert.toStr(x);
            });
        // 鐎垫澘鎳庨崣鍡樻償閹捐埖鐣遍悗娑欘殔閸氣偓缂侇偉顕ч悗鐑藉椽鐏炵晫鎽熼柛蹇撴啞閺嗙喖骞?
        List<SysConfig> saveConfigList = new ArrayList<>();
        // 鐎垫澘鎳庨幃鎾愁潰閵壯勭暠缂佸鍠愰崺娑氱磽閺嵮冨▏闁挎稑鐗忛弫銈嗙鎼淬垻顏搁梻鍕╁€曢顔界鎼达綆娼抽柟鎾棑濞堟垹鈧稒顨呴崥鈧紓鍌涙尭閻°劑鏁?
        Set<String> syncTenantIds = new HashSet<>();
        // 鐎甸偊浜為獮鍡涘箥閳ь剟寮垫径宀婃匠闁规潙鍤栫槐婵囧緞閸曨厽鍊為梻鍥ｅ亾閻熸洑绀侀幃鎾愁潰閵壯勭暠闁轰胶澧楀畵?
        for (String tenantId : tenantIds) {
            // 闁圭儤甯″▍搴㈩渶濡鍚囩紒澶屽枑閸?
            if (TenantConstants.DEFAULT_TENANT_ID.equals(tenantId)) {
                continue;
            }
            // 闁哄秷顫夊畵浣诡渶濡鍚囩紒澶屽枑閸╂盯鎯冮崟顐ゆ憻闁稿繐鎽滅悮顐﹀垂鐎ｎ厾绠婚悶娑樻湰閺嗙喖骞戦鍏煎€辨慨?
            for (SysConfig config : defaultConfigList) {
                // 闁兼儳鍢茶ぐ鍥亹閹惧啿顤呯紒澶屽枑閸╂盯鎯冮崟顐ゆ憻闁稿繐鎽滅悮顐﹀垂鐎ｎ亜鐏欓悶?
                List<String> typeList = StreamUtils.toList(configMap.get(tenantId), SysConfig::getConfigKey);
                if (!typeList.contains(config.getConfigKey())) {
                    SysConfig type = BeanUtil.toBean(config, SysConfig.class);
                    type.setConfigId(null);
                    type.setTenantId(tenantId);
                    type.setCreateTime(null);
                    type.setUpdateTime(null);
                    syncTenantIds.add(tenantId);
                    saveConfigList.add(type);
                }
            }
        }
        TenantHelper.ignore(() -> {
            if (CollUtil.isNotEmpty(saveConfigList)) {
                configMapper.insertBatch(saveConfigList);
            }
        });
        for (String tenantId : syncTenantIds) {
            TenantHelper.dynamic(tenantId, () -> CacheUtils.clear(CacheNames.SYS_CONFIG));
        }
    }

}
