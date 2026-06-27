package org.dromara.demo.controller;

import org.dromara.common.core.domain.R;
import org.dromara.common.cache.utils.CacheStoreUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Redis 鍙戝竷璁㈤槄 婕旂ず妗堜緥
 *
 * @author Lion Li
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/demo/cache/pubsub")
public class CachePubSubController {

    /**
     * 鍙戝竷娑堟伅
     *
     * @param key   閫氶亾Key
     * @param value 鍙戦€佸唴瀹?
     */
    @GetMapping("/pub")
    public R<Void> pub(String key, String value) {
        CacheStoreUtils.publish(key, value, consumer -> {
            System.out.println("鍙戝竷閫氶亾 => " + key + ", 鍙戦€佸€?=> " + value);
        });
        return R.ok("鎿嶄綔鎴愬姛");
    }

    /**
     * 璁㈤槄娑堟伅
     *
     * @param key 閫氶亾Key
     */
    @GetMapping("/sub")
    public R<Void> sub(String key) {
        CacheStoreUtils.subscribe(key, String.class, msg -> {
            System.out.println("璁㈤槄閫氶亾 => " + key + ", 鎺ユ敹鍊?=> " + msg);
        });
        return R.ok("鎿嶄綔鎴愬姛");
    }

}
