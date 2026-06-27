package org.dromara.system.service;

import org.dromara.system.domain.bo.SysSocialBo;
import org.dromara.system.domain.vo.SysSocialVo;

import java.util.List;

/**
 * 绀句細鍖栧叧绯籗ervice鎺ュ彛
 *
 * @author thiszhc
 */
public interface ISysSocialService {


    /**
     * 鏌ヨ绀句細鍖栧叧绯?
     */
    SysSocialVo queryById(String id);

    /**
     * 鏌ヨ绀句細鍖栧叧绯诲垪琛?
     */
    List<SysSocialVo> queryList(SysSocialBo bo);

    /**
     * 鏌ヨ绀句細鍖栧叧绯诲垪琛?
     */
    List<SysSocialVo> queryListByUserId(Long userId);

    /**
     * 鏂板鎺堟潈鍏崇郴
     */
    Boolean insertByBo(SysSocialBo bo);

    /**
     * 鏇存柊绀句細鍖栧叧绯?
     */
    Boolean updateByBo(SysSocialBo bo);

    /**
     * 鍒犻櫎绀句細鍖栧叧绯讳俊鎭?
     */
    Boolean deleteWithValidById(Long id);


    /**
     * 鏍规嵁 authId 鏌ヨ
     */
    List<SysSocialVo> selectByAuthId(String authId);


}
