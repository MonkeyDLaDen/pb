package org.dromara.system.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.bo.SysPostBo;
import org.dromara.system.domain.vo.SysPostVo;

import java.util.List;

/**
 * 宀椾綅淇℃伅 鏈嶅姟灞?
 *
 * @author Lion Li
 */
public interface ISysPostService {

    /**
     * 鍒嗛〉鏌ヨ宀椾綅鍒楄〃
     *
     * @param post      鏌ヨ鏉′欢
     * @param pageQuery 鍒嗛〉鍙傛暟
     * @return 宀椾綅鍒嗛〉鍒楄〃
     */
    TableDataInfo<SysPostVo> selectPagePostList(SysPostBo post, PageQuery pageQuery);

    /**
     * 鏌ヨ宀椾綅淇℃伅闆嗗悎
     *
     * @param post 宀椾綅淇℃伅
     * @return 宀椾綅鍒楄〃
     */
    List<SysPostVo> selectPostList(SysPostBo post);

    /**
     * 鏌ヨ鐢ㄦ埛鎵€灞炲矖浣嶇粍
     *
     * @param userId 鐢ㄦ埛ID
     * @return 宀椾綅ID
     */
    List<SysPostVo> selectPostsByUserId(Long userId);

    /**
     * 鏌ヨ鎵€鏈夊矖浣?
     *
     * @return 宀椾綅鍒楄〃
     */
    List<SysPostVo> selectPostAll();

    /**
     * 閫氳繃宀椾綅ID鏌ヨ宀椾綅淇℃伅
     *
     * @param postId 宀椾綅ID
     * @return 瑙掕壊瀵硅薄淇℃伅
     */
    SysPostVo selectPostById(Long postId);

    /**
     * 鏍规嵁鐢ㄦ埛ID鑾峰彇宀椾綅閫夋嫨妗嗗垪琛?
     *
     * @param userId 鐢ㄦ埛ID
     * @return 閫変腑宀椾綅ID鍒楄〃
     */
    List<Long> selectPostListByUserId(Long userId);

    /**
     * 閫氳繃宀椾綅ID涓叉煡璇㈠矖浣?
     *
     * @param postIds 宀椾綅id涓?
     * @return 宀椾綅鍒楄〃淇℃伅
     */
    List<SysPostVo> selectPostByIds(List<Long> postIds);

    /**
     * 鏍￠獙宀椾綅鍚嶇О
     *
     * @param post 宀椾綅淇℃伅
     * @return 缁撴灉
     */
    boolean checkPostNameUnique(SysPostBo post);

    /**
     * 鏍￠獙宀椾綅缂栫爜
     *
     * @param post 宀椾綅淇℃伅
     * @return 缁撴灉
     */
    boolean checkPostCodeUnique(SysPostBo post);

    /**
     * 閫氳繃宀椾綅ID鏌ヨ宀椾綅浣跨敤鏁伴噺
     *
     * @param postId 宀椾綅ID
     * @return 缁撴灉
     */
    long countUserPostById(Long postId);

    /**
     * 閫氳繃閮ㄩ棬ID鏌ヨ宀椾綅浣跨敤鏁伴噺
     *
     * @param deptId 閮ㄩ棬id
     * @return 缁撴灉
     */
    long countPostByDeptId(Long deptId);

    /**
     * 鍒犻櫎宀椾綅淇℃伅
     *
     * @param postId 宀椾綅ID
     * @return 缁撴灉
     */
    int deletePostById(Long postId);

    /**
     * 鎵归噺鍒犻櫎宀椾綅淇℃伅
     *
     * @param postIds 闇€瑕佸垹闄ょ殑宀椾綅ID
     * @return 缁撴灉
     */
    int deletePostByIds(List<Long> postIds);

    /**
     * 鏂板淇濆瓨宀椾綅淇℃伅
     *
     * @param bo 宀椾綅淇℃伅
     * @return 缁撴灉
     */
    int insertPost(SysPostBo bo);

    /**
     * 淇敼淇濆瓨宀椾綅淇℃伅
     *
     * @param bo 宀椾綅淇℃伅
     * @return 缁撴灉
     */
    int updatePost(SysPostBo bo);
}
