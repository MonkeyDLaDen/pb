package org.dromara.system.domain;

import org.dromara.common.core.utils.StringUtils;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 缂撳瓨淇℃伅
 *
 * @author Lion Li
 */
@Data
@NoArgsConstructor
public class SysCache {

    /**
     * 缂撳瓨鍚嶇О
     */
    private String cacheName = "";

    /**
     * 缂撳瓨閿悕
     */
    private String cacheKey = "";

    /**
     * 缂撳瓨鍐呭
     */
    private String cacheValue = "";

    /**
     * 澶囨敞
     */
    private String remark = "";

    public SysCache(String cacheName, String remark) {
        this.cacheName = cacheName;
        this.remark = remark;
    }

    public SysCache(String cacheName, String cacheKey, String cacheValue) {
        this.cacheName = StringUtils.replace(cacheName, ":", "");
        this.cacheKey = StringUtils.replace(cacheKey, cacheName, "");
        this.cacheValue = cacheValue;
    }

}
