package org.dromara.system.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.bo.SysConfigBo;
import org.dromara.system.domain.vo.SysConfigVo;

import java.util.List;

/**
 * 鍙傛暟閰嶇疆 鏈嶅姟灞?
 *
 * @author Lion Li
 */
public interface ISysConfigService {

    /**
     * 鍒嗛〉鏌ヨ鍙傛暟閰嶇疆鍒楄〃
     *
     * @param config    鏌ヨ鏉′欢
     * @param pageQuery 鍒嗛〉鍙傛暟
     * @return 鍙傛暟閰嶇疆鍒嗛〉鍒楄〃
     */
    TableDataInfo<SysConfigVo> selectPageConfigList(SysConfigBo config, PageQuery pageQuery);

    /**
     * 鏌ヨ鍙傛暟閰嶇疆淇℃伅
     *
     * @param configId 鍙傛暟閰嶇疆ID
     * @return 鍙傛暟閰嶇疆淇℃伅
     */
    SysConfigVo selectConfigById(Long configId);

    /**
     * 鏍规嵁閿悕鏌ヨ鍙傛暟閰嶇疆淇℃伅
     *
     * @param configKey 鍙傛暟閿悕
     * @return 鍙傛暟閿€?
     */
    String selectConfigByKey(String configKey);

    /**
     * 鑾峰彇娉ㄥ唽寮€鍏?
     * @param tenantId 绉熸埛id
     * @return true寮€鍚紝false鍏抽棴
     */
    boolean selectRegisterEnabled(String tenantId);

    /**
     * 鏌ヨ鍙傛暟閰嶇疆鍒楄〃
     *
     * @param config 鍙傛暟閰嶇疆淇℃伅
     * @return 鍙傛暟閰嶇疆闆嗗悎
     */
    List<SysConfigVo> selectConfigList(SysConfigBo config);

    /**
     * 鏂板鍙傛暟閰嶇疆
     *
     * @param bo 鍙傛暟閰嶇疆淇℃伅
     * @return 缁撴灉
     */
    String insertConfig(SysConfigBo bo);

    /**
     * 淇敼鍙傛暟閰嶇疆
     *
     * @param bo 鍙傛暟閰嶇疆淇℃伅
     * @return 缁撴灉
     */
    String updateConfig(SysConfigBo bo);

    /**
     * 鎵归噺鍒犻櫎鍙傛暟淇℃伅
     *
     * @param configIds 闇€瑕佸垹闄ょ殑鍙傛暟ID
     */
    void deleteConfigByIds(List<Long> configIds);

    /**
     * 閲嶇疆鍙傛暟缂撳瓨鏁版嵁
     */
    void resetConfigCache();

    /**
     * 鏍￠獙鍙傛暟閿悕鏄惁鍞竴
     *
     * @param config 鍙傛暟淇℃伅
     * @return 缁撴灉
     */
    boolean checkConfigKeyUnique(SysConfigBo config);

}
