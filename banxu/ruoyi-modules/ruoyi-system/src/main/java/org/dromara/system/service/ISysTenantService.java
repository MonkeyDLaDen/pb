package org.dromara.system.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.bo.SysTenantBo;
import org.dromara.system.domain.vo.SysTenantVo;

import java.util.Collection;
import java.util.List;

/**
 * 绉熸埛Service鎺ュ彛
 *
 * @author Michelle.Chung
 */
public interface ISysTenantService {

    /**
     * 鏌ヨ绉熸埛
     */
    SysTenantVo queryById(Long id);

    /**
     * 鍩轰簬绉熸埛ID鏌ヨ绉熸埛
     */
    SysTenantVo queryByTenantId(String tenantId);

    /**
     * 鏌ヨ绉熸埛鍒楄〃
     */
    TableDataInfo<SysTenantVo> queryPageList(SysTenantBo bo, PageQuery pageQuery);

    /**
     * 鏌ヨ绉熸埛鍒楄〃
     */
    List<SysTenantVo> queryList(SysTenantBo bo);

    /**
     * 鏂板绉熸埛
     */
    Boolean insertByBo(SysTenantBo bo);

    /**
     * 淇敼绉熸埛
     */
    Boolean updateByBo(SysTenantBo bo);

    /**
     * 淇敼绉熸埛鐘舵€?
     */
    int updateTenantStatus(SysTenantBo bo);

    /**
     * 鏍￠獙绉熸埛鏄惁鍏佽鎿嶄綔
     */
    void checkTenantAllowed(String tenantId);

    /**
     * 鏍￠獙骞舵壒閲忓垹闄ょ鎴蜂俊鎭?
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 鏍￠獙浼佷笟鍚嶇О鏄惁鍞竴
     */
    boolean checkCompanyNameUnique(SysTenantBo bo);

    /**
     * 鏍￠獙璐﹀彿浣欓
     */
    boolean checkAccountBalance(String tenantId);

    /**
     * 鏍￠獙鏈夋晥鏈?
     */
    boolean checkExpireTime(String tenantId);

    /**
     * 鍚屾绉熸埛濂楅
     */
    Boolean syncTenantPackage(String tenantId, Long packageId);

    /**
     * 鍚屾绉熸埛瀛楀吀
     */
    void syncTenantDict();

    /**
     * 鍚屾绉熸埛鍙傛暟閰嶇疆
     */
    void syncTenantConfig();
}
