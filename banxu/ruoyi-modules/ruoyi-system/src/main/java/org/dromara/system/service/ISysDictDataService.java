package org.dromara.system.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.bo.SysDictDataBo;
import org.dromara.system.domain.vo.SysDictDataVo;

import java.util.List;

/**
 * 瀛楀吀 涓氬姟灞?
 *
 * @author Lion Li
 */
public interface ISysDictDataService {

    /**
     * 鍒嗛〉鏌ヨ瀛楀吀鏁版嵁鍒楄〃
     *
     * @param dictData  鏌ヨ鏉′欢
     * @param pageQuery 鍒嗛〉鍙傛暟
     * @return 瀛楀吀鏁版嵁鍒嗛〉鍒楄〃
     */
    TableDataInfo<SysDictDataVo> selectPageDictDataList(SysDictDataBo dictData, PageQuery pageQuery);

    /**
     * 鏍规嵁鏉′欢鍒嗛〉鏌ヨ瀛楀吀鏁版嵁
     *
     * @param dictData 瀛楀吀鏁版嵁淇℃伅
     * @return 瀛楀吀鏁版嵁闆嗗悎淇℃伅
     */
    List<SysDictDataVo> selectDictDataList(SysDictDataBo dictData);

    /**
     * 鏍规嵁瀛楀吀绫诲瀷鍜屽瓧鍏搁敭鍊兼煡璇㈠瓧鍏告暟鎹俊鎭?
     *
     * @param dictType  瀛楀吀绫诲瀷
     * @param dictValue 瀛楀吀閿€?
     * @return 瀛楀吀鏍囩
     */
    String selectDictLabel(String dictType, String dictValue);

    /**
     * 鏍规嵁瀛楀吀鏁版嵁ID鏌ヨ淇℃伅
     *
     * @param dictCode 瀛楀吀鏁版嵁ID
     * @return 瀛楀吀鏁版嵁
     */
    SysDictDataVo selectDictDataById(Long dictCode);

    /**
     * 鎵归噺鍒犻櫎瀛楀吀鏁版嵁淇℃伅
     *
     * @param dictCodes 闇€瑕佸垹闄ょ殑瀛楀吀鏁版嵁ID
     */
    void deleteDictDataByIds(List<Long> dictCodes);

    /**
     * 鏂板淇濆瓨瀛楀吀鏁版嵁淇℃伅
     *
     * @param bo 瀛楀吀鏁版嵁淇℃伅
     * @return 缁撴灉
     */
    List<SysDictDataVo> insertDictData(SysDictDataBo bo);

    /**
     * 淇敼淇濆瓨瀛楀吀鏁版嵁淇℃伅
     *
     * @param bo 瀛楀吀鏁版嵁淇℃伅
     * @return 缁撴灉
     */
    List<SysDictDataVo> updateDictData(SysDictDataBo bo);

    /**
     * 鏍￠獙瀛楀吀閿€兼槸鍚﹀敮涓€
     *
     * @param dict 瀛楀吀鏁版嵁
     * @return 缁撴灉
     */
    boolean checkDictDataUnique(SysDictDataBo dict);

}
