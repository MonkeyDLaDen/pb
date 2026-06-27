package org.dromara.system.controller.monitor;

import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.common.cache.utils.CacheStoreUtils;
import org.dromara.common.core.domain.R;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Properties;

/**
 * Cache monitor.
 */
@RestController
@RequestMapping("/monitor/cache")
public class CacheController {

    @SaCheckPermission("monitor:cache:list")
    @GetMapping()
    public R<CacheListInfoVo> getInfo() {
        Properties info = new Properties();
        info.setProperty("cache.provider", "local");
        info.setProperty("cache.type", "caffeine/concurrent-map");
        info.setProperty("cache.client", CacheStoreUtils.getClient().getId());

        long cacheSize = CacheStoreUtils.keys("*").size();
        List<Map<String, String>> commandStats = new ArrayList<>();
        commandStats.add(Map.of("name", "keys", "value", String.valueOf(cacheSize)));
        return R.ok(new CacheListInfoVo(info, cacheSize, commandStats));
    }

    public record CacheListInfoVo(Properties info, Long dbSize, List<Map<String, String>> commandStats) {}

}