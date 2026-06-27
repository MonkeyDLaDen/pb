package org.dromara.common.idempotent.config;

import org.dromara.common.cache.config.CacheConfig;
import org.dromara.common.idempotent.aspectj.RepeatSubmitAspect;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;

/**
 * Idempotent configuration.
 */
@AutoConfiguration(after = CacheConfig.class)
public class IdempotentConfig {

    @Bean
    public RepeatSubmitAspect repeatSubmitAspect() {
        return new RepeatSubmitAspect();
    }

}