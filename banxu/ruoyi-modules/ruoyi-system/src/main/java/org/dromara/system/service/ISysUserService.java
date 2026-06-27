package org.dromara.system.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.bo.SysUserBo;
import org.dromara.system.domain.vo.SysUserExportVo;
import org.dromara.system.domain.vo.SysUserVo;

import java.util.List;

/**
 * 鐢ㄦ埛 涓氬姟灞?
 *
 * @author Lion Li
 */
public interface ISysUserService {


    /**
     * 鏍规嵁鏉′欢鍒嗛〉鏌ヨ鐢ㄦ埛鍒楄〃
     *
     * @param user      鐢ㄦ埛淇℃伅
     * @param pageQuery 鍙戝憿涔?
     * @return 鐢ㄦ埛淇℃伅
     */
    TableDataInfo<SysUserVo> selectPageUserList(SysUserBo user, PageQuery pageQuery);

    /**
     * 瀵煎嚭鐢ㄦ埛鍒楄〃
     *
     * @param user 鐢ㄦ埛淇℃伅
     * @return 鐢ㄦ埛淇℃伅闆嗗悎淇℃伅
     */
    List<SysUserExportVo> selectUserExportList(SysUserBo user);

    /**
     * 鏍规嵁鏉′欢鍒嗛〉鏌ヨ宸插垎閰嶇敤鎴疯鑹插垪琛?
     *
     * @param user      鐢ㄦ埛淇℃伅
     * @param pageQuery 鍒嗛〉
     * @return 鐢ㄦ埛淇℃伅闆嗗悎淇℃伅
     */
    TableDataInfo<SysUserVo> selectAllocatedList(SysUserBo user, PageQuery pageQuery);

    /**
     * 鏍规嵁鏉′欢鍒嗛〉鏌ヨ鏈垎閰嶇敤鎴疯鑹插垪琛?
     *
     * @param user      鐢ㄦ埛淇℃伅
     * @param pageQuery 鍒嗛〉
     * @return 鐢ㄦ埛淇℃伅闆嗗悎淇℃伅
     */
    TableDataInfo<SysUserVo> selectUnallocatedList(SysUserBo user, PageQuery pageQuery);

    /**
     * 閫氳繃鐢ㄦ埛鍚嶆煡璇㈢敤鎴?
     *
     * @param userName 鐢ㄦ埛鍚?
     * @return 鐢ㄦ埛瀵硅薄淇℃伅
     */
    SysUserVo selectUserByUserName(String userName);

    /**
     * 閫氳繃鎵嬫満鍙锋煡璇㈢敤鎴?
     *
     * @param phonenumber 鎵嬫満鍙?
     * @return 鐢ㄦ埛瀵硅薄淇℃伅
     */
    SysUserVo selectUserByPhonenumber(String phonenumber);

    /**
     * 閫氳繃鐢ㄦ埛ID鏌ヨ鐢ㄦ埛
     *
     * @param userId 鐢ㄦ埛ID
     * @return 鐢ㄦ埛瀵硅薄淇℃伅
     */
    SysUserVo selectUserById(Long userId);

    /**
     * 閫氳繃鐢ㄦ埛ID涓叉煡璇㈢敤鎴?
     *
     * @param userIds 鐢ㄦ埛ID涓?
     * @param deptId  閮ㄩ棬id
     * @return 鐢ㄦ埛鍒楄〃淇℃伅
     */
    List<SysUserVo> selectUserByIds(List<Long> userIds, Long deptId);

    /**
     * 鏍规嵁鐢ㄦ埛ID鏌ヨ鐢ㄦ埛鎵€灞炶鑹茬粍
     *
     * @param userId 鐢ㄦ埛ID
     * @return 缁撴灉
     */
    String selectUserRoleGroup(Long userId);

    /**
     * 鏍规嵁鐢ㄦ埛ID鏌ヨ鐢ㄦ埛鎵€灞炲矖浣嶇粍
     *
     * @param userId 鐢ㄦ埛ID
     * @return 缁撴灉
     */
    String selectUserPostGroup(Long userId);

    /**
     * 鏍￠獙鐢ㄦ埛璐﹀彿鏄惁鍞竴
     *
     * @param user 鐢ㄦ埛淇℃伅
     * @return 缁撴灉
     */
    boolean checkUserNameUnique(SysUserBo user);

    /**
     * 鏍￠獙鎵嬫満鍙风爜鏄惁鍞竴
     *
     * @param user 鐢ㄦ埛淇℃伅
     * @return 缁撴灉
     */
    boolean checkPhoneUnique(SysUserBo user);

    /**
     * 鏍￠獙email鏄惁鍞竴
     *
     * @param user 鐢ㄦ埛淇℃伅
     * @return 缁撴灉
     */
    boolean checkEmailUnique(SysUserBo user);

    /**
     * 鏍￠獙鐢ㄦ埛鏄惁鍏佽鎿嶄綔
     *
     * @param userId 鐢ㄦ埛ID
     */
    void checkUserAllowed(Long userId);

    /**
     * 鏍￠獙鐢ㄦ埛鏄惁鏈夋暟鎹潈闄?
     *
     * @param userId 鐢ㄦ埛id
     */
    void checkUserDataScope(Long userId);

    /**
     * 鏂板鐢ㄦ埛淇℃伅
     *
     * @param user 鐢ㄦ埛淇℃伅
     * @return 缁撴灉
     */
    int insertUser(SysUserBo user);

    /**
     * 娉ㄥ唽鐢ㄦ埛淇℃伅
     *
     * @param user 鐢ㄦ埛淇℃伅
     * @return 缁撴灉
     */
    boolean registerUser(SysUserBo user, String tenantId);

    /**
     * 淇敼鐢ㄦ埛淇℃伅
     *
     * @param user 鐢ㄦ埛淇℃伅
     * @return 缁撴灉
     */
    int updateUser(SysUserBo user);

    /**
     * 鐢ㄦ埛鎺堟潈瑙掕壊
     *
     * @param userId  鐢ㄦ埛ID
     * @param roleIds 瑙掕壊缁?
     */
    void insertUserAuth(Long userId, Long[] roleIds);

    /**
     * 淇敼鐢ㄦ埛鐘舵€?
     *
     * @param userId 鐢ㄦ埛ID
     * @param status 璐﹀彿鐘舵€?
     * @return 缁撴灉
     */
    int updateUserStatus(Long userId, String status);

    /**
     * 淇敼鐢ㄦ埛鍩烘湰淇℃伅
     *
     * @param user 鐢ㄦ埛淇℃伅
     * @return 缁撴灉
     */
    int updateUserProfile(SysUserBo user);

    /**
     * 淇敼鐢ㄦ埛澶村儚
     *
     * @param userId 鐢ㄦ埛ID
     * @param avatar 澶村儚鍦板潃
     * @return 缁撴灉
     */
    boolean updateUserAvatar(Long userId, Long avatar);

    /**
     * 閲嶇疆鐢ㄦ埛瀵嗙爜
     *
     * @param userId   鐢ㄦ埛ID
     * @param password 瀵嗙爜
     * @return 缁撴灉
     */
    int resetUserPwd(Long userId, String password);

    /**
     * 閫氳繃鐢ㄦ埛ID鍒犻櫎鐢ㄦ埛
     *
     * @param userId 鐢ㄦ埛ID
     * @return 缁撴灉
     */
    int deleteUserById(Long userId);

    /**
     * 鎵归噺鍒犻櫎鐢ㄦ埛淇℃伅
     *
     * @param userIds 闇€瑕佸垹闄ょ殑鐢ㄦ埛ID
     * @return 缁撴灉
     */
    int deleteUserByIds(Long[] userIds);

    /**
     * 閫氳繃閮ㄩ棬id鏌ヨ褰撳墠閮ㄩ棬鎵€鏈夌敤鎴?
     *
     * @param deptId 閮ㄩ棬id
     * @return 缁撴灉
     */
    List<SysUserVo> selectUserListByDept(Long deptId);
}
