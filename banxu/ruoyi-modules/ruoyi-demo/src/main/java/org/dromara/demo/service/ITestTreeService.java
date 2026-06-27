package org.dromara.demo.service;

import org.dromara.demo.domain.bo.TestTreeBo;
import org.dromara.demo.domain.vo.TestTreeVo;

import java.util.Collection;
import java.util.List;

/**
 * 娴嬭瘯鏍戣〃Service鎺ュ彛
 *
 * @author Lion Li
 * @date 2021-07-26
 */
public interface ITestTreeService {
    /**
     * 鏌ヨ鍗曚釜
     *
     * @return
     */
    TestTreeVo queryById(Long id);

    /**
     * 鏌ヨ鍒楄〃
     */
    List<TestTreeVo> queryList(TestTreeBo bo);

    /**
     * 鏍规嵁鏂板涓氬姟瀵硅薄鎻掑叆娴嬭瘯鏍戣〃
     *
     * @param bo 娴嬭瘯鏍戣〃鏂板涓氬姟瀵硅薄
     * @return
     */
    Boolean insertByBo(TestTreeBo bo);

    /**
     * 鏍规嵁缂栬緫涓氬姟瀵硅薄淇敼娴嬭瘯鏍戣〃
     *
     * @param bo 娴嬭瘯鏍戣〃缂栬緫涓氬姟瀵硅薄
     * @return
     */
    Boolean updateByBo(TestTreeBo bo);

    /**
     * 鏍￠獙骞跺垹闄ゆ暟鎹?
     *
     * @param ids     涓婚敭闆嗗悎
     * @param isValid 鏄惁鏍￠獙,true-鍒犻櫎鍓嶆牎楠?false-涓嶆牎楠?
     * @return
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
