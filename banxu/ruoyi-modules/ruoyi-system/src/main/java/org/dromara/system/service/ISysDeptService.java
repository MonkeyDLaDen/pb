package org.dromara.system.service;

import cn.hutool.core.lang.tree.Tree;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.bo.SysDeptBo;
import org.dromara.system.domain.vo.SysDeptVo;

import java.util.List;

/**
 * 閮ㄩ棬绠＄悊 鏈嶅姟灞?
 *
 * @author Lion Li
 */
public interface ISysDeptService {

    /**
     * 鍒嗛〉鏌ヨ閮ㄩ棬绠＄悊鏁版嵁
     *
     * @param dept      閮ㄩ棬淇℃伅
     * @param pageQuery 鍒嗛〉瀵硅薄
     * @return 閮ㄩ棬淇℃伅闆嗗悎
     */
    TableDataInfo<SysDeptVo> selectPageDeptList(SysDeptBo dept, PageQuery pageQuery);

    /**
     * 鏌ヨ閮ㄩ棬绠＄悊鏁版嵁
     *
     * @param dept 閮ㄩ棬淇℃伅
     * @return 閮ㄩ棬淇℃伅闆嗗悎
     */
    List<SysDeptVo> selectDeptList(SysDeptBo dept);

    /**
     * 鏌ヨ閮ㄩ棬鏍戠粨鏋勪俊鎭?
     *
     * @param dept 閮ㄩ棬淇℃伅
     * @return 閮ㄩ棬鏍戜俊鎭泦鍚?
     */
    List<Tree<Long>> selectDeptTreeList(SysDeptBo dept);

    /**
     * 鏋勫缓鍓嶇鎵€闇€瑕佷笅鎷夋爲缁撴瀯
     *
     * @param depts 閮ㄩ棬鍒楄〃
     * @return 涓嬫媺鏍戠粨鏋勫垪琛?
     */
    List<Tree<Long>> buildDeptTreeSelect(List<SysDeptVo> depts);

    /**
     * 鏍规嵁瑙掕壊ID鏌ヨ閮ㄩ棬鏍戜俊鎭?
     *
     * @param roleId 瑙掕壊ID
     * @return 閫変腑閮ㄩ棬鍒楄〃
     */
    List<Long> selectDeptListByRoleId(Long roleId);

    /**
     * 鏍规嵁閮ㄩ棬ID鏌ヨ淇℃伅
     *
     * @param deptId 閮ㄩ棬ID
     * @return 閮ㄩ棬淇℃伅
     */
    SysDeptVo selectDeptById(Long deptId);

    /**
     * 閫氳繃閮ㄩ棬ID涓叉煡璇㈤儴闂?
     *
     * @param deptIds 閮ㄩ棬id涓?
     * @return 閮ㄩ棬鍒楄〃淇℃伅
     */
    List<SysDeptVo> selectDeptByIds(List<Long> deptIds);

    /**
     * 鏍规嵁ID鏌ヨ鎵€鏈夊瓙閮ㄩ棬鏁帮紙姝ｅ父鐘舵€侊級
     *
     * @param deptId 閮ㄩ棬ID
     * @return 瀛愰儴闂ㄦ暟
     */
    long selectNormalChildrenDeptById(Long deptId);

    /**
     * 鏄惁瀛樺湪閮ㄩ棬瀛愯妭鐐?
     *
     * @param deptId 閮ㄩ棬ID
     * @return 缁撴灉
     */
    boolean hasChildByDeptId(Long deptId);

    /**
     * 鏌ヨ閮ㄩ棬鏄惁瀛樺湪鐢ㄦ埛
     *
     * @param deptId 閮ㄩ棬ID
     * @return 缁撴灉 true 瀛樺湪 false 涓嶅瓨鍦?
     */
    boolean checkDeptExistUser(Long deptId);

    /**
     * 鏍￠獙閮ㄩ棬鍚嶇О鏄惁鍞竴
     *
     * @param dept 閮ㄩ棬淇℃伅
     * @return 缁撴灉
     */
    boolean checkDeptNameUnique(SysDeptBo dept);

    /**
     * 鏍￠獙閮ㄩ棬鏄惁鏈夋暟鎹潈闄?
     *
     * @param deptId 閮ㄩ棬id
     */
    void checkDeptDataScope(Long deptId);

    /**
     * 鏂板淇濆瓨閮ㄩ棬淇℃伅
     *
     * @param bo 閮ㄩ棬淇℃伅
     * @return 缁撴灉
     */
    int insertDept(SysDeptBo bo);

    /**
     * 淇敼淇濆瓨閮ㄩ棬淇℃伅
     *
     * @param bo 閮ㄩ棬淇℃伅
     * @return 缁撴灉
     */
    int updateDept(SysDeptBo bo);

    /**
     * 鍒犻櫎閮ㄩ棬绠＄悊淇℃伅
     *
     * @param deptId 閮ㄩ棬ID
     * @return 缁撴灉
     */
    int deleteDeptById(Long deptId);
}
