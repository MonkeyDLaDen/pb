package org.dromara.system.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.bo.SysTenantPackageBo;
import org.dromara.system.domain.vo.SysTenantPackageVo;

import java.util.Collection;
import java.util.List;

/**
 * 绉熸埛濂楅Service鎺ュ彛
 *
 * @author Michelle.Chung
 */
public interface ISysTenantPackageService {

    /**
     * 鏌ヨ绉熸埛濂楅
     */
    SysTenantPackageVo queryById(Long packageId);

    /**
     * 鏌ヨ绉熸埛濂楅鍒楄〃
     */
    TableDataInfo<SysTenantPackageVo> queryPageList(SysTenantPackageBo bo, PageQuery pageQuery);

    /**
     * 鏌ヨ绉熸埛濂楅宸插惎鐢ㄥ垪琛?
     */
    List<SysTenantPackageVo> selectList();

    /**
     * 鏌ヨ绉熸埛濂楅鍒楄〃
     */
    List<SysTenantPackageVo> queryList(SysTenantPackageBo bo);

    /**
     * 鏂板绉熸埛濂楅
     */
    Boolean insertByBo(SysTenantPackageBo bo);

    /**
     * 淇敼绉熸埛濂楅
     */
    Boolean updateByBo(SysTenantPackageBo bo);

    /**
     * 鏍￠獙濂楅鍚嶇О鏄惁鍞竴
     */
    boolean checkPackageNameUnique(SysTenantPackageBo bo);

    /**
     * 淇敼濂楅鐘舵€?
     */
    int updatePackageStatus(SysTenantPackageBo bo);

    /**
     * 鏍￠獙骞舵壒閲忓垹闄ょ鎴峰椁愪俊鎭?
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
