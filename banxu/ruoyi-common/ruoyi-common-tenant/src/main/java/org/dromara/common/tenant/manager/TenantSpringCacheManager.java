package org.dromara.common.tenant.manager;

import com.baomidou.mybatisplus.core.plugins.InterceptorIgnoreHelper;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.constant.GlobalConstants;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.cache.manager.PlusSpringCacheManager;
import org.dromara.common.tenant.helper.TenantHelper;
import org.springframework.cache.Cache;

/**
 * 閲嶅啓 cacheName 澶勭悊鏂规硶 鏀寔澶氱鎴?
 *
 * @author Lion Li
 */
@Slf4j
public class TenantSpringCacheManager extends PlusSpringCacheManager {

    public TenantSpringCacheManager() {
    }

    @Override
    public Cache getCache(String name) {
        if (InterceptorIgnoreHelper.willIgnoreTenantLine("")) {
            return super.getCache(name);
        }
        if (StringUtils.contains(name, GlobalConstants.GLOBAL_REDIS_KEY)) {
            return super.getCache(name);
        }
        String tenantId = TenantHelper.getTenantId();
        if (StringUtils.isBlank(tenantId)) {
            log.error("鏃犳硶鑾峰彇鏈夋晥鐨勭鎴穒d -> Null");
        }
        if (StringUtils.startsWith(name, tenantId)) {
            // 濡傛灉瀛樺湪鍒欑洿鎺ヨ繑鍥?
            return super.getCache(name);
        }
        return super.getCache(tenantId + ":" + name);
    }

}
