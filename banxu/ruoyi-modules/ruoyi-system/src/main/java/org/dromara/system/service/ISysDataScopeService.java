package org.dromara.system.service;

/**
 * 閫氱敤 鏁版嵁鏉冮檺 鏈嶅姟
 *
 * @author Lion Li
 */
public interface ISysDataScopeService {

    /**
     * 鑾峰彇瑙掕壊鑷畾涔夋潈闄?
     *
     * @param roleId 瑙掕壊id
     * @return 閮ㄩ棬id缁?
     */
    String getRoleCustom(Long roleId);

    /**
     * 鑾峰彇閮ㄩ棬鍙婁互涓嬫潈闄?
     *
     * @param deptId 閮ㄩ棬id
     * @return 閮ㄩ棬id缁?
     */
    String getDeptAndChild(Long deptId);

}
