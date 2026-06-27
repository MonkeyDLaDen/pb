package org.dromara.system.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.bo.SysClientBo;
import org.dromara.system.domain.vo.SysClientVo;

import java.util.Collection;
import java.util.List;

/**
 * 瀹㈡埛绔鐞哠ervice鎺ュ彛
 *
 * @author Michelle.Chung
 * @date 2023-06-18
 */
public interface ISysClientService {

    /**
     * 鏌ヨ瀹㈡埛绔鐞?
     */
    SysClientVo queryById(Long id);

    /**
     * 鏌ヨ瀹㈡埛绔俊鎭熀浜庡鎴风id
     */
    SysClientVo queryByClientId(String clientId);

    /**
     * 鏌ヨ瀹㈡埛绔鐞嗗垪琛?
     */
    TableDataInfo<SysClientVo> queryPageList(SysClientBo bo, PageQuery pageQuery);

    /**
     * 鏌ヨ瀹㈡埛绔鐞嗗垪琛?
     */
    List<SysClientVo> queryList(SysClientBo bo);

    /**
     * 鏂板瀹㈡埛绔鐞?
     */
    Boolean insertByBo(SysClientBo bo);

    /**
     * 淇敼瀹㈡埛绔鐞?
     */
    Boolean updateByBo(SysClientBo bo);

    /**
     * 淇敼鐘舵€?
     */
    int updateClientStatus(String clientId, String status);

    /**
     * 鏍￠獙骞舵壒閲忓垹闄ゅ鎴风绠＄悊淇℃伅
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 鏍￠獙瀹㈡埛绔痥ey鏄惁鍞竴
     *
     * @param client 瀹㈡埛绔俊鎭?
     * @return 缁撴灉
     */
    boolean checkClickKeyUnique(SysClientBo client);
}
