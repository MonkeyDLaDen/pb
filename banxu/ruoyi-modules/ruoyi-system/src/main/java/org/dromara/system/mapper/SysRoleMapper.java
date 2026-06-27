package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;
import org.dromara.common.mybatis.annotation.DataColumn;
import org.dromara.common.mybatis.annotation.DataPermission;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.SysRole;
import org.dromara.system.domain.vo.SysRoleVo;

import java.util.List;

/**
 * 瑙掕壊琛?鏁版嵁灞?
 *
 * @author Lion Li
 */
public interface SysRoleMapper extends BaseMapperPlus<SysRole, SysRoleVo> {

    /**
     * 鏋勫缓鏍规嵁鐢ㄦ埛ID鏌ヨ瑙掕壊ID鐨凷QL瀛愭煡璇?
     *
     * @param userId 鐢ㄦ埛ID
     * @return 鏌ヨ鐢ㄦ埛瀵瑰簲瑙掕壊ID鐨凷QL璇彞瀛楃涓?
     */
    default String buildRoleByUserSql(Long userId) {
        return """
                select role_id from sys_user_role where user_id = %d
            """.formatted(userId);
    }

    /**
     * 鍒嗛〉鏌ヨ瑙掕壊鍒楄〃
     *
     * @param page         鍒嗛〉瀵硅薄
     * @param queryWrapper 鏌ヨ鏉′欢
     * @return 鍖呭惈瑙掕壊淇℃伅鐨勫垎椤电粨鏋?
     */
    @DataPermission({
        @DataColumn(key = "deptName", value = "create_dept"),
        @DataColumn(key = "userName", value = "create_by")
    })
    default Page<SysRoleVo> selectPageRoleList(@Param("page") Page<SysRole> page, @Param(Constants.WRAPPER) Wrapper<SysRole> queryWrapper) {
        return this.selectVoPage(page, queryWrapper);
    }

    /**
     * 鏍规嵁鏉′欢鏌ヨ瑙掕壊鏁版嵁
     *
     * @param queryWrapper 鏌ヨ鏉′欢
     * @return 瑙掕壊鏁版嵁闆嗗悎淇℃伅
     */
    @DataPermission({
        @DataColumn(key = "deptName", value = "create_dept"),
        @DataColumn(key = "userName", value = "create_by")
    })
    default List<SysRoleVo> selectRoleList(@Param(Constants.WRAPPER) Wrapper<SysRole> queryWrapper) {
        return this.selectVoList(queryWrapper);
    }

    /**
     * 鏍规嵁瑙掕壊ID闆嗗悎鏌ヨ瑙掕壊鏁伴噺
     *
     * @param roleIds 瑙掕壊ID鍒楄〃
     * @return 鍖归厤鐨勮鑹叉暟閲?
     */
    @DataPermission({
        @DataColumn(key = "deptName", value = "create_dept"),
        @DataColumn(key = "userName", value = "create_by")
    })
    default long selectRoleCount(List<Long> roleIds) {
        return this.selectCount(new LambdaQueryWrapper<SysRole>().in(SysRole::getRoleId, roleIds));
    }

    /**
     * 鏍规嵁瑙掕壊ID鏌ヨ瑙掕壊淇℃伅
     *
     * @param roleId 瑙掕壊ID
     * @return 瀵瑰簲鐨勮鑹蹭俊鎭?
     */
    @DataPermission({
        @DataColumn(key = "deptName", value = "create_dept"),
        @DataColumn(key = "userName", value = "create_by")
    })
    default SysRoleVo selectRoleById(Long roleId) {
        return this.selectVoById(roleId);
    }

    /**
     * 鏍规嵁鐢ㄦ埛ID鏌ヨ瑙掕壊
     *
     * @param userId 鐢ㄦ埛ID
     * @return 瑙掕壊鍒楄〃
     */
    default List<SysRoleVo> selectRolesByUserId(Long userId) {
        return this.selectVoList(new LambdaQueryWrapper<SysRole>()
            .select(SysRole::getRoleId, SysRole::getRoleName, SysRole::getRoleKey,
                SysRole::getRoleSort, SysRole::getDataScope, SysRole::getStatus)
            .inSql(SysRole::getRoleId, this.buildRoleByUserSql(userId)));
    }

}
