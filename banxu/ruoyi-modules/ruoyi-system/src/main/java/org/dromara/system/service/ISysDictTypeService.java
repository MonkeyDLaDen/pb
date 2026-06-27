package org.dromara.system.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.bo.SysDictTypeBo;
import org.dromara.system.domain.vo.SysDictDataVo;
import org.dromara.system.domain.vo.SysDictTypeVo;

import java.util.List;

/**
 * 瀛楀吀 涓氬姟灞?
 *
 * @author Lion Li
 */
public interface ISysDictTypeService {

    /**
     * 鍒嗛〉鏌ヨ瀛楀吀绫诲瀷鍒楄〃
     *
     * @param dictType  鏌ヨ鏉′欢
     * @param pageQuery 鍒嗛〉鍙傛暟
     * @return 瀛楀吀绫诲瀷鍒嗛〉鍒楄〃
     */
    TableDataInfo<SysDictTypeVo> selectPageDictTypeList(SysDictTypeBo dictType, PageQuery pageQuery);

    /**
     * 鏍规嵁鏉′欢鍒嗛〉鏌ヨ瀛楀吀绫诲瀷
     *
     * @param dictType 瀛楀吀绫诲瀷淇℃伅
     * @return 瀛楀吀绫诲瀷闆嗗悎淇℃伅
     */
    List<SysDictTypeVo> selectDictTypeList(SysDictTypeBo dictType);

    /**
     * 鏍规嵁鎵€鏈夊瓧鍏哥被鍨?
     *
     * @return 瀛楀吀绫诲瀷闆嗗悎淇℃伅
     */
    List<SysDictTypeVo> selectDictTypeAll();

    /**
     * 鏍规嵁瀛楀吀绫诲瀷鏌ヨ瀛楀吀鏁版嵁
     *
     * @param dictType 瀛楀吀绫诲瀷
     * @return 瀛楀吀鏁版嵁闆嗗悎淇℃伅
     */
    List<SysDictDataVo> selectDictDataByType(String dictType);

    /**
     * 鏍规嵁瀛楀吀绫诲瀷ID鏌ヨ淇℃伅
     *
     * @param dictId 瀛楀吀绫诲瀷ID
     * @return 瀛楀吀绫诲瀷
     */
    SysDictTypeVo selectDictTypeById(Long dictId);

    /**
     * 鏍规嵁瀛楀吀绫诲瀷鏌ヨ淇℃伅
     *
     * @param dictType 瀛楀吀绫诲瀷
     * @return 瀛楀吀绫诲瀷
     */
    SysDictTypeVo selectDictTypeByType(String dictType);

    /**
     * 鎵归噺鍒犻櫎瀛楀吀淇℃伅
     *
     * @param dictIds 闇€瑕佸垹闄ょ殑瀛楀吀ID
     */
    void deleteDictTypeByIds(List<Long> dictIds);

    /**
     * 閲嶇疆瀛楀吀缂撳瓨鏁版嵁
     */
    void resetDictCache();

    /**
     * 鏂板淇濆瓨瀛楀吀绫诲瀷淇℃伅
     *
     * @param bo 瀛楀吀绫诲瀷淇℃伅
     * @return 缁撴灉
     */
    List<SysDictDataVo> insertDictType(SysDictTypeBo bo);

    /**
     * 淇敼淇濆瓨瀛楀吀绫诲瀷淇℃伅
     *
     * @param bo 瀛楀吀绫诲瀷淇℃伅
     * @return 缁撴灉
     */
    List<SysDictDataVo> updateDictType(SysDictTypeBo bo);

    /**
     * 鏍￠獙瀛楀吀绫诲瀷绉版槸鍚﹀敮涓€
     *
     * @param dictType 瀛楀吀绫诲瀷
     * @return 缁撴灉
     */
    boolean checkDictTypeUnique(SysDictTypeBo dictType);
}
