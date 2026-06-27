package org.dromara.system.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.SysUserRole;
import org.dromara.system.domain.bo.SysRoleBo;
import org.dromara.system.domain.vo.SysRoleVo;

import java.util.List;
import java.util.Set;

/**
 * 瑙掕壊涓氬姟灞?
 *
 * @author Lion Li
 */
public interface ISysRoleService {

    /**
     * 鍒嗛〉鏌ヨ瑙掕壊鍒楄〃
     *
     * @param role      鏌ヨ鏉′欢
     * @param pageQuery 鍒嗛〉鍙傛暟
     * @return 瑙掕壊鍒嗛〉鍒楄〃
     */
    TableDataInfo<SysRoleVo> selectPageRoleList(SysRoleBo role, PageQuery pageQuery);

    /**
     * 鏍规嵁鏉′欢鏌ヨ瑙掕壊鏁版嵁
     *
     * @param role 瑙掕壊淇℃伅
     * @return 瑙掕壊鏁版嵁闆嗗悎淇℃伅
     */
    List<SysRoleVo> selectRoleList(SysRoleBo role);

    /**
     * 鏍规嵁鐢ㄦ埛ID鏌ヨ瑙掕壊鍒楄〃
     *
     * @param userId 鐢ㄦ埛ID
     * @return 瑙掕壊鍒楄〃
     */
    List<SysRoleVo> selectRolesByUserId(Long userId);

    /**
     * 鏍规嵁鐢ㄦ埛ID鏌ヨ瑙掕壊鍒楄〃(鍖呭惈琚巿鏉冪姸鎬?
     *
     * @param userId 鐢ㄦ埛ID
     * @return 瑙掕壊鍒楄〃
     */
    List<SysRoleVo> selectRolesAuthByUserId(Long userId);

    /**
     * 鏍规嵁鐢ㄦ埛ID鏌ヨ瑙掕壊鏉冮檺
     *
     * @param userId 鐢ㄦ埛ID
     * @return 鏉冮檺鍒楄〃
     */
    Set<String> selectRolePermissionByUserId(Long userId);

    /**
     * 鏌ヨ鎵€鏈夎鑹?
     *
     * @return 瑙掕壊鍒楄〃
     */
    List<SysRoleVo> selectRoleAll();

    /**
     * 鏍规嵁鐢ㄦ埛ID鑾峰彇瑙掕壊閫夋嫨妗嗗垪琛?
     *
     * @param userId 鐢ㄦ埛ID
     * @return 閫変腑瑙掕壊ID鍒楄〃
     */
    List<Long> selectRoleListByUserId(Long userId);

    /**
     * 閫氳繃瑙掕壊ID鏌ヨ瑙掕壊
     *
     * @param roleId 瑙掕壊ID
     * @return 瑙掕壊瀵硅薄淇℃伅
     */
    SysRoleVo selectRoleById(Long roleId);

    /**
     * 閫氳繃瑙掕壊ID涓叉煡璇㈣鑹?
     *
     * @param roleIds 瑙掕壊ID涓?
     * @return 瑙掕壊鍒楄〃淇℃伅
     */
    List<SysRoleVo> selectRoleByIds(List<Long> roleIds);

    /**
     * 鏍￠獙瑙掕壊鍚嶇О鏄惁鍞竴
     *
     * @param role 瑙掕壊淇℃伅
     * @return 缁撴灉
     */
    boolean checkRoleNameUnique(SysRoleBo role);

    /**
     * 鏍￠獙瑙掕壊鏉冮檺鏄惁鍞竴
     *
     * @param role 瑙掕壊淇℃伅
     * @return 缁撴灉
     */
    boolean checkRoleKeyUnique(SysRoleBo role);

    /**
     * 鏍￠獙瑙掕壊鏄惁鍏佽鎿嶄綔
     *
     * @param role 瑙掕壊淇℃伅
     */
    void checkRoleAllowed(SysRoleBo role);

    /**
     * 鏍￠獙瑙掕壊鏄惁鏈夋暟鎹潈闄?
     *
     * @param roleId 瑙掕壊id
     */
    void checkRoleDataScope(Long roleId);

    /**
     * 鏍￠獙瑙掕壊鏄惁鏈夋暟鎹潈闄?
     *
     * @param roleIds 瑙掕壊ID鍒楄〃锛堟敮鎸佷紶鍗曚釜ID锛?
     */
    void checkRoleDataScope(List<Long> roleIds);

    /**
     * 閫氳繃瑙掕壊ID鏌ヨ瑙掕壊浣跨敤鏁伴噺
     *
     * @param roleId 瑙掕壊ID
     * @return 缁撴灉
     */
    long countUserRoleByRoleId(Long roleId);

    /**
     * 鏂板淇濆瓨瑙掕壊淇℃伅
     *
     * @param bo 瑙掕壊淇℃伅
     * @return 缁撴灉
     */
    int insertRole(SysRoleBo bo);

    /**
     * 淇敼淇濆瓨瑙掕壊淇℃伅
     *
     * @param bo 瑙掕壊淇℃伅
     * @return 缁撴灉
     */
    int updateRole(SysRoleBo bo);

    /**
     * 淇敼瑙掕壊鐘舵€?
     *
     * @param roleId 瑙掕壊ID
     * @param status 瑙掕壊鐘舵€?
     * @return 缁撴灉
     */
    int updateRoleStatus(Long roleId, String status);

    /**
     * 淇敼鏁版嵁鏉冮檺淇℃伅
     *
     * @param bo 瑙掕壊淇℃伅
     * @return 缁撴灉
     */
    int authDataScope(SysRoleBo bo);

    /**
     * 閫氳繃瑙掕壊ID鍒犻櫎瑙掕壊
     *
     * @param roleId 瑙掕壊ID
     * @return 缁撴灉
     */
    int deleteRoleById(Long roleId);

    /**
     * 鎵归噺鍒犻櫎瑙掕壊淇℃伅
     *
     * @param roleIds 闇€瑕佸垹闄ょ殑瑙掕壊ID
     * @return 缁撴灉
     */
    int deleteRoleByIds(List<Long> roleIds);

    /**
     * 鍙栨秷鎺堟潈鐢ㄦ埛瑙掕壊
     *
     * @param userRole 鐢ㄦ埛鍜岃鑹插叧鑱斾俊鎭?
     * @return 缁撴灉
     */
    int deleteAuthUser(SysUserRole userRole);

    /**
     * 鎵归噺鍙栨秷鎺堟潈鐢ㄦ埛瑙掕壊
     *
     * @param roleId  瑙掕壊ID
     * @param userIds 闇€瑕佸彇娑堟巿鏉冪殑鐢ㄦ埛鏁版嵁ID
     * @return 缁撴灉
     */
    int deleteAuthUsers(Long roleId, Long[] userIds);

    /**
     * 鎵归噺閫夋嫨鎺堟潈鐢ㄦ埛瑙掕壊
     *
     * @param roleId  瑙掕壊ID
     * @param userIds 闇€瑕佸垹闄ょ殑鐢ㄦ埛鏁版嵁ID
     * @return 缁撴灉
     */
    int insertAuthUsers(Long roleId, Long[] userIds);

    /**
     * 鏍规嵁瑙掕壊ID娓呴櫎璇ヨ鑹插叧鑱旂殑鎵€鏈夊湪绾跨敤鎴风殑鐧诲綍鐘舵€侊紙韪㈠嚭鍦ㄧ嚎鐢ㄦ埛锛?
     *
     * <p>
     * 鍏堝垽鏂鑹叉槸鍚︾粦瀹氱敤鎴凤紝鑻ユ棤缁戝畾鍒欑洿鎺ヨ繑鍥?
     * 鐒跺悗閬嶅巻褰撳墠鎵€鏈夊湪绾縏oken锛屾煡鎵炬嫢鏈夎瑙掕壊鐨勭敤鎴峰苟寮哄埗鐧诲嚭
     * 娉ㄦ剰锛氬湪绾跨敤鎴烽噺杩囧ぇ鏃讹紝鎿嶄綔鍙兘瀵艰嚧 Redis 闃诲锛岄渶璋ㄦ厧璋冪敤
     * </p>
     *
     * @param roleId 瑙掕壊ID
     */
    void cleanOnlineUserByRole(Long roleId);

    /**
     * 鏍规嵁鐢ㄦ埛ID鍒楄〃娓呴櫎瀵瑰簲鍦ㄧ嚎鐢ㄦ埛鐨勭櫥褰曠姸鎬侊紙韪㈠嚭鎸囧畾鐢ㄦ埛锛?
     *
     * <p>
     * 閬嶅巻褰撳墠鎵€鏈夊湪绾縏oken锛屽尮閰嶇敤鎴稩D鍒楄〃涓殑鐢ㄦ埛锛屽己鍒剁櫥鍑?
     * 娉ㄦ剰锛氬湪绾跨敤鎴烽噺杩囧ぇ鏃讹紝鎿嶄綔鍙兘瀵艰嚧 Redis 闃诲锛岄渶璋ㄦ厧璋冪敤
     * </p>
     *
     * @param userIds 闇€瑕佹竻闄ょ殑鐢ㄦ埛ID鍒楄〃
     */
    void cleanOnlineUser(List<Long> userIds);

}
