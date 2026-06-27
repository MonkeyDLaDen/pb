package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.dromara.common.core.utils.StreamUtils;
import org.dromara.common.mybatis.annotation.DataColumn;
import org.dromara.common.mybatis.annotation.DataPermission;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.common.mybatis.helper.DataBaseHelper;
import org.dromara.system.domain.SysDept;
import org.dromara.system.domain.vo.SysDeptVo;

import java.util.List;

/**
 * 閮ㄩ棬绠＄悊 鏁版嵁灞?
 *
 * @author Lion Li
 */
public interface SysDeptMapper extends BaseMapperPlus<SysDept, SysDeptVo> {

    /**
     * 鏋勫缓瑙掕壊瀵瑰簲鐨勯儴闂?SQL 鏌ヨ璇彞
     *
     * <p>璇?SQL 鐢ㄤ簬鏌ヨ鏌愪釜瑙掕壊鍏宠仈鐨勬墍鏈夐儴闂?ID锛屽父鐢ㄤ簬鏁版嵁鏉冮檺鎺у埗</p>
     *
     * @param roleId 瑙掕壊ID
     * @return 鏌ヨ閮ㄩ棬ID鐨?SQL 璇彞瀛楃涓?
     */
    default String buildDeptByRoleSql(Long roleId) {
        return """
                select srd.dept_id from sys_role_dept srd
                    left join sys_role sr on sr.role_id = srd.role_id
                    where srd.role_id = %d and sr.status = '0'
            """.formatted(roleId);
    }

    /**
     * 鏋勫缓 SQL 鏌ヨ锛岀敤浜庤幏鍙栧綋鍓嶈鑹叉嫢鏈夌殑閮ㄩ棬涓墍鏈夌殑鐖堕儴闂↖D
     *
     * <p>
     * 璇?SQL 鐢ㄤ簬 deptCheckStrictly 鍦烘櫙涓嬶紝鎺掗櫎闈炲彾瀛愯妭鐐癸紙鐖惰妭鐐癸級鐢ㄣ€?
     * </p>
     *
     * @param roleId 瑙掕壊ID
     * @return SQL 璇彞瀛楃涓诧紝鏌ヨ瑙掕壊涓嬮儴闂ㄧ殑鎵€鏈夌埗閮ㄩ棬ID
     */
    default String buildParentDeptByRoleSql(Long roleId) {
        return """
                select parent_id from sys_dept where dept_id in (
                    select srd.dept_id from sys_role_dept srd
                        left join sys_role sr on sr.role_id = srd.role_id
                        where srd.role_id = %d and sr.status = '0'
                )
            """.formatted(roleId);
    }

    /**
     * 鏌ヨ閮ㄩ棬绠＄悊鏁版嵁
     *
     * @param queryWrapper 鏌ヨ鏉′欢
     * @return 閮ㄩ棬淇℃伅闆嗗悎
     */
    @DataPermission({
        @DataColumn(key = "deptName", value = "dept_id")
    })
    default List<SysDeptVo> selectDeptList(Wrapper<SysDept> queryWrapper) {
        return this.selectVoList(queryWrapper);
    }

    /**
     * 鍒嗛〉鏌ヨ閮ㄩ棬绠＄悊鏁版嵁
     *
     * @param page         鍒嗛〉淇℃伅
     * @param queryWrapper 鏌ヨ鏉′欢
     * @return 閮ㄩ棬淇℃伅闆嗗悎
     */
    @DataPermission({
        @DataColumn(key = "deptName", value = "dept_id"),
    })
    default Page<SysDeptVo> selectPageDeptList(Page<SysDept> page, Wrapper<SysDept> queryWrapper) {
        return this.selectVoPage(page, queryWrapper);
    }

    /**
     * 缁熻鎸囧畾閮ㄩ棬ID鐨勯儴闂ㄦ暟閲?
     *
     * @param deptId 閮ㄩ棬ID
     * @return 璇ラ儴闂↖D鐨勯儴闂ㄦ暟閲?
     */
    @DataPermission({
        @DataColumn(key = "deptName", value = "dept_id")
    })
    default long countDeptById(Long deptId) {
        return this.selectCount(new LambdaQueryWrapper<SysDept>().eq(SysDept::getDeptId, deptId));
    }

    /**
     * 鏍规嵁鐖堕儴闂↖D鏌ヨ鍏舵墍鏈夊瓙閮ㄩ棬鐨勫垪琛?
     *
     * @param parentId 鐖堕儴闂↖D
     * @return 鍖呭惈瀛愰儴闂ㄧ殑鍒楄〃
     */
    default List<SysDept> selectListByParentId(Long parentId) {
        return this.selectList(new LambdaQueryWrapper<SysDept>()
            .select(SysDept::getDeptId)
            .apply(DataBaseHelper.findInSet(parentId, "ancestors")));
    }

    /**
     * 鏌ヨ鏌愪釜閮ㄩ棬鍙婂叾鎵€鏈夊瓙閮ㄩ棬ID锛堝惈鑷韩锛?
     *
     * @param parentId 鐖堕儴闂↖D
     * @return 閮ㄩ棬ID闆嗗悎
     */
    default List<Long> selectDeptAndChildById(Long parentId) {
        List<SysDept> deptList = this.selectListByParentId(parentId);
        List<Long> deptIds = StreamUtils.toList(deptList, SysDept::getDeptId);
        deptIds.add(parentId);
        return deptIds;
    }

    /**
     * 鏍规嵁瑙掕壊ID鏌ヨ閮ㄩ棬鏍戜俊鎭?
     *
     * @param roleId            瑙掕壊ID
     * @param deptCheckStrictly 閮ㄩ棬鏍戦€夋嫨椤规槸鍚﹀叧鑱旀樉绀?
     * @return 閫変腑閮ㄩ棬鍒楄〃
     */
    default List<Long> selectDeptListByRoleId(Long roleId, boolean deptCheckStrictly) {
        LambdaQueryWrapper<SysDept> wrapper = new LambdaQueryWrapper<>();
        wrapper.select(SysDept::getDeptId)
            .inSql(SysDept::getDeptId, this.buildDeptByRoleSql(roleId))
            .orderByAsc(SysDept::getParentId)
            .orderByAsc(SysDept::getOrderNum);
        if (deptCheckStrictly) {
            wrapper.notInSql(SysDept::getDeptId, this.buildParentDeptByRoleSql(roleId));
        }
        return this.selectObjs(wrapper);
    }

}
