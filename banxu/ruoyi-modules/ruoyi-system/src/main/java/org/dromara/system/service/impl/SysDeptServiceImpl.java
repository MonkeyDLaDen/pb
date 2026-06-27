package org.dromara.system.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.lang.tree.Tree;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.constant.CacheNames;
import org.dromara.common.core.constant.SystemConstants;
import org.dromara.common.core.domain.dto.DeptDTO;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.service.DeptService;
import org.dromara.common.core.utils.*;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.helper.DataBaseHelper;
import org.dromara.common.cache.utils.CacheUtils;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.domain.SysDept;
import org.dromara.system.domain.SysRole;
import org.dromara.system.domain.SysUser;
import org.dromara.system.domain.bo.SysDeptBo;
import org.dromara.system.domain.vo.SysDeptVo;
import org.dromara.system.mapper.SysDeptMapper;
import org.dromara.system.mapper.SysRoleMapper;
import org.dromara.system.mapper.SysUserMapper;
import org.dromara.system.service.ISysDeptService;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

/**
 * 闂侇喓鍔戝Λ顒傜不閿涘嫭鍊?闁哄牆绉存慨鐔衡偓鍦仧楠?
 *
 * @author Lion Li
 */
@RequiredArgsConstructor
@Service
public class SysDeptServiceImpl implements ISysDeptService, DeptService {

    private final SysDeptMapper baseMapper;
    private final SysRoleMapper roleMapper;
    private final SysUserMapper userMapper;

    /**
     * 闁告帒妫濋妴澶愬蓟閵夘煈鍤勯梺顔哄姂濡剛绮婚敍鍕€為柡浣哄瀹?
     *
     * @param dept      闂侇喓鍔戝Λ顒佺┍閳╁啩绱?
     * @param pageQuery 闁告帒妫濋妴澶屸偓鐢殿攰閽?
     * @return 闂侇喓鍔戝Λ顒佺┍閳╁啩绱栭梻鍡楁閹?
     */
    @Override
    public TableDataInfo<SysDeptVo> selectPageDeptList(SysDeptBo dept, PageQuery pageQuery) {
        Page<SysDeptVo> page = baseMapper.selectPageDeptList(pageQuery.build(), buildQueryWrapper(dept));
        return TableDataInfo.build(page);
    }

    /**
     * 闁哄被鍎撮妤呮焾閵娾晜锛岀紒鐙呯磿閹﹪寮悧鍫濈ウ
     *
     * @param dept 闂侇喓鍔戝Λ顒佺┍閳╁啩绱?
     * @return 闂侇喓鍔戝Λ顒佺┍閳╁啩绱栭梻鍡楁閹?
     */
    @Override
    public List<SysDeptVo> selectDeptList(SysDeptBo dept) {
        LambdaQueryWrapper<SysDept> lqw = buildQueryWrapper(dept);
        return baseMapper.selectDeptList(lqw);
    }

    /**
     * 闁哄被鍎撮妤呮焾閵娾晜锛岄柡宥嗗灩缁劑寮搁崟顏冪箚闁?
     *
     * @param bo 闂侇喓鍔戝Λ顒佺┍閳╁啩绱?
     * @return 闂侇喓鍔戝Λ顒勫冀閹存粈绻嗛柟顓у灦濞夛箓宕?
     */
    @Override
    public List<Tree<Long>> selectDeptTreeList(SysDeptBo bo) {
        LambdaQueryWrapper<SysDept> lqw = buildQueryWrapper(bo);
        List<SysDeptVo> depts = baseMapper.selectDeptList(lqw);
        return buildDeptTreeSelect(depts);
    }

    private LambdaQueryWrapper<SysDept> buildQueryWrapper(SysDeptBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<SysDept> lqw = Wrappers.lambdaQuery();
        lqw.eq(SysDept::getDelFlag, SystemConstants.NORMAL);
        lqw.eq(ObjectUtil.isNotNull(bo.getDeptId()), SysDept::getDeptId, bo.getDeptId());
        lqw.eq(ObjectUtil.isNotNull(bo.getParentId()), SysDept::getParentId, bo.getParentId());
        lqw.like(StringUtils.isNotBlank(bo.getDeptName()), SysDept::getDeptName, bo.getDeptName());
        lqw.like(StringUtils.isNotBlank(bo.getDeptCategory()), SysDept::getDeptCategory, bo.getDeptCategory());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), SysDept::getStatus, bo.getStatus());
        lqw.between(params.get("beginTime") != null && params.get("endTime") != null,
            SysDept::getCreateTime, params.get("beginTime"), params.get("endTime"));
        lqw.orderByAsc(SysDept::getAncestors);
        lqw.orderByAsc(SysDept::getParentId);
        lqw.orderByAsc(SysDept::getOrderNum);
        lqw.orderByAsc(SysDept::getDeptId);
        if (ObjectUtil.isNotNull(bo.getBelongDeptId())) {
            //闂侇喓鍔戝Λ顒勫冀閹寸偞鍋濈紒?
            lqw.and(x -> {
                List<Long> deptIds = baseMapper.selectDeptAndChildById(bo.getBelongDeptId());
                x.in(SysDept::getDeptId, deptIds);
            });
        }
        return lqw;
    }

    /**
     * 闁哄瀚紓鎾诲礈瀹ュ浂浼傞柟纰樺亾闂傚洠鍋撻悷鏇氭缁楀懘骞忔径瀣煇缂備焦鎸婚悗?
     *
     * @param depts 闂侇喓鍔戝Λ顒勫礆濡ゅ嫨鈧?
     * @return 濞戞挸顑嗘刊娲冀閹寸姷娉㈤柡瀣閸亞鎮?
     */
    @Override
    public List<Tree<Long>> buildDeptTreeSelect(List<SysDeptVo> depts) {
        if (CollUtil.isEmpty(depts)) {
            return CollUtil.newArrayList();
        }
        return TreeBuildUtils.buildMultiRoot(
            depts,
            SysDeptVo::getDeptId,
            SysDeptVo::getParentId,
            (node, treeNode) -> treeNode
                .setId(node.getDeptId())
                .setParentId(node.getParentId())
                .setName(node.getDeptName())
                .setWeight(node.getOrderNum())
                .putExtra("disabled", SystemConstants.DISABLE.equals(node.getStatus()))
        );
    }

    /**
     * 闁哄秷顫夊畵浣烘喆閹烘洖顥廔D闁哄被鍎撮妤呮焾閵娾晜锛岄柡宥嗗灣娣囧﹪骞?
     *
     * @param roleId 閻熸瑦甯熸竟濂岲
     * @return 闂侇偄顦懙鎴︽焾閵娾晜锛岄柛鎺擃殙閵?
     */
    @Override
    public List<Long> selectDeptListByRoleId(Long roleId) {
        SysRole role = roleMapper.selectById(roleId);
        return baseMapper.selectDeptListByRoleId(roleId, role.getDeptCheckStrictly());
    }

    /**
     * 闁哄秷顫夊畵渚€鏌堥妸鈺傦紝ID闁哄被鍎撮妤佺┍閳╁啩绱?
     *
     * @param deptId 闂侇喓鍔戝Λ鐞丏
     * @return 闂侇喓鍔戝Λ顒佺┍閳╁啩绱?
     */
    @Cacheable(cacheNames = CacheNames.SYS_DEPT, key = "#deptId")
    @Override
    public SysDeptVo selectDeptById(Long deptId) {
        SysDeptVo dept = baseMapper.selectVoById(deptId);
        if (ObjectUtil.isNull(dept)) {
            return null;
        }
        SysDeptVo parentDept = baseMapper.selectVoOne(new LambdaQueryWrapper<SysDept>()
            .select(SysDept::getDeptName).eq(SysDept::getDeptId, dept.getParentId()));
        dept.setParentName(ObjectUtils.notNullGetter(parentDept, SysDeptVo::getDeptName));
        return dept;
    }

    @Override
    public List<SysDeptVo> selectDeptByIds(List<Long> deptIds) {
        return baseMapper.selectDeptList(new LambdaQueryWrapper<SysDept>()
            .select(SysDept::getDeptId, SysDept::getDeptName, SysDept::getLeader)
            .eq(SysDept::getStatus, SystemConstants.NORMAL)
            .in(CollUtil.isNotEmpty(deptIds), SysDept::getDeptId, deptIds));
    }

    /**
     * 闂侇偅淇虹换鍐焾閵娾晜锛孖D闁哄被鍎撮妤呮焾閵娾晜锛岄柛姘Ф琚?
     *
     * @param deptIds 闂侇喓鍔戝Λ鐞丏濞戞挻鐓￠埀顒侇殔瑜板潡宕氶崱娑欘吘
     * @return 闂侇喓鍔戝Λ顒勫触瀹ュ泦鐐寸▔閺屻儮鍋撳Δ鈧ぐ鍧楀礆閸℃稒顓?
     */
    @Override
    public String selectDeptNameByIds(String deptIds) {
        List<String> list = new ArrayList<>();
        for (Long id : StringUtils.splitTo(deptIds, Convert::toLong)) {
            SysDeptVo vo = SpringUtils.getAopProxy(this).selectDeptById(id);
            if (ObjectUtil.isNotNull(vo)) {
                list.add(vo.getDeptName());
            }
        }
        return StringUtils.joinComma(list);
    }

    /**
     * 闁哄秷顫夊畵渚€鏌堥妸鈺傦紝ID闁哄被鍎撮妤呮焾閵娾晜锛岄悹鎰枙閻绂?
     *
     * @param deptId 闂侇喓鍔戝Λ鐞丏闁挎稑鐬奸弫銈嗙鎼淬垹鐦归悗瑙勫哺濞撳墎鎲版担鍦弨閻犲洢鍨诲▓鎴︽焾閵娾晜锛?
     * @return 閺夆晜鏌ㄥú鏍嫚閵夆晛鍔ラ梻鍌樺妿濞堟垹鎷归悢鑽ょ厬濞存粎鐦―
     */
    @Override
    public Long selectDeptLeaderById(Long deptId) {
        SysDeptVo vo = SpringUtils.getAopProxy(this).selectDeptById(deptId);
        return vo.getLeader();
    }

    /**
     * 闁哄被鍎撮妤呮焾閵娾晜锛?
     *
     * @return 闂侇喓鍔戝Λ顒勫礆濡ゅ嫨鈧?
     */
    @Override
    public List<DeptDTO> selectDeptsByList() {
        List<SysDeptVo> list = baseMapper.selectDeptList(new LambdaQueryWrapper<SysDept>()
            .select(SysDept::getDeptId, SysDept::getDeptName, SysDept::getParentId)
            .eq(SysDept::getStatus, SystemConstants.NORMAL));
        return BeanUtil.copyToList(list, DeptDTO.class);
    }

    /**
     * 闁哄秷顫夊畵涓闁哄被鍎撮妤呭箥閳ь剟寮垫径濠勬憤闂侇喓鍔戝Λ顒勫极鐢喚绀勬慨婵撶到閻栧爼鎮╅懜纰樺亾娓氬﹦绀?
     *
     * @param deptId 闂侇喓鍔戝Λ鐞丏
     * @return 閻庢稒鍔欓崕鎾⒒閵婏附娈?
     */
    @Override
    public long selectNormalChildrenDeptById(Long deptId) {
        return baseMapper.selectCount(new LambdaQueryWrapper<SysDept>()
            .eq(SysDept::getStatus, SystemConstants.NORMAL)
            .apply(DataBaseHelper.findInSet(deptId, "ancestors")));
    }

    /**
     * 闁哄嫷鍨伴幆浣衡偓娑櫭﹢顏嗏偓娑欏姌婵☆參鎮?
     *
     * @param deptId 闂侇喓鍔戝Λ鐞丏
     * @return 缂備焦鎸婚悘?
     */
    @Override
    public boolean hasChildByDeptId(Long deptId) {
        return baseMapper.exists(new LambdaQueryWrapper<SysDept>()
            .eq(SysDept::getParentId, deptId));
    }

    /**
     * 闁哄被鍎撮妤呮焾閵娾晜锛岄柡鍕靛灠閹胶鈧稒锚濠€顏堟偨閵婏箑鐓?
     *
     * @param deptId 闂侇喓鍔戝Λ鐞丏
     * @return 缂備焦鎸婚悘?true 閻庢稒锚濠€?false 濞戞挸绉撮悺銊╁捶?
     */
    @Override
    public boolean checkDeptExistUser(Long deptId) {
        return userMapper.exists(new LambdaQueryWrapper<SysUser>()
            .eq(SysUser::getDeptId, deptId));
    }

    /**
     * 闁哄稄绻濋悰娆撴焾閵娾晜锛岄柛姘Ф琚ㄩ柡鍕靛灠閹線宕娆戭伇
     *
     * @param dept 闂侇喓鍔戝Λ顒佺┍閳╁啩绱?
     * @return 缂備焦鎸婚悘?
     */
    @Override
    public boolean checkDeptNameUnique(SysDeptBo dept) {
        boolean exist = baseMapper.exists(new LambdaQueryWrapper<SysDept>()
            .eq(SysDept::getDeptName, dept.getDeptName())
            .eq(SysDept::getParentId, dept.getParentId())
            .ne(ObjectUtil.isNotNull(dept.getDeptId()), SysDept::getDeptId, dept.getDeptId()));
        return !exist;
    }

    /**
     * 闁哄稄绻濋悰娆撴焾閵娾晜锛岄柡鍕靛灠閹線寮垫径瀣闁硅鍠楀鍫ユ⒔?
     *
     * @param deptId 闂侇喓鍔戝Λ鐞瞕
     */
    @Override
    public void checkDeptDataScope(Long deptId) {
        if (ObjectUtil.isNull(deptId)) {
            return;
        }
        if (LoginHelper.isSuperAdmin()) {
            return;
        }
        if (baseMapper.countDeptById(deptId) == 0) {
            throw new ServiceException("娌℃湁鏉冮檺璁块棶閮ㄩ棬鏁版嵁");
        }
    }

    /**
     * 闁哄倹婢橀·鍐╃┍濠靛棛鎽犻梺顔哄姂濡剚绌遍埄鍐х礀
     *
     * @param bo 闂侇喓鍔戝Λ顒佺┍閳╁啩绱?
     * @return 缂備焦鎸婚悘?
     */
    @CacheEvict(cacheNames = CacheNames.SYS_DEPT_AND_CHILD, allEntries = true)
    @Override
    public int insertDept(SysDeptBo bo) {
        SysDept info = baseMapper.selectById(bo.getParentId());
        // 濠碘€冲€归悘澶愭偉閹澘螡闁绘劙鈧稓鐟濆☉鎾跺劋椤掓粎鏁崫銉バ﹂柟?闁告帗鐟ょ粭澶愬礂娴ｇ瓔鍟呴柡鍌涙緲椤ゅ啰鈧稒鍔樻俊顓㈡倷?
        if (!SystemConstants.NORMAL.equals(info.getStatus())) {
            throw new ServiceException("操作失败");
        }
        SysDept dept = MapstructUtils.convert(bo, SysDept.class);
        dept.setAncestors(info.getAncestors() + StringUtils.SEPARATOR + dept.getParentId());
        return baseMapper.insert(dept);
    }

    /**
     * 濞ｅ浂鍠楅弫鍏肩┍濠靛棛鎽犻梺顔哄姂濡剚绌遍埄鍐х礀
     *
     * @param bo 闂侇喓鍔戝Λ顒佺┍閳╁啩绱?
     * @return 缂備焦鎸婚悘?
     */
    @Caching(evict = {
        @CacheEvict(cacheNames = CacheNames.SYS_DEPT, key = "#bo.deptId"),
        @CacheEvict(cacheNames = CacheNames.SYS_DEPT_AND_CHILD, allEntries = true)
    })
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateDept(SysDeptBo bo) {
        SysDept dept = MapstructUtils.convert(bo, SysDept.class);
        SysDept oldDept = baseMapper.selectById(dept.getDeptId());
        if (ObjectUtil.isNull(oldDept)) {
            throw new ServiceException("操作失败");
        }
        if (!oldDept.getParentId().equals(dept.getParentId())) {
            // 濠碘€冲€归悘澶愬及椤栨稒鐓€闁绘牕鐖奸崕鎾⒒?闁告帗鐟﹂悧搴㈩殽鐏炵偓笑闁告熬绠戦崣鍧楀嫉婢跺鐓€闁绘牕鐖奸崕鎾⒒閵婏附缍€闂?闂侇剙鐏濋崢銈囨惥婵犲啯缍€
            this.checkDeptDataScope(dept.getParentId());
            SysDept newParentDept = baseMapper.selectById(dept.getParentId());
            if (ObjectUtil.isNotNull(newParentDept)) {
                String newAncestors = newParentDept.getAncestors() + StringUtils.SEPARATOR + newParentDept.getDeptId();
                String oldAncestors = oldDept.getAncestors();
                dept.setAncestors(newAncestors);
                updateDeptChildren(dept.getDeptId(), newAncestors, oldAncestors);
            }
        } else {
            dept.setAncestors(oldDept.getAncestors());
        }
        int result = baseMapper.updateById(dept);
        // 濠碘€冲€归悘澶愭焾閵娾晜锛岄柣妯垮煐閳ь兛妞掔拹鐔煎触椤栨粍鏆忛柨娑樺缁楁牠鏌堥妸鈺傦紝缂佷焦鐗滄鍥礆濡ゅ嫨鈧啯绋夊鍕缂佸瞼灏ㄧ槐婵囩▔閺冨牆鍔ラ梻鍌樺妿椤ㄦ稓鐥閸亞鎮伴妸銈囩憹缂佹稑顦花顒勫冀瑜版帒鍔ラ梻鍌樺妿椤ㄦ稓鐥閸亞鎮伴…鎺旂濠碘€冲€归悘澶愭焾閵娾晜锛岀紒浣圭墱妤犲洭宕氬Δ鍕┾偓鍐╃▔瀹ュ洨鎼煎ù婊冨閻楁挳鏌堥妸鈺傦紝缂佷焦鐗滄鍥礆濡ゅ嫨鈧啴鏁嶇仦钘夌仧閻犲洤鐡ㄥΣ鎴犫偓娑櫭﹢顏呯▔婵犲嫰鐛撻梺顔哄姂濡剟鏁?
        if (SystemConstants.NORMAL.equals(dept.getStatus())
            && StringUtils.isNotEmpty(dept.getAncestors())
            && !StringUtils.equals(SystemConstants.ROOT_DEPT_ANCESTORS, dept.getAncestors())) {
            // 濠碘€冲€归悘澶屾嫚閵夆晛鍔ラ梻鍌樺妽濡叉悂宕ラ婊勬殢闁绘鍩栭埀顑跨筏缁辨繈宕氬▎蹇斿剻闁活潿鍔忛姘舵焾閵娾晜锛岄柣銊ュ婢у秹寮垫径澶岀憪缂佺嫏鍥у姤闂?
            updateParentDeptStatusNormal(dept);
        }
        return result;
    }

    /**
     * 濞ｅ浂鍠楅弫鑲╂嫚閵夆晛鍔ラ梻鍌樺妿濞堟垿鎮ラ崜渚€鐛撻梺顔哄姂濡剟鎮╅懜纰樺亾?
     *
     * @param dept 鐟滅増鎸告晶鐘绘焾閵娾晜锛?
     */
    private void updateParentDeptStatusNormal(SysDept dept) {
        String ancestors = dept.getAncestors();
        Long[] deptIds = Convert.toLongArray(ancestors);
        baseMapper.update(null, new LambdaUpdateWrapper<SysDept>()
            .set(SysDept::getStatus, SystemConstants.NORMAL)
            .in(SysDept::getDeptId, Arrays.asList(deptIds)));
    }

    /**
     * 濞ｅ浂鍠楅弫鑲┾偓娑欏姇閸樻挾妲愰悩鎻掑綘缂?
     *
     * @param deptId       閻炴凹鍋傞幈銊╁绩閸︻厽鐣遍梺顔哄姂濡悂D
     * @param newAncestors 闁哄倹澹嗗▓鎴︽偉缁傛坏闂傚棗妫楅幃?
     * @param oldAncestors 闁哄唲鍛暠闁绘牜顪侱闂傚棗妫楅幃?
     */
    private void updateDeptChildren(Long deptId, String newAncestors, String oldAncestors) {
        List<SysDept> children = baseMapper.selectList(new LambdaQueryWrapper<SysDept>()
            .apply(DataBaseHelper.findInSet(deptId, "ancestors")));
        List<SysDept> list = new ArrayList<>();
        for (SysDept child : children) {
            SysDept dept = new SysDept();
            dept.setDeptId(child.getDeptId());
            dept.setAncestors(child.getAncestors().replaceFirst(oldAncestors, newAncestors));
            list.add(dept);
        }
        if (CollUtil.isNotEmpty(list)) {
            if (baseMapper.updateBatchById(list)) {
                list.forEach(dept -> CacheUtils.evict(CacheNames.SYS_DEPT, dept.getDeptId()));
            }
        }
    }

    /**
     * 闁告帞濞€濞呭酣鏌堥妸鈺傦紝缂佺媴绱曢幃濠冪┍閳╁啩绱?
     *
     * @param deptId 闂侇喓鍔戝Λ鐞丏
     * @return 缂備焦鎸婚悘?
     */
    @Caching(evict = {
        @CacheEvict(cacheNames = CacheNames.SYS_DEPT, key = "#deptId"),
        @CacheEvict(cacheNames = CacheNames.SYS_DEPT_AND_CHILD, key = "#deptId")
    })
    @Override
    public int deleteDeptById(Long deptId) {
        return baseMapper.deleteById(deptId);
    }


    /**
     * 闁哄秷顫夊畵渚€鏌堥妸鈺傦紝 ID 闁告帗顨夐妴鍐蓟閵夘煈鍤勯梺顔哄姂濡剟宕ュ鍥嗙偤寮伴悩鑼闁稿繐纾柈?
     *
     * @param deptIds 闂侇喓鍔戝Λ?ID 闁告帗顨夐妴?
     * @return Map闁挎稑鑻崣鐐▔?key 濞戞挻妞介崕鎾⒒?ID闁挎稑鐦塧lue 濞戞挸鎼顔芥償閺冨倹鐣遍梺顔哄姂濡剟宕ュ鍥?
     */
    @Override
    public Map<Long, String> selectDeptNamesByIds(List<Long> deptIds) {
        if (CollUtil.isEmpty(deptIds)) {
            return Collections.emptyMap();
        }
        List<SysDept> list = baseMapper.selectList(
            new LambdaQueryWrapper<SysDept>()
                .select(SysDept::getDeptId, SysDept::getDeptName)
                .in(SysDept::getDeptId, deptIds)
        );
        return StreamUtils.toMap(list, SysDept::getDeptId, SysDept::getDeptName);
    }

}
