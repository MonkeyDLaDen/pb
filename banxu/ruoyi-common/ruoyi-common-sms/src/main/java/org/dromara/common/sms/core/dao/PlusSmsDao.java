package org.dromara.common.sms.core.dao;

import org.dromara.common.core.constant.GlobalConstants;
import org.dromara.common.cache.utils.CacheStoreUtils;
import org.dromara.sms4j.api.dao.SmsDao;

import java.time.Duration;

/**
 * SmsDao缓存配置 (使用框架自带CacheStoreUtils实现 协议统一)
 * <p>主要用于短信重试和拦截的缓存
 *
 * @author Feng
 */
public class PlusSmsDao implements SmsDao {

    /**
     * 存储
     *
     * @param key       �?
     * @param value     �?
     * @param cacheTime 缓存时间（单位：�?
     */
    @Override
    public void set(String key, Object value, long cacheTime) {
        CacheStoreUtils.setCacheObject(GlobalConstants.GLOBAL_REDIS_KEY + key, value, Duration.ofSeconds(cacheTime));
    }

    /**
     * 存储
     *
     * @param key   �?
     * @param value �?
     */
    @Override
    public void set(String key, Object value) {
        CacheStoreUtils.setCacheObject(GlobalConstants.GLOBAL_REDIS_KEY + key, value, true);
    }

    /**
     * 读取
     *
     * @param key �?
     * @return �?
     */
    @Override
    public Object get(String key) {
        return CacheStoreUtils.getCacheObject(GlobalConstants.GLOBAL_REDIS_KEY + key);
    }

    /**
     * remove
     * <p> 根据key移除缓存
     *
     * @param key 缓存�?
     * @return 被删除的value
     * @author :Wind
     */
    @Override
    public Object remove(String key) {
        return CacheStoreUtils.deleteObject(GlobalConstants.GLOBAL_REDIS_KEY + key);
    }

    /**
     * 清空
     */
    @Override
    public void clean() {
        CacheStoreUtils.deleteKeys(GlobalConstants.GLOBAL_REDIS_KEY + "sms:*");
    }

}
