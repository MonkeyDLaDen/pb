package org.dromara.system.service;

import java.util.Set;

/**
 * 鐢ㄦ埛鏉冮檺澶勭悊
 *
 * @author Lion Li
 */
public interface ISysPermissionService {

    /**
     * 鑾峰彇瑙掕壊鏁版嵁鏉冮檺
     *
     * @param userId  鐢ㄦ埛id
     * @return 瑙掕壊鏉冮檺淇℃伅
     */
    Set<String> getRolePermission(Long userId);

    /**
     * 鑾峰彇鑿滃崟鏁版嵁鏉冮檺
     *
     * @param userId  鐢ㄦ埛id
     * @return 鑿滃崟鏉冮檺淇℃伅
     */
    Set<String> getMenuPermission(Long userId);

}
