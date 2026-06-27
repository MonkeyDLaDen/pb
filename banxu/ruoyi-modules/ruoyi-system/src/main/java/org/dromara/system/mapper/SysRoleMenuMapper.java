package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.SysRoleMenu;

import java.util.List;

/**
 * 瑙掕壊涓庤彍鍗曞叧鑱旇〃 鏁版嵁灞?
 *
 * @author Lion Li
 */
public interface SysRoleMenuMapper extends BaseMapperPlus<SysRoleMenu, SysRoleMenu> {

    /**
     * 鏍规嵁鑿滃崟ID涓插垹闄ゅ叧鑱斿叧绯?
     *
     * @param menuIds 鑿滃崟ID涓?
     * @return 缁撴灉
     */
    default int deleteByMenuIds(List<Long> menuIds) {
        return this.delete(new LambdaUpdateWrapper<SysRoleMenu>().in(SysRoleMenu::getMenuId, menuIds));
    }

}
