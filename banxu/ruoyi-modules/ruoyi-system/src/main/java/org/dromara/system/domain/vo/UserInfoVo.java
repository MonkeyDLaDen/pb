package org.dromara.system.domain.vo;

import lombok.Data;

import java.util.Set;

/**
 * 鐧诲綍鐢ㄦ埛淇℃伅
 *
 * @author Michelle.Chung
 */
@Data
public class UserInfoVo {

    /**
     * 鐢ㄦ埛鍩烘湰淇℃伅
     */
    private SysUserVo user;

    /**
     * 鑿滃崟鏉冮檺
     */
    private Set<String> permissions;

    /**
     * 瑙掕壊鏉冮檺
     */
    private Set<String> roles;

}
