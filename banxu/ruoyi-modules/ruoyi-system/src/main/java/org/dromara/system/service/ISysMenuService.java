package org.dromara.system.service;

import cn.hutool.core.lang.tree.Tree;
import org.dromara.system.domain.SysMenu;
import org.dromara.system.domain.bo.SysMenuBo;
import org.dromara.system.domain.vo.RouterVo;
import org.dromara.system.domain.vo.SysMenuVo;

import java.util.List;
import java.util.Set;

/**
 * 鑿滃崟 涓氬姟灞?
 *
 * @author Lion Li
 */
public interface ISysMenuService {

    /**
     * 鏍规嵁鐢ㄦ埛鏌ヨ绯荤粺鑿滃崟鍒楄〃
     *
     * @param userId 鐢ㄦ埛ID
     * @return 鑿滃崟鍒楄〃
     */
    List<SysMenuVo> selectMenuList(Long userId);

    /**
     * 鏍规嵁鐢ㄦ埛鏌ヨ绯荤粺鑿滃崟鍒楄〃
     *
     * @param menu   鑿滃崟淇℃伅
     * @param userId 鐢ㄦ埛ID
     * @return 鑿滃崟鍒楄〃
     */
    List<SysMenuVo> selectMenuList(SysMenuBo menu, Long userId);

    /**
     * 鏍规嵁鐢ㄦ埛ID鏌ヨ鏉冮檺
     *
     * @param userId 鐢ㄦ埛ID
     * @return 鏉冮檺鍒楄〃
     */
    Set<String> selectMenuPermsByUserId(Long userId);

    /**
     * 鏍规嵁瑙掕壊ID鏌ヨ鏉冮檺
     *
     * @param roleId 瑙掕壊ID
     * @return 鏉冮檺鍒楄〃
     */
    Set<String> selectMenuPermsByRoleId(Long roleId);

    /**
     * 鏍规嵁鐢ㄦ埛ID鏌ヨ鑿滃崟鏍戜俊鎭?
     *
     * @param userId 鐢ㄦ埛ID
     * @return 鑿滃崟鍒楄〃
     */
    List<SysMenu> selectMenuTreeByUserId(Long userId);

    /**
     * 鏍规嵁瑙掕壊ID鏌ヨ鑿滃崟鏍戜俊鎭?
     *
     * @param roleId 瑙掕壊ID
     * @return 閫変腑鑿滃崟鍒楄〃
     */
    List<Long> selectMenuListByRoleId(Long roleId);

    /**
     * 鏍规嵁绉熸埛濂楅ID鏌ヨ鑿滃崟鏍戜俊鎭?
     *
     * @param packageId 绉熸埛濂楅ID
     * @return 閫変腑鑿滃崟鍒楄〃
     */
    List<Long> selectMenuListByPackageId(Long packageId);

    /**
     * 鏋勫缓鍓嶇璺敱鎵€闇€瑕佺殑鑿滃崟
     *
     * @param menus 鑿滃崟鍒楄〃
     * @return 璺敱鍒楄〃
     */
    List<RouterVo> buildMenus(List<SysMenu> menus);

    /**
     * 鏋勫缓鍓嶇鎵€闇€瑕佷笅鎷夋爲缁撴瀯
     *
     * @param menus 鑿滃崟鍒楄〃
     * @return 涓嬫媺鏍戠粨鏋勫垪琛?
     */
    List<Tree<Long>> buildMenuTreeSelect(List<SysMenuVo> menus);

    /**
     * 鏍规嵁鑿滃崟ID鏌ヨ淇℃伅
     *
     * @param menuId 鑿滃崟ID
     * @return 鑿滃崟淇℃伅
     */
    SysMenuVo selectMenuById(Long menuId);

    /**
     * 鏄惁瀛樺湪鑿滃崟瀛愯妭鐐?
     *
     * @param menuId 鑿滃崟ID
     * @return 缁撴灉 true 瀛樺湪 false 涓嶅瓨鍦?
     */
    boolean hasChildByMenuId(Long menuId);

    /**
     * 鏄惁瀛樺湪鑿滃崟瀛愯妭鐐?
     *
     * @param menuIds 鑿滃崟ID涓?
     * @return 缁撴灉 true 瀛樺湪 false 涓嶅瓨鍦?
     */
    boolean hasChildByMenuId(List<Long> menuIds);

    /**
     * 鏌ヨ鑿滃崟鏄惁瀛樺湪瑙掕壊
     *
     * @param menuId 鑿滃崟ID
     * @return 缁撴灉 true 瀛樺湪 false 涓嶅瓨鍦?
     */
    boolean checkMenuExistRole(Long menuId);

    /**
     * 鏂板淇濆瓨鑿滃崟淇℃伅
     *
     * @param bo 鑿滃崟淇℃伅
     * @return 缁撴灉
     */
    int insertMenu(SysMenuBo bo);

    /**
     * 淇敼淇濆瓨鑿滃崟淇℃伅
     *
     * @param bo 鑿滃崟淇℃伅
     * @return 缁撴灉
     */
    int updateMenu(SysMenuBo bo);

    /**
     * 鍒犻櫎鑿滃崟绠＄悊淇℃伅
     *
     * @param menuId 鑿滃崟ID
     * @return 缁撴灉
     */
    int deleteMenuById(Long menuId);

    /**
     * 鎵归噺鍒犻櫎鑿滃崟绠＄悊淇℃伅
     *
     * @param menuIds 鑿滃崟ID涓?
     * @return 缁撴灉
     */
    void deleteMenuById(List<Long> menuIds);

    /**
     * 鏍￠獙鑿滃崟鍚嶇О鏄惁鍞竴
     *
     * @param menu 鑿滃崟淇℃伅
     * @return 缁撴灉
     */
    boolean checkMenuNameUnique(SysMenuBo menu);

    /**
     * 鏍￠獙璺敱缁勫悎鏄惁鍞竴
     *
     * @param menu 鑿滃崟淇℃伅
     * @return 缁撴灉
     */
    boolean checkRouteConfigUnique(SysMenuBo menu);

}
