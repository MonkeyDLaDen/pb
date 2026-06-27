package org.dromara.demo.controller;

import org.dromara.common.core.domain.R;
import org.dromara.common.ratelimiter.annotation.RateLimiter;
import org.dromara.common.ratelimiter.enums.LimitType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


/**
 * 娴嬭瘯鍒嗗竷寮忛檺娴佹牱渚?
 *
 * @author Lion Li
 */
@Slf4j
@RestController
@RequestMapping("/demo/rateLimiter")
public class CacheRateLimiterController {

    /**
     * 娴嬭瘯鍏ㄥ眬闄愭祦
     * 鍏ㄥ眬褰卞搷
     */
    @RateLimiter(count = 2, time = 10)
    @GetMapping("/test")
    public R<String> test(String value) {
        return R.ok("鎿嶄綔鎴愬姛", value);
    }

    /**
     * 娴嬭瘯璇锋眰IP闄愭祦
     * 鍚屼竴IP璇锋眰鍙楀奖鍝?
     */
    @RateLimiter(count = 2, time = 10, limitType = LimitType.IP)
    @GetMapping("/testip")
    public R<String> testip(String value) {
        return R.ok("鎿嶄綔鎴愬姛", value);
    }

    /**
     * 娴嬭瘯闆嗙兢瀹炰緥闄愭祦
     * 鍚姩涓や釜鍚庣鏈嶅姟浜掍笉褰卞搷
     */
    @RateLimiter(count = 2, time = 10, limitType = LimitType.CLUSTER)
    @GetMapping("/testcluster")
    public R<String> testcluster(String value) {
        return R.ok("鎿嶄綔鎴愬姛", value);
    }

    /**
     * 娴嬭瘯璇锋眰IP闄愭祦(key鍩轰簬鍙傛暟鑾峰彇)
     * 鍚屼竴IP璇锋眰鍙楀奖鍝?
     *
     * 绠€鍗曞彉閲忚幏鍙?#鍙橀噺 澶嶆潅琛ㄨ揪寮?#{#鍙橀噺 != 1 ? 1 : 0}
     */
    @RateLimiter(count = 2, time = 10, limitType = LimitType.IP, key = "#value")
    @GetMapping("/testObj")
    public R<String> testObj(String value) {
        return R.ok("鎿嶄綔鎴愬姛", value);
    }

}
