package org.dromara.common.cache.manager;

import com.github.benmanes.caffeine.cache.Caffeine;
import org.springframework.boot.convert.DurationStyle;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.cache.support.SimpleValueWrapper;
import org.springframework.cache.transaction.TransactionAwareCacheDecorator;
import org.springframework.lang.Nullable;
import org.springframework.util.StringUtils;

import java.util.Collection;
import java.util.Collections;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class PlusSpringCacheManager implements CacheManager {

    private boolean dynamic = true;
    private boolean transactionAware = true;
    private final ConcurrentMap<String, Cache> instanceMap = new ConcurrentHashMap<>();

    public void setTransactionAware(boolean transactionAware) {
        this.transactionAware = transactionAware;
    }

    public void setCacheNames(Collection<String> names) {
        if (names != null) {
            for (String name : names) {
                getCache(name);
            }
            dynamic = false;
        } else {
            dynamic = true;
        }
    }

    @Override
    @Nullable
    public Cache getCache(String name) {
        String[] array = StringUtils.delimitedListToStringArray(name, "#");
        String cacheName = array[0];
        Cache cache = instanceMap.get(cacheName);
        if (cache != null) {
            return cache;
        }
        if (!dynamic) {
            return null;
        }

        Caffeine<Object, Object> builder = Caffeine.newBuilder();
        if (array.length > 1 && StringUtils.hasText(array[1])) {
            builder.expireAfterWrite(DurationStyle.detectAndParse(array[1]));
        }
        if (array.length > 2 && StringUtils.hasText(array[2])) {
            builder.expireAfterAccess(DurationStyle.detectAndParse(array[2]));
        }
        if (array.length > 3 && StringUtils.hasText(array[3])) {
            builder.maximumSize(Long.parseLong(array[3]));
        }

        cache = new LocalCaffeineCache(cacheName, builder.build());
        if (transactionAware) {
            cache = new TransactionAwareCacheDecorator(cache);
        }
        Cache oldCache = instanceMap.putIfAbsent(cacheName, cache);
        return oldCache != null ? oldCache : cache;
    }

    @Override
    public Collection<String> getCacheNames() {
        return Collections.unmodifiableSet(instanceMap.keySet());
    }

    static class LocalCaffeineCache implements Cache {
        private final String name;
        private final com.github.benmanes.caffeine.cache.Cache<Object, Object> nativeCache;

        LocalCaffeineCache(String name, com.github.benmanes.caffeine.cache.Cache<Object, Object> nativeCache) {
            this.name = name;
            this.nativeCache = nativeCache;
        }

        @Override
        public String getName() {
            return name;
        }

        @Override
        public Object getNativeCache() {
            return nativeCache;
        }

        @Override
        @Nullable
        public ValueWrapper get(Object key) {
            Object value = nativeCache.getIfPresent(key);
            return value != null ? new SimpleValueWrapper(value) : null;
        }

        @Override
        @Nullable
        @SuppressWarnings("unchecked")
        public <T> T get(Object key, @Nullable Class<T> type) {
            Object value = nativeCache.getIfPresent(key);
            if (value == null) {
                return null;
            }
            if (type != null && !type.isInstance(value)) {
                throw new IllegalStateException("Cached value is not of required type " + type.getName());
            }
            return (T) value;
        }

        @Override
        @SuppressWarnings("unchecked")
        public <T> T get(Object key, Callable<T> valueLoader) {
            return (T) nativeCache.get(key, k -> {
                try {
                    return valueLoader.call();
                } catch (Exception ex) {
                    throw new ValueRetrievalException(key, valueLoader, ex);
                }
            });
        }

        @Override
        public void put(Object key, @Nullable Object value) {
            if (value == null) {
                nativeCache.invalidate(key);
            } else {
                nativeCache.put(key, value);
            }
        }

        @Override
        @Nullable
        public ValueWrapper putIfAbsent(Object key, @Nullable Object value) {
            Object oldValue = nativeCache.asMap().putIfAbsent(key, value);
            return oldValue != null ? new SimpleValueWrapper(oldValue) : null;
        }

        @Override
        public void evict(Object key) {
            nativeCache.invalidate(key);
        }

        @Override
        public boolean evictIfPresent(Object key) {
            boolean exists = nativeCache.asMap().containsKey(key);
            nativeCache.invalidate(key);
            return exists;
        }

        @Override
        public void clear() {
            nativeCache.invalidateAll();
        }

        @Override
        public boolean invalidate() {
            boolean hasEntries = !nativeCache.asMap().isEmpty();
            nativeCache.invalidateAll();
            return hasEntries;
        }
    }
}
