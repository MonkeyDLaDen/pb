package org.dromara.common.cache.config;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import org.dromara.common.cache.manager.PlusSpringCacheManager;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;

import java.util.concurrent.TimeUnit;

/**
 * Local cache configuration.
 */
@AutoConfiguration
@EnableCaching
public class CacheConfig {

    @Bean
    public Cache<Object, Object> caffeine() {
        return Caffeine.newBuilder()
            .expireAfterWrite(30, TimeUnit.SECONDS)
            .initialCapacity(100)
            .maximumSize(1000)
            .build();
    }

    @Bean
    public CacheManager cacheManager() {
        return new PlusSpringCacheManager();
    }

}