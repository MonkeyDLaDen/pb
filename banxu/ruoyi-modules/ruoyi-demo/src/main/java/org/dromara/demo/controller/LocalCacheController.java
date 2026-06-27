package org.dromara.demo.controller;

import cn.hutool.core.thread.ThreadUtil;
import org.dromara.common.core.constant.CacheNames;
import org.dromara.common.core.domain.R;
import org.dromara.common.cache.utils.CacheStoreUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Duration;

/**
 * spring-cache 婕旂ず妗堜緥
 *
 * @author Lion Li
 */
// 绫荤骇鍒?缂撳瓨缁熶竴閰嶇疆
//@CacheConfig(cacheNames = CacheNames.DEMO_CACHE)
@RequiredArgsConstructor
@RestController
@RequestMapping("/demo/cache")
public class LocalCacheController {

    /**
     * 娴嬭瘯 @Cacheable
     * <p>
     * 琛ㄧず杩欎釜鏂规硶鏈変簡缂撳瓨鐨勫姛鑳?鏂规硶鐨勮繑鍥炲€间細琚紦瀛樹笅鏉?
     * 涓嬩竴娆¤皟鐢ㄨ鏂规硶鍓?浼氬幓妫€鏌ユ槸鍚︾紦瀛樹腑宸茬粡鏈夊€?
     * 濡傛灉鏈夊氨鐩存帴杩斿洖,涓嶈皟鐢ㄦ柟娉?
     * 濡傛灉娌℃湁,灏辫皟鐢ㄦ柟娉?鐒跺悗鎶婄粨鏋滅紦瀛樿捣鏉?
     * 杩欎釜娉ㄨВ銆屼竴鑸敤鍦ㄦ煡璇㈡柟娉曚笂銆?
     * <p>
     * 閲嶇偣璇存槑: 缂撳瓨娉ㄨВ涓ヨ皑涓庡叾浠栫瓫閫夋暟鎹姛鑳戒竴璧蜂娇鐢?
     * 渚嬪: 鏁版嵁鏉冮檺娉ㄨВ 浼氶€犳垚 缂撳瓨鍑荤┛ 涓?鏁版嵁涓嶄竴鑷撮棶棰?
     * <p>
     * cacheNames 鍛藉悕瑙勫垯 鏌ョ湅 {@link CacheNames} 娉ㄩ噴 鏀寔澶氬弬鏁?
     */
    @Cacheable(cacheNames = "demo:cache#60s#10m#20#1", key = "#key", condition = "#key != null")
    @GetMapping("/test1")
    public R<String> test1(String key, String value) {
        return R.ok("鎿嶄綔鎴愬姛", value);
    }

    /**
     * 娴嬭瘯 @CachePut
     * <p>
     * 鍔犱簡@CachePut娉ㄨВ鐨勬柟娉?浼氭妸鏂规硶鐨勮繑鍥炲€紁ut鍒扮紦瀛橀噷闈㈢紦瀛樿捣鏉?渚涘叾瀹冨湴鏂逛娇鐢?
     * 瀹冦€岄€氬父鐢ㄥ湪鏂板鎴栬€呭疄鏃舵洿鏂版柟娉曚笂銆?
     * <p>
     * cacheNames 鍛藉悕瑙勫垯 鏌ョ湅 {@link CacheNames} 娉ㄩ噴 鏀寔澶氬弬鏁?
     */
    @CachePut(cacheNames = CacheNames.DEMO_CACHE, key = "#key", condition = "#key != null")
    @GetMapping("/test2")
    public R<String> test2(String key, String value) {
        return R.ok("鎿嶄綔鎴愬姛", value);
    }

    /**
     * 娴嬭瘯 @CacheEvict
     * <p>
     * 浣跨敤浜咰acheEvict娉ㄨВ鐨勬柟娉?浼氭竻绌烘寚瀹氱紦瀛?
     * 銆屼竴鑸敤鍦ㄥ垹闄ょ殑鏂规硶涓娿€?
     * <p>
     * cacheNames 鍛藉悕瑙勫垯 鏌ョ湅 {@link CacheNames} 娉ㄩ噴 鏀寔澶氬弬鏁?
     */
    @CacheEvict(cacheNames = CacheNames.DEMO_CACHE, key = "#key", condition = "#key != null")
    @GetMapping("/test3")
    public R<String> test3(String key, String value) {
        return R.ok("鎿嶄綔鎴愬姛", value);
    }

    /**
     * 娴嬭瘯璁剧疆杩囨湡鏃堕棿
     * 鎵嬪姩璁剧疆杩囨湡鏃堕棿10绉?
     * 11绉掑悗鑾峰彇 鍒ゆ柇鏄惁鐩哥瓑
     */
    @GetMapping("/test6")
    public R<Boolean> test6(String key, String value) {
        CacheStoreUtils.setCacheObject(key, value);
        boolean flag = CacheStoreUtils.expire(key, Duration.ofSeconds(10));
        System.out.println("***********" + flag);
        ThreadUtil.sleep(11 * 1000);
        Object obj = CacheStoreUtils.getCacheObject(key);
        return R.ok(value.equals(obj));
    }

}
