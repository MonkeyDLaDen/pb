package org.dromara.system.domain.vo;

import lombok.Data;

import java.util.List;

/**
 * 鐢ㄦ埛淇℃伅
 *
 * @author Michelle.Chung
 */
@Data
public class SysUserInfoVo {

    /**
     * 鐢ㄦ埛淇℃伅
     */
    private SysUserVo user;

    /**
     * 瑙掕壊ID鍒楄〃
     */
    private List<Long> roleIds;

    /**
     * 瑙掕壊鍒楄〃
     */
    private List<SysRoleVo> roles;

    /**
     * 宀椾綅ID鍒楄〃
     */
    private List<Long> postIds;

    /**
     * 宀椾綅鍒楄〃
     */
    private List<SysPostVo> posts;

}
