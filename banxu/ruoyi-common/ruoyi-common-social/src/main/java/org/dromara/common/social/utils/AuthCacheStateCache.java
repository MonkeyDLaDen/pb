package org.dromara.common.social.utils;

import me.zhyd.oauth.cache.AuthStateCache;
import org.dromara.common.cache.utils.CacheStoreUtils;
import org.dromara.common.core.constant.GlobalConstants;

import java.time.Duration;

/**
 * OAuth state cache backed by local cache.
 */
public class AuthCacheStateCache implements AuthStateCache {

    @Override
    public void cache(String key, String value) {
        CacheStoreUtils.setCacheObject(GlobalConstants.SOCIAL_AUTH_CODE_KEY + key, value, Duration.ofMinutes(3));
    }

    @Override
    public void cache(String key, String value, long timeout) {
        CacheStoreUtils.setCacheObject(GlobalConstants.SOCIAL_AUTH_CODE_KEY + key, value, Duration.ofMillis(timeout));
    }

    @Override
    public String get(String key) {
        return CacheStoreUtils.getCacheObject(GlobalConstants.SOCIAL_AUTH_CODE_KEY + key);
    }

    @Override
    public boolean containsKey(String key) {
        return CacheStoreUtils.hasKey(GlobalConstants.SOCIAL_AUTH_CODE_KEY + key);
    }

}