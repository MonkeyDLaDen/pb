package org.dromara.system.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.bo.SysOssConfigBo;
import org.dromara.system.domain.vo.SysOssConfigVo;

import java.util.Collection;

/**
 * 瀵硅薄瀛樺偍閰嶇疆Service鎺ュ彛
 *
 * @author Lion Li
 * @author 瀛よ垷鐑熼洦
 * @date 2021-08-13
 */
public interface ISysOssConfigService {

    /**
     * 鍒濆鍖朞SS閰嶇疆
     */
    void init();

    /**
     * 鏌ヨ鍗曚釜
     */
    SysOssConfigVo queryById(Long ossConfigId);

    /**
     * 鏌ヨ鍒楄〃
     */
    TableDataInfo<SysOssConfigVo> queryPageList(SysOssConfigBo bo, PageQuery pageQuery);

    /**
     * 鏍规嵁鏂板涓氬姟瀵硅薄鎻掑叆瀵硅薄瀛樺偍閰嶇疆
     *
     * @param bo 瀵硅薄瀛樺偍閰嶇疆鏂板涓氬姟瀵硅薄
     * @return 缁撴灉
     */
    Boolean insertByBo(SysOssConfigBo bo);

    /**
     * 鏍规嵁缂栬緫涓氬姟瀵硅薄淇敼瀵硅薄瀛樺偍閰嶇疆
     *
     * @param bo 瀵硅薄瀛樺偍閰嶇疆缂栬緫涓氬姟瀵硅薄
     * @return 缁撴灉
     */
    Boolean updateByBo(SysOssConfigBo bo);

    /**
     * 鏍￠獙骞跺垹闄ゆ暟鎹?
     *
     * @param ids     涓婚敭闆嗗悎
     * @param isValid 鏄惁鏍￠獙,true-鍒犻櫎鍓嶆牎楠?false-涓嶆牎楠?
     * @return 缁撴灉
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 鍚敤鍋滅敤鐘舵€?
     */
    int updateOssConfigStatus(SysOssConfigBo bo);

}
