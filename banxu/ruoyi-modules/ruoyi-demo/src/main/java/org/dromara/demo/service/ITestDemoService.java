package org.dromara.demo.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.demo.domain.TestDemo;
import org.dromara.demo.domain.bo.TestDemoBo;
import org.dromara.demo.domain.vo.TestDemoVo;

import java.util.Collection;
import java.util.List;

/**
 * 娴嬭瘯鍗曡〃Service鎺ュ彛
 *
 * @author Lion Li
 * @date 2021-07-26
 */
public interface ITestDemoService {

    /**
     * 鏌ヨ鍗曚釜
     *
     * @return
     */
    TestDemoVo queryById(Long id);

    /**
     * 鏌ヨ鍒楄〃
     */
    TableDataInfo<TestDemoVo> queryPageList(TestDemoBo bo, PageQuery pageQuery);

    /**
     * 鑷畾涔夊垎椤垫煡璇?
     */
    TableDataInfo<TestDemoVo> customPageList(TestDemoBo bo, PageQuery pageQuery);

    /**
     * 鏌ヨ鍒楄〃
     */
    List<TestDemoVo> queryList(TestDemoBo bo);

    /**
     * 鏍规嵁鏂板涓氬姟瀵硅薄鎻掑叆娴嬭瘯鍗曡〃
     *
     * @param bo 娴嬭瘯鍗曡〃鏂板涓氬姟瀵硅薄
     * @return
     */
    Boolean insertByBo(TestDemoBo bo);

    /**
     * 鏍规嵁缂栬緫涓氬姟瀵硅薄淇敼娴嬭瘯鍗曡〃
     *
     * @param bo 娴嬭瘯鍗曡〃缂栬緫涓氬姟瀵硅薄
     * @return
     */
    Boolean updateByBo(TestDemoBo bo);

    /**
     * 鏍￠獙骞跺垹闄ゆ暟鎹?
     *
     * @param ids     涓婚敭闆嗗悎
     * @param isValid 鏄惁鏍￠獙,true-鍒犻櫎鍓嶆牎楠?false-涓嶆牎楠?
     * @return
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 鎵归噺淇濆瓨
     */
    Boolean saveBatch(List<TestDemo> list);
}
