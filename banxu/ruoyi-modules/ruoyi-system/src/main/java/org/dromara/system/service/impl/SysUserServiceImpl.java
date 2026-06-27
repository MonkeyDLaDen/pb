package org.dromara.system.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.constant.CacheNames;
import org.dromara.common.core.constant.SystemConstants;
import org.dromara.common.core.domain.dto.UserDTO;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.service.UserService;
import org.dromara.common.core.utils.*;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.domain.SysUser;
import org.dromara.system.domain.SysUserPost;
import org.dromara.system.domain.SysUserRole;
import org.dromara.system.domain.bo.SysUserBo;
import org.dromara.system.domain.vo.SysPostVo;
import org.dromara.system.domain.vo.SysRoleVo;
import org.dromara.system.domain.vo.SysUserExportVo;
import org.dromara.system.domain.vo.SysUserVo;
import org.dromara.system.mapper.*;
import org.dromara.system.service.ISysUserService;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

/**
 * 閻劍鍩?娑撴艾濮熺仦鍌氼槱閻?
 *
 * @author Lion Li
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class SysUserServiceImpl implements ISysUserService, UserService {

    private final SysUserMapper baseMapper;
    private final SysDeptMapper deptMapper;
    private final SysRoleMapper roleMapper;
    private final SysPostMapper postMapper;
    private final SysUserRoleMapper userRoleMapper;
    private final SysUserPostMapper userPostMapper;

    @Override
    public TableDataInfo<SysUserVo> selectPageUserList(SysUserBo user, PageQuery pageQuery) {
        Page<SysUserVo> page = baseMapper.selectPageUserList(pageQuery.build(), this.buildQueryWrapper(user));
        return TableDataInfo.build(page);
    }

    /**
     * 閺嶈宓侀弶鈥叉閸掑棝銆夐弻銉嚄閻劍鍩涢崚妤勩€?
     *
     * @param user 閻劍鍩涙穱鈩冧紖
     * @return 閻劍鍩涙穱鈩冧紖闂嗗棗鎮庢穱鈩冧紖
     */
    @Override
    public List<SysUserExportVo> selectUserExportList(SysUserBo user) {
        Map<String, Object> params = user.getParams();
        QueryWrapper<SysUser> wrapper = Wrappers.query();
        wrapper.eq("u.del_flag", SystemConstants.NORMAL)
            .like(StringUtils.isNotBlank(user.getUserName()), "u.user_name", user.getUserName())
            .like(StringUtils.isNotBlank(user.getNickName()), "u.nick_name", user.getNickName())
            .eq(StringUtils.isNotBlank(user.getStatus()), "u.status", user.getStatus())
            .like(StringUtils.isNotBlank(user.getPhonenumber()), "u.phonenumber", user.getPhonenumber())
            .between(params.get("beginTime") != null && params.get("endTime") != null,
                "u.create_time", params.get("beginTime"), params.get("endTime"))
            .and(ObjectUtil.isNotNull(user.getDeptId()), w -> {
                List<Long> deptIds = deptMapper.selectDeptAndChildById(user.getDeptId());
                w.in("u.dept_id", deptIds);
            }).orderByAsc("u.user_id");
        return baseMapper.selectUserExportList(wrapper);
    }

    private Wrapper<SysUser> buildQueryWrapper(SysUserBo user) {
        Map<String, Object> params = user.getParams();
        LambdaQueryWrapper<SysUser> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(SysUser::getDelFlag, SystemConstants.NORMAL)
            .eq(ObjectUtil.isNotNull(user.getUserId()), SysUser::getUserId, user.getUserId())
            .in(StringUtils.isNotBlank(user.getUserIds()), SysUser::getUserId, StringUtils.splitTo(user.getUserIds(), Convert::toLong))
            .like(StringUtils.isNotBlank(user.getUserName()), SysUser::getUserName, user.getUserName())
            .like(StringUtils.isNotBlank(user.getNickName()), SysUser::getNickName, user.getNickName())
            .eq(StringUtils.isNotBlank(user.getStatus()), SysUser::getStatus, user.getStatus())
            .like(StringUtils.isNotBlank(user.getPhonenumber()), SysUser::getPhonenumber, user.getPhonenumber())
            .between(params.get("beginTime") != null && params.get("endTime") != null,
                SysUser::getCreateTime, params.get("beginTime"), params.get("endTime"))
            .and(ObjectUtil.isNotNull(user.getDeptId()), w -> {
                List<Long> ids = deptMapper.selectDeptAndChildById(user.getDeptId());
                w.in(SysUser::getDeptId, ids);
            }).orderByAsc(SysUser::getUserId);
        if (StringUtils.isNotBlank(user.getExcludeUserIds())) {
            wrapper.notIn(SysUser::getUserId, StringUtils.splitTo(user.getExcludeUserIds(), Convert::toLong));
        }
        return wrapper;
    }

    /**
     * 閺嶈宓侀弶鈥叉閸掑棝銆夐弻銉嚄瀹告彃鍨庨柊宥囨暏閹寸柉顫楅懝鎻掑灙鐞?
     *
     * @param user 閻劍鍩涙穱鈩冧紖
     * @return 閻劍鍩涙穱鈩冧紖闂嗗棗鎮庢穱鈩冧紖
     */
    @Override
    public TableDataInfo<SysUserVo> selectAllocatedList(SysUserBo user, PageQuery pageQuery) {
        QueryWrapper<SysUser> wrapper = Wrappers.query();
        wrapper.eq("u.del_flag", SystemConstants.NORMAL)
            .eq(ObjectUtil.isNotNull(user.getRoleId()), "r.role_id", user.getRoleId())
            .like(StringUtils.isNotBlank(user.getUserName()), "u.user_name", user.getUserName())
            .eq(StringUtils.isNotBlank(user.getStatus()), "u.status", user.getStatus())
            .like(StringUtils.isNotBlank(user.getPhonenumber()), "u.phonenumber", user.getPhonenumber())
            .orderByAsc("u.user_id");
        Page<SysUserVo> page = baseMapper.selectAllocatedList(pageQuery.build(), wrapper);
        return TableDataInfo.build(page);
    }

    /**
     * 閺嶈宓侀弶鈥叉閸掑棝銆夐弻銉嚄閺堫亜鍨庨柊宥囨暏閹寸柉顫楅懝鎻掑灙鐞?
     *
     * @param user 閻劍鍩涙穱鈩冧紖
     * @return 閻劍鍩涙穱鈩冧紖闂嗗棗鎮庢穱鈩冧紖
     */
    @Override
    public TableDataInfo<SysUserVo> selectUnallocatedList(SysUserBo user, PageQuery pageQuery) {
        List<Long> userIds = userRoleMapper.selectUserIdsByRoleId(user.getRoleId());
        QueryWrapper<SysUser> wrapper = Wrappers.query();
        wrapper.eq("u.del_flag", SystemConstants.NORMAL)
            .and(w -> w.ne("r.role_id", user.getRoleId()).or().isNull("r.role_id"))
            .notIn(CollUtil.isNotEmpty(userIds), "u.user_id", userIds)
            .like(StringUtils.isNotBlank(user.getUserName()), "u.user_name", user.getUserName())
            .like(StringUtils.isNotBlank(user.getPhonenumber()), "u.phonenumber", user.getPhonenumber())
            .orderByAsc("u.user_id");
        Page<SysUserVo> page = baseMapper.selectUnallocatedList(pageQuery.build(), wrapper);
        return TableDataInfo.build(page);
    }

    /**
     * 闁俺绻冮悽銊﹀煕閸氬秵鐓＄拠銏㈡暏閹?
     *
     * @param userName 閻劍鍩涢崥?
     * @return 閻劍鍩涚€电钖勬穱鈩冧紖
     */
    @Override
    public SysUserVo selectUserByUserName(String userName) {
        return baseMapper.selectVoOne(new LambdaQueryWrapper<SysUser>().eq(SysUser::getUserName, userName));
    }

    /**
     * 闁俺绻冮幍瀣簚閸欓攱鐓＄拠銏㈡暏閹?
     *
     * @param phonenumber 閹靛婧€閸?
     * @return 閻劍鍩涚€电钖勬穱鈩冧紖
     */
    @Override
    public SysUserVo selectUserByPhonenumber(String phonenumber) {
        return baseMapper.selectVoOne(new LambdaQueryWrapper<SysUser>().eq(SysUser::getPhonenumber, phonenumber));
    }

    /**
     * 闁俺绻冮悽銊﹀煕ID閺屻儴顕楅悽銊﹀煕
     *
     * @param userId 閻劍鍩汭D
     * @return 閻劍鍩涚€电钖勬穱鈩冧紖
     */
    @Override
    public SysUserVo selectUserById(Long userId) {
        SysUserVo user = baseMapper.selectVoById(userId);
        if (ObjectUtil.isNull(user)) {
            return user;
        }
        user.setRoles(roleMapper.selectRolesByUserId(user.getUserId()));
        return user;
    }

    /**
     * 闁俺绻冮悽銊﹀煕ID娑撳弶鐓＄拠銏㈡暏閹?
     *
     * @param userIds 閻劍鍩汭D娑?
     * @param deptId  闁劑妫琲d
     * @return 閻劍鍩涢崚妤勩€冩穱鈩冧紖
     */
    @Override
    public List<SysUserVo> selectUserByIds(List<Long> userIds, Long deptId) {
        return baseMapper.selectUserList(new LambdaQueryWrapper<SysUser>()
            .select(SysUser::getUserId, SysUser::getUserName, SysUser::getNickName)
            .eq(SysUser::getStatus, SystemConstants.NORMAL)
            .eq(ObjectUtil.isNotNull(deptId), SysUser::getDeptId, deptId)
            .in(CollUtil.isNotEmpty(userIds), SysUser::getUserId, userIds));
    }

    /**
     * 閺屻儴顕楅悽銊﹀煕閹碘偓鐏炵偠顫楅懝鑼矋
     *
     * @param userId 閻劍鍩汭D
     * @return 缂佹挻鐏?
     */
    @Override
    public String selectUserRoleGroup(Long userId) {
        List<SysRoleVo> list = roleMapper.selectRolesByUserId(userId);
        if (CollUtil.isEmpty(list)) {
            return StringUtils.EMPTY;
        }
        return StreamUtils.join(list, SysRoleVo::getRoleName);
    }

    /**
     * 閺屻儴顕楅悽銊﹀煕閹碘偓鐏炵偛鐭栨担宥囩矋
     *
     * @param userId 閻劍鍩汭D
     * @return 缂佹挻鐏?
     */
    @Override
    public String selectUserPostGroup(Long userId) {
        List<SysPostVo> list = postMapper.selectPostsByUserId(userId);
        if (CollUtil.isEmpty(list)) {
            return StringUtils.EMPTY;
        }
        return StreamUtils.join(list, SysPostVo::getPostName);
    }

    /**
     * 閺嶏繝鐛欓悽銊﹀煕鐠愶箑褰块弰顖氭儊閸烆垯绔?
     *
     * @param user 閻劍鍩涙穱鈩冧紖
     * @return 缂佹挻鐏?
     */
    @Override
    public boolean checkUserNameUnique(SysUserBo user) {
        boolean exist = baseMapper.exists(new LambdaQueryWrapper<SysUser>()
            .eq(SysUser::getUserName, user.getUserName())
            .ne(ObjectUtil.isNotNull(user.getUserId()), SysUser::getUserId, user.getUserId()));
        return !exist;
    }

    /**
     * 閺嶏繝鐛欓幍瀣簚閸欓鐖滈弰顖氭儊閸烆垯绔?
     *
     * @param user 閻劍鍩涙穱鈩冧紖
     */
    @Override
    public boolean checkPhoneUnique(SysUserBo user) {
        boolean exist = baseMapper.exists(new LambdaQueryWrapper<SysUser>()
            .eq(SysUser::getPhonenumber, user.getPhonenumber())
            .ne(ObjectUtil.isNotNull(user.getUserId()), SysUser::getUserId, user.getUserId()));
        return !exist;
    }

    /**
     * 閺嶏繝鐛檈mail閺勵垰鎯侀崬顖欑
     *
     * @param user 閻劍鍩涙穱鈩冧紖
     */
    @Override
    public boolean checkEmailUnique(SysUserBo user) {
        boolean exist = baseMapper.exists(new LambdaQueryWrapper<SysUser>()
            .eq(SysUser::getEmail, user.getEmail())
            .ne(ObjectUtil.isNotNull(user.getUserId()), SysUser::getUserId, user.getUserId()));
        return !exist;
    }

    /**
     * 閺嶏繝鐛欓悽銊﹀煕閺勵垰鎯侀崗浣筋啅閹垮秳缍?
     *
     * @param userId 閻劍鍩汭D
     */
    @Override
    public void checkUserAllowed(Long userId) {
        if (ObjectUtil.isNotNull(userId) && LoginHelper.isSuperAdmin(userId)) {
            throw new ServiceException("操作失败");
        }
    }

    /**
     * 閺嶏繝鐛欓悽銊﹀煕閺勵垰鎯侀張澶嬫殶閹诡喗娼堥梽?
     *
     * @param userId 閻劍鍩沬d
     */
    @Override
    public void checkUserDataScope(Long userId) {
        if (ObjectUtil.isNull(userId)) {
            return;
        }
        if (LoginHelper.isSuperAdmin()) {
            return;
        }
        if (baseMapper.countUserById(userId) == 0) {
            throw new ServiceException("操作失败");
        }
    }

    /**
     * 閺傛澘顤冩穱婵嗙摠閻劍鍩涙穱鈩冧紖
     *
     * @param user 閻劍鍩涙穱鈩冧紖
     * @return 缂佹挻鐏?
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertUser(SysUserBo user) {
        SysUser sysUser = MapstructUtils.convert(user, SysUser.class);
        // 閺傛澘顤冮悽銊﹀煕娣団剝浼?
        int rows = baseMapper.insert(sysUser);
        user.setUserId(sysUser.getUserId());
        // 閺傛澘顤冮悽銊﹀煕瀹€妞剧秴閸忓疇浠?
        insertUserPost(user, false);
        // 閺傛澘顤冮悽銊﹀煕娑撳氦顫楅懝鑼吀閻?
        insertUserRole(user, false);
        return rows;
    }

    /**
     * 濞夈劌鍞介悽銊﹀煕娣団剝浼?
     *
     * @param user 閻劍鍩涙穱鈩冧紖
     * @return 缂佹挻鐏?
     */
    @Override
    public boolean registerUser(SysUserBo user, String tenantId) {
        user.setCreateBy(0L);
        user.setUpdateBy(0L);
        SysUser sysUser = MapstructUtils.convert(user, SysUser.class);
        sysUser.setTenantId(tenantId);
        return baseMapper.insert(sysUser) > 0;
    }

    /**
     * 娣囶喗鏁兼穱婵嗙摠閻劍鍩涙穱鈩冧紖
     *
     * @param user 閻劍鍩涙穱鈩冧紖
     * @return 缂佹挻鐏?
     */
    @Override
    @CacheEvict(cacheNames = CacheNames.SYS_NICKNAME, key = "#user.userId")
    @Transactional(rollbackFor = Exception.class)
    public int updateUser(SysUserBo user) {
        // 閺傛澘顤冮悽銊﹀煕娑撳氦顫楅懝鑼吀閻?
        insertUserRole(user, true);
        // 閺傛澘顤冮悽銊﹀煕娑撳骸鐭栨担宥囶吀閻?
        insertUserPost(user, true);
        SysUser sysUser = MapstructUtils.convert(user, SysUser.class);
        // 闂冨弶顒涢柨娆掝嚖閺囧瓨鏌婇崥搴☆嚤閼峰娈戦弫鐗堝祦鐠囶垰鍨归梽?
        int flag = baseMapper.updateById(sysUser);
        if (flag < 1) {
            throw new ServiceException("娣囶喗鏁奸悽銊﹀煕{}娣団剝浼呮径杈Е", user.getUserName());
        }
        return flag;
    }

    /**
     * 閻劍鍩涢幒鍫熸綀鐟欐帟澹?
     *
     * @param userId  閻劍鍩汭D
     * @param roleIds 鐟欐帟澹婄紒?
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void insertUserAuth(Long userId, Long[] roleIds) {
        insertUserRole(userId, roleIds, true);
    }

    /**
     * 娣囶喗鏁奸悽銊﹀煕閻樿埖鈧?
     *
     * @param userId 閻劍鍩汭D
     * @param status 鐠愶箑褰块悩鑸碘偓?
     * @return 缂佹挻鐏?
     */
    @Override
    public int updateUserStatus(Long userId, String status) {
        return baseMapper.update(null,
            new LambdaUpdateWrapper<SysUser>()
                .set(SysUser::getStatus, status)
                .eq(SysUser::getUserId, userId));
    }

    /**
     * 娣囶喗鏁奸悽銊﹀煕閸╃儤婀版穱鈩冧紖
     *
     * @param user 閻劍鍩涙穱鈩冧紖
     * @return 缂佹挻鐏?
     */
    @CacheEvict(cacheNames = CacheNames.SYS_NICKNAME, key = "#user.userId")
    @Override
    public int updateUserProfile(SysUserBo user) {
        return baseMapper.update(null,
            new LambdaUpdateWrapper<SysUser>()
                .set(ObjectUtil.isNotNull(user.getNickName()), SysUser::getNickName, user.getNickName())
                .set(SysUser::getPhonenumber, user.getPhonenumber())
                .set(SysUser::getEmail, user.getEmail())
                .set(SysUser::getSex, user.getSex())
                .eq(SysUser::getUserId, user.getUserId()));
    }

    /**
     * 娣囶喗鏁奸悽銊﹀煕婢舵潙鍎?
     *
     * @param userId 閻劍鍩汭D
     * @param avatar 婢舵潙鍎氶崷鏉挎絻
     * @return 缂佹挻鐏?
     */
    @Override
    public boolean updateUserAvatar(Long userId, Long avatar) {
        return baseMapper.update(null,
            new LambdaUpdateWrapper<SysUser>()
                .set(SysUser::getAvatar, avatar)
                .eq(SysUser::getUserId, userId)) > 0;
    }

    /**
     * 闁插秶鐤嗛悽銊﹀煕鐎靛棛鐖?
     *
     * @param userId   閻劍鍩汭D
     * @param password 鐎靛棛鐖?
     * @return 缂佹挻鐏?
     */
    @Override
    public int resetUserPwd(Long userId, String password) {
        return baseMapper.update(null,
            new LambdaUpdateWrapper<SysUser>()
                .set(SysUser::getPassword, password)
                .eq(SysUser::getUserId, userId));
    }

    /**
     * 閺傛澘顤冮悽銊﹀煕鐟欐帟澹婃穱鈩冧紖
     *
     * @param user  閻劍鍩涚€电钖?
     * @param clear 濞撳懘娅庡鎻掔摠閸︺劎娈戦崗瀹犱粓閺佺増宓?
     */
    private void insertUserRole(SysUserBo user, boolean clear) {
        this.insertUserRole(user.getUserId(), user.getRoleIds(), clear);
    }

    /**
     * 閺傛澘顤冮悽銊﹀煕瀹€妞剧秴娣団剝浼?
     *
     * @param user  閻劍鍩涚€电钖?
     * @param clear 濞撳懘娅庡鎻掔摠閸︺劎娈戦崗瀹犱粓閺佺増宓?
     */
    private void insertUserPost(SysUserBo user, boolean clear) {
        Long[] postIdArr = user.getPostIds();
        if (ArrayUtil.isEmpty(postIdArr)) {
            return;
        }
        List<Long> postIds = Arrays.asList(postIdArr);

        // 閺嶏繝鐛欓弰顖氭儊閺堝娼堥梽鎰惙娴ｆ粏绻栨禍娑樼煐娴ｅ稄绱欓崥顐ｆ殶閹诡喗娼堥梽鎰付閸掕绱?
        if (postMapper.selectPostCount(postIds) != postIds.size()) {
            throw new ServiceException("操作失败");
        }

        // 閺勵垰鎯佸〒鍛存珟閺冄呮畱閻劍鍩涘畝妞剧秴缂佹垵鐣?
        if (clear) {
            userPostMapper.delete(new LambdaQueryWrapper<SysUserPost>().eq(SysUserPost::getUserId, user.getUserId()));
        }

        // 閺嬪嫬缂撻悽銊﹀煕瀹€妞剧秴閸忓疇浠堥崚妤勩€冮獮鑸靛闁插繑褰冮崗?
        List<SysUserPost> list = StreamUtils.toList(postIds,
            postId -> {
                SysUserPost up = new SysUserPost();
                up.setUserId(user.getUserId());
                up.setPostId(postId);
                return up;
            });
        userPostMapper.insertBatch(list);
    }

    /**
     * 閺傛澘顤冮悽銊﹀煕鐟欐帟澹婃穱鈩冧紖
     *
     * @param userId  閻劍鍩汭D
     * @param roleIds 鐟欐帟澹婄紒?
     * @param clear   濞撳懘娅庡鎻掔摠閸︺劎娈戦崗瀹犱粓閺佺増宓?
     */
    private void insertUserRole(Long userId, Long[] roleIds, boolean clear) {
        if (ArrayUtil.isEmpty(roleIds)) {
            return;
        }

        List<Long> roleList = new ArrayList<>(Arrays.asList(roleIds));

        // 闂堢偠绉寸痪褏顓搁悶鍡楁喅閿涘瞼顩﹀銏犲瘶閸氼偉绉寸痪褏顓搁悶鍡楁喅鐟欐帟澹?
        if (!LoginHelper.isSuperAdmin(userId)) {
            roleList.remove(SystemConstants.SUPER_ADMIN_ID);
        }

        // 缁夊娅庣搾鍛吀鐟欐帟澹婇崥搴ゅ閺冪姴澧挎担娆掝潡閼硅绱濈拠瀛樻娴犲懘鈧绨＄搾鍛吀鐟欐帟澹婃稉鏂剧瑝閸忎浇顔忛崚鍡涘帳閿涘本妯夊蹇斿Г闁?
        if (roleList.isEmpty()) {
            throw new ServiceException("操作失败");
        }

        // 閺嶏繝鐛欓弰顖氭儊閺堝娼堥梽鎰問闂傤喛绻栨禍娑滎潡閼硅绱欓崥顐ｆ殶閹诡喗娼堥梽鎰付閸掕绱?
        if (roleMapper.selectRoleCount(roleList) != roleList.size()) {
            throw new ServiceException("操作失败");
        }

        // 閺勵垰鎯佸〒鍛存珟閸樼喐婀佺紒鎴濈暰
        if (clear) {
            userRoleMapper.delete(new LambdaQueryWrapper<SysUserRole>().eq(SysUserRole::getUserId, userId));
        }

        // 閹靛綊鍣洪幓鎺戝弳閻劍鍩?鐟欐帟澹婇崗瀹犱粓
        List<SysUserRole> list = StreamUtils.toList(roleList,
            roleId -> {
                SysUserRole ur = new SysUserRole();
                ur.setUserId(userId);
                ur.setRoleId(roleId);
                return ur;
            });
        userRoleMapper.insertBatch(list);
    }

    /**
     * 闁俺绻冮悽銊﹀煕ID閸掔娀娅庨悽銊﹀煕
     *
     * @param userId 閻劍鍩汭D
     * @return 缂佹挻鐏?
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteUserById(Long userId) {
        // 閸掔娀娅庨悽銊﹀煕娑撳氦顫楅懝鎻掑彠閼?
        userRoleMapper.delete(new LambdaQueryWrapper<SysUserRole>().eq(SysUserRole::getUserId, userId));
        // 閸掔娀娅庨悽銊﹀煕娑撳骸鐭栨担宥堛€?
        userPostMapper.delete(new LambdaQueryWrapper<SysUserPost>().eq(SysUserPost::getUserId, userId));
        // 闂冨弶顒涢弴瀛樻煀婢惰精瑙︾€佃壈鍤ч惃鍕殶閹诡喖鍨归梽?
        int flag = baseMapper.deleteById(userId);
        if (flag < 1) {
            throw new ServiceException("閸掔娀娅庨悽銊﹀煕婢惰精瑙?");
        }
        return flag;
    }

    /**
     * 閹靛綊鍣洪崚鐘绘珟閻劍鍩涙穱鈩冧紖
     *
     * @param userIds 闂団偓鐟曚礁鍨归梽銈囨畱閻劍鍩汭D
     * @return 缂佹挻鐏?
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteUserByIds(Long[] userIds) {
        for (Long userId : userIds) {
            checkUserAllowed(userId);
            checkUserDataScope(userId);
        }
        List<Long> ids = List.of(userIds);
        // 閸掔娀娅庨悽銊﹀煕娑撳氦顫楅懝鎻掑彠閼?
        userRoleMapper.delete(new LambdaQueryWrapper<SysUserRole>().in(SysUserRole::getUserId, ids));
        // 閸掔娀娅庨悽銊﹀煕娑撳骸鐭栨担宥堛€?
        userPostMapper.delete(new LambdaQueryWrapper<SysUserPost>().in(SysUserPost::getUserId, ids));
        // 闂冨弶顒涢弴瀛樻煀婢惰精瑙︾€佃壈鍤ч惃鍕殶閹诡喖鍨归梽?
        int flag = baseMapper.deleteByIds(ids);
        if (flag < 1) {
            throw new ServiceException("閸掔娀娅庨悽銊﹀煕婢惰精瑙?");
        }
        return flag;
    }

    /**
     * 闁俺绻冮柈銊╂，id閺屻儴顕楄ぐ鎾冲闁劑妫幍鈧張澶屾暏閹?
     *
     * @param deptId 闁劑妫琁D
     * @return 閻劍鍩涙穱鈩冧紖闂嗗棗鎮庢穱鈩冧紖
     */
    @Override
    public List<SysUserVo> selectUserListByDept(Long deptId) {
        LambdaQueryWrapper<SysUser> lqw = Wrappers.lambdaQuery();
        lqw.eq(SysUser::getDeptId, deptId);
        lqw.orderByAsc(SysUser::getUserId);
        return baseMapper.selectVoList(lqw);
    }

    /**
     * 闁俺绻冮悽銊﹀煕ID閺屻儴顕楅悽銊﹀煕鐠愶附鍩?
     *
     * @param userId 閻劍鍩汭D
     * @return 閻劍鍩涚拹锔藉煕
     */
    @Cacheable(cacheNames = CacheNames.SYS_USER_NAME, key = "#userId")
    @Override
    public String selectUserNameById(Long userId) {
        SysUser sysUser = baseMapper.selectOne(new LambdaQueryWrapper<SysUser>()
            .select(SysUser::getUserName).eq(SysUser::getUserId, userId));
        return ObjectUtils.notNullGetter(sysUser, SysUser::getUserName);
    }

    /**
     * 闁俺绻冮悽銊﹀煕ID閺屻儴顕楅悽銊﹀煕閺勭數袨
     *
     * @param userId 閻劍鍩汭D
     * @return 閻劍鍩涢弰鐢敌?
     */
    @Override
    @Cacheable(cacheNames = CacheNames.SYS_NICKNAME, key = "#userId")
    public String selectNicknameById(Long userId) {
        SysUser sysUser = baseMapper.selectOne(new LambdaQueryWrapper<SysUser>()
            .select(SysUser::getNickName).eq(SysUser::getUserId, userId));
        return ObjectUtils.notNullGetter(sysUser, SysUser::getNickName);
    }

    /**
     * 闁俺绻冮悽銊﹀煕ID閺屻儴顕楅悽銊﹀煕閺勭數袨
     *
     * @param userIds 閻劍鍩汭D 婢舵矮閲滈悽銊┾偓妤€褰块梾鏂跨磻
     * @return 閻劍鍩涢弰鐢敌?
     */
    @Override
    public String selectNicknameByIds(String userIds) {
        List<String> list = new ArrayList<>();
        for (Long id : StringUtils.splitTo(userIds, Convert::toLong)) {
            String nickname = SpringUtils.getAopProxy(this).selectNicknameById(id);
            if (StringUtils.isNotBlank(nickname)) {
                list.add(nickname);
            }
        }
        return StringUtils.joinComma(list);
    }

    /**
     * 闁俺绻冮悽銊﹀煕ID閺屻儴顕楅悽銊﹀煕閹靛婧€閸?
     *
     * @param userId 閻劍鍩沬d
     * @return 閻劍鍩涢幍瀣簚閸?
     */
    @Override
    public String selectPhonenumberById(Long userId) {
        SysUser sysUser = baseMapper.selectOne(new LambdaQueryWrapper<SysUser>()
            .select(SysUser::getPhonenumber).eq(SysUser::getUserId, userId));
        return ObjectUtils.notNullGetter(sysUser, SysUser::getPhonenumber);
    }

    /**
     * 闁俺绻冮悽銊﹀煕ID閺屻儴顕楅悽銊﹀煕闁喚顔?
     *
     * @param userId 閻劍鍩沬d
     * @return 閻劍鍩涢柇顔绢唸
     */
    @Override
    public String selectEmailById(Long userId) {
        SysUser sysUser = baseMapper.selectOne(new LambdaQueryWrapper<SysUser>()
            .select(SysUser::getEmail).eq(SysUser::getUserId, userId));
        return ObjectUtils.notNullGetter(sysUser, SysUser::getEmail);
    }

    /**
     * 闁俺绻冮悽銊﹀煕ID閺屻儴顕楅悽銊﹀煕閸掓銆?
     *
     * @param userIds 閻劍鍩沬ds
     * @return 閻劍鍩涢崚妤勩€?
     */
    @Override
    public List<UserDTO> selectListByIds(List<Long> userIds) {
        if (CollUtil.isEmpty(userIds)) {
            return List.of();
        }
        List<SysUserVo> list = baseMapper.selectVoList(new LambdaQueryWrapper<SysUser>()
            .select(SysUser::getUserId, SysUser::getDeptId, SysUser::getUserName,
                SysUser::getNickName, SysUser::getUserType, SysUser::getEmail,
                SysUser::getPhonenumber, SysUser::getSex, SysUser::getStatus,
                SysUser::getCreateTime)
            .eq(SysUser::getStatus, SystemConstants.NORMAL)
            .in(SysUser::getUserId, userIds));
        return BeanUtil.copyToList(list, UserDTO.class);
    }

    /**
     * 闁俺绻冪憴鎺曞ID閺屻儴顕楅悽銊﹀煕ID
     *
     * @param roleIds 鐟欐帟澹奿ds
     * @return 閻劍鍩沬ds
     */
    @Override
    public List<Long> selectUserIdsByRoleIds(List<Long> roleIds) {
        if (CollUtil.isEmpty(roleIds)) {
            return List.of();
        }
        List<SysUserRole> userRoles = userRoleMapper.selectList(
            new LambdaQueryWrapper<SysUserRole>().in(SysUserRole::getRoleId, roleIds));
        return StreamUtils.toList(userRoles, SysUserRole::getUserId);
    }

    /**
     * 闁俺绻冪憴鎺曞ID閺屻儴顕楅悽銊﹀煕
     *
     * @param roleIds 鐟欐帟澹奿ds
     * @return 閻劍鍩?
     */
    @Override
    public List<UserDTO> selectUsersByRoleIds(List<Long> roleIds) {
        if (CollUtil.isEmpty(roleIds)) {
            return List.of();
        }

        // 闁俺绻冪憴鎺曞ID閼惧嘲褰囬悽銊﹀煕鐟欐帟澹婃穱鈩冧紖
        List<SysUserRole> userRoles = userRoleMapper.selectList(
            new LambdaQueryWrapper<SysUserRole>().in(SysUserRole::getRoleId, roleIds));

        // 閼惧嘲褰囬悽銊﹀煕ID閸掓銆?
        Set<Long> userIds = StreamUtils.toSet(userRoles, SysUserRole::getUserId);

        return this.selectListByIds(new ArrayList<>(userIds));
    }

    /**
     * 闁俺绻冮柈銊╂，ID閺屻儴顕楅悽銊﹀煕
     *
     * @param deptIds 闁劑妫琲ds
     * @return 閻劍鍩?
     */
    @Override
    public List<UserDTO> selectUsersByDeptIds(List<Long> deptIds) {
        if (CollUtil.isEmpty(deptIds)) {
            return List.of();
        }
        List<SysUserVo> list = baseMapper.selectVoList(new LambdaQueryWrapper<SysUser>()
            .select(SysUser::getUserId, SysUser::getUserName, SysUser::getNickName, SysUser::getEmail, SysUser::getPhonenumber)
            .eq(SysUser::getStatus, SystemConstants.NORMAL)
            .in(SysUser::getDeptId, deptIds));
        return BeanUtil.copyToList(list, UserDTO.class);
    }

    /**
     * 闁俺绻冨畝妞剧秴ID閺屻儴顕楅悽銊﹀煕
     *
     * @param postIds 瀹€妞剧秴ids
     * @return 閻劍鍩?
     */
    @Override
    public List<UserDTO> selectUsersByPostIds(List<Long> postIds) {
        if (CollUtil.isEmpty(postIds)) {
            return List.of();
        }

        // 闁俺绻冨畝妞剧秴ID閼惧嘲褰囬悽銊﹀煕瀹€妞剧秴娣団剝浼?
        List<SysUserPost> userPosts = userPostMapper.selectList(
            new LambdaQueryWrapper<SysUserPost>().in(SysUserPost::getPostId, postIds));

        // 閼惧嘲褰囬悽銊﹀煕ID閸掓銆?
        Set<Long> userIds = StreamUtils.toSet(userPosts, SysUserPost::getUserId);

        return this.selectListByIds(new ArrayList<>(userIds));
    }

    /**
     * 閺嶈宓侀悽銊﹀煕 ID 閸掓銆冮弻銉嚄閻劍鍩涢弰鐢敌為弰鐘茬殸閸忓磭閮?
     *
     * @param userIds 閻劍鍩?ID 閸掓銆?
     * @return Map閿涘苯鍙炬稉?key 娑撹櫣鏁ら幋?ID閿涘瘉alue 娑撳搫顕惔鏃傛畱閻劍鍩涢弰鐢敌?
     */
    @Override
    public Map<Long, String> selectUserNicksByIds(List<Long> userIds) {
        if (CollUtil.isEmpty(userIds)) {
            return Collections.emptyMap();
        }
        List<SysUser> list = baseMapper.selectList(
            new LambdaQueryWrapper<SysUser>()
                .select(SysUser::getUserId, SysUser::getNickName)
                .in(SysUser::getUserId, userIds)
        );
        return StreamUtils.toMap(list, SysUser::getUserId, SysUser::getNickName);
    }

}
