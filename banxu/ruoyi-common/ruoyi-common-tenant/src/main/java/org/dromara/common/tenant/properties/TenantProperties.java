package org.dromara.common.tenant.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;

/**
 * 绉熸埛 閰嶇疆灞炴€?
 *
 * @author Lion Li
 */
@Data
@ConfigurationProperties(prefix = "tenant")
public class TenantProperties {

    /**
     * 鏄惁鍚敤
     */
    private Boolean enable;

    /**
     * 鎺掗櫎琛?
     */
    private List<String> excludes;

}
