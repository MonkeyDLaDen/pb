package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.dromara.common.core.constant.SystemConstants;
import org.dromara.common.core.utils.StreamUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.SysMenu;
import org.dromara.system.domain.vo.SysMenuVo;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * 鑿滃崟琛?鏁版嵁灞?
 *
 * @author Lion Li
 */
public interface SysMenuMapper extends BaseMapperPlus<SysMenu, SysMenuVo> {

    /**
     * 鏋勫缓鐢ㄦ埛鏉冮檺鑿滃崟 SQL
     *
     * <p>
     * 鏌ヨ鐢ㄦ埛鎵€灞炶鑹叉墍鎷ユ湁鐨勮彍鍗曟潈闄愶紝鐢ㄤ簬鏉冮檺鍒ゆ柇銆佽彍鍗曞姞杞界瓑鍦烘櫙
     * </p>
     *
     * @param userId 鐢ㄦ埛ID
     * @return SQL 瀛楃涓诧紝鐢ㄤ簬 inSql 鏉′欢
     */
    default String buildMenuByUserSql(Long userId) {
        return """
                select menu_id from sys_role_menu where role_id in (
                    select sur.role_id from sys_user_role sur
                        left join sys_role sr on sr.role_id = sur.role_id
                        where sur.user_id = %d and sr.status = '0'
                )
            """.formatted(userId);
    }

    /**
     * 鏋勫缓瑙掕壊瀵瑰簲鐨勮彍鍗旾D SQL 瀛愭煡璇?
     *
     * <p>
     * 鐢ㄤ簬鏍规嵁瑙掕壊ID鏌ヨ鍏舵墍鎷ユ湁鐨勮彍鍗曟潈闄愶紙鐢ㄤ簬鏉冮檺鏍囪瘑銆佽彍鍗曟樉绀虹瓑鍦烘櫙锛?
     * 閫氬父閰嶅悎 inSql 浣跨敤
     * </p>
     *
     * @param roleId 瑙掕壊ID
     * @return 鏌ヨ鑿滃崟ID鐨?SQL 瀛愭煡璇㈠瓧绗︿覆
     */
    default String buildMenuByRoleSql(Long roleId) {
        return """
                select srm.menu_id from sys_role_menu srm
                    left join sys_role sr on sr.role_id = srm.role_id
                    where srm.role_id = %d and sr.status = '0'
            """.formatted(roleId);
    }

    /**
     * 鏋勫缓瑙掕壊鎵€鍏宠仈鑿滃崟鐨勭埗鑿滃崟ID鏌ヨ SQL
     *
     * <p>
     * 鐢ㄤ簬閰嶅悎鑿滃崟鍕鹃€夋爲缁撴瀯鐨?{@code menuCheckStrictly} 妯″紡锛岃繃婊ゆ帀闈炲彾瀛愯妭鐐癸紙鐖惰彍鍗曪級锛?
     * 鍙繑鍥炶鑹插疄闄呭嬀閫夌殑鏈骇鑿滃崟
     * </p>
     *
     * @param roleId 瑙掕壊ID
     * @return SQL 璇彞瀛楃涓诧紙鏌ヨ鑿滃崟鐨勭埗鑿滃崟ID锛?
     */
    default String buildParentMenuByRoleSql(Long roleId) {
        return """
                select parent_id from sys_menu where menu_id in (
                    select srm.menu_id from sys_role_menu srm
                        left join sys_role sr on sr.role_id = srm.role_id
                        where srm.role_id = %d and sr.status = '0'
                )
            """.formatted(roleId);
    }

    /**
     * 鏍规嵁鐢ㄦ埛ID鏌ヨ鏉冮檺
     *
     * @param userId 鐢ㄦ埛ID
     * @return 鏉冮檺鍒楄〃
     */
    default Set<String> selectMenuPermsByUserId(Long userId) {
        List<String> list = this.selectObjs(
            new LambdaQueryWrapper<SysMenu>()
                .select(SysMenu::getPerms)
                .inSql(SysMenu::getMenuId, this.buildMenuByUserSql(userId))
                .isNotNull(SysMenu::getPerms)
        );
        return new HashSet<>(StreamUtils.filter(list, StringUtils::isNotBlank));
    }

    /**
     * 鏍规嵁瑙掕壊ID鏌ヨ鏉冮檺
     *
     * @param roleId 瑙掕壊ID
     * @return 鏉冮檺鍒楄〃
     */
    default Set<String> selectMenuPermsByRoleId(Long roleId) {
        List<String> list = this.selectObjs(
            new LambdaQueryWrapper<SysMenu>()
                .select(SysMenu::getPerms)
                .inSql(SysMenu::getMenuId, this.buildMenuByRoleSql(roleId))
                .isNotNull(SysMenu::getPerms)
        );
        return new HashSet<>(StreamUtils.filter(list, StringUtils::isNotBlank));
    }

    /**
     * 鏍规嵁鐢ㄦ埛ID鏌ヨ鑿滃崟
     *
     * @return 鑿滃崟鍒楄〃
     */
    default List<SysMenu> selectMenuTreeAll() {
        LambdaQueryWrapper<SysMenu> lqw = new LambdaQueryWrapper<SysMenu>()
            .in(SysMenu::getMenuType, SystemConstants.TYPE_DIR, SystemConstants.TYPE_MENU)
            .eq(SysMenu::getStatus, SystemConstants.NORMAL)
            .orderByAsc(SysMenu::getParentId)
            .orderByAsc(SysMenu::getOrderNum);
        return this.selectList(lqw);
    }

    /**
     * 鏍规嵁瑙掕壊ID鏌ヨ鑿滃崟鏍戜俊鎭?
     *
     * @param roleId            瑙掕壊ID
     * @param menuCheckStrictly 鑿滃崟鏍戦€夋嫨椤规槸鍚﹀叧鑱旀樉绀?
     * @return 閫変腑鑿滃崟鍒楄〃
     */
    default List<Long> selectMenuListByRoleId(Long roleId, boolean menuCheckStrictly) {
        LambdaQueryWrapper<SysMenu> wrapper = new LambdaQueryWrapper<>();
        wrapper.select(SysMenu::getMenuId)
            .inSql(SysMenu::getMenuId, buildMenuByRoleSql(roleId))
            .orderByAsc(SysMenu::getParentId)
            .orderByAsc(SysMenu::getOrderNum);
        if (menuCheckStrictly) {
            wrapper.notInSql(SysMenu::getMenuId, this.buildParentMenuByRoleSql(roleId));
        }
        return this.selectObjs(wrapper);
    }

}
