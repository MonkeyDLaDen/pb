package org.dromara.system.service.impl;

import cn.hutool.core.convert.Convert;
import cn.hutool.core.lang.Dict;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.constant.CacheNames;
import org.dromara.common.core.constant.SystemConstants;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.service.ConfigService;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.ObjectUtils;
import org.dromara.common.core.utils.SpringUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.json.utils.JsonUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.cache.utils.CacheUtils;
import org.dromara.common.tenant.helper.TenantHelper;
import org.dromara.system.domain.SysConfig;
import org.dromara.system.domain.bo.SysConfigBo;
import org.dromara.system.domain.vo.SysConfigVo;
import org.dromara.system.mapper.SysConfigMapper;
import org.dromara.system.service.ISysConfigService;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 闁告瑥鍊归弳鐔兼煀瀹ュ洨鏋?闁哄牆绉存慨鐔轰沪閸屾氨鏉介柣?
 *
 * @author Lion Li
 */
@RequiredArgsConstructor
@Service
public class SysConfigServiceImpl implements ISysConfigService, ConfigService {

    private final SysConfigMapper baseMapper;

    /**
     * 闁告帒妫濋妴澶愬蓟閵夘煈鍤勯柛娆忓€归弳鐔兼煀瀹ュ洨鏋傞柛鎺擃殙閵?
     *
     * @param config    闁哄被鍎撮妤呭级閳ュ弶顐?
     * @param pageQuery 闁告帒妫濋妴澶愬矗閸屾稒娈?
     * @return 闁告瑥鍊归弳鐔兼煀瀹ュ洨鏋傞柛鎺戞閵嗗宕氬Δ鍕┾偓?
     */
    @Override
    public TableDataInfo<SysConfigVo> selectPageConfigList(SysConfigBo config, PageQuery pageQuery) {
        LambdaQueryWrapper<SysConfig> lqw = buildQueryWrapper(config);
        Page<SysConfigVo> page = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(page);
    }

    /**
     * 闁哄被鍎撮妤呭矗閸屾稒娈堕梺鏉跨Ф閻ゅ棙绌遍埄鍐х礀
     *
     * @param configId 闁告瑥鍊归弳鐔兼煀瀹ュ洨鏋侷D
     * @return 闁告瑥鍊归弳鐔兼煀瀹ュ洨鏋傚ǎ鍥ｅ墲娴?
     */
    @Override
    public SysConfigVo selectConfigById(Long configId) {
        return baseMapper.selectVoById(configId);
    }

    /**
     * 闁哄秷顫夊畵渚€鏌ㄩ鍏煎€抽柡灞诲劥椤曟宕ｉ崒娑欐闂佹澘绉堕悿鍡樼┍閳╁啩绱?
     *
     * @param configKey 闁告瑥鍊归弳鐒漞y
     * @return 闁告瑥鍊归弳鐔兼煥椤斿皷鍋?
     */
    @Cacheable(cacheNames = CacheNames.SYS_CONFIG, key = "#configKey")
    @Override
    public String selectConfigByKey(String configKey) {
        SysConfig retConfig = baseMapper.selectOne(new LambdaQueryWrapper<SysConfig>()
            .eq(SysConfig::getConfigKey, configKey));
        return ObjectUtils.notNullGetter(retConfig, SysConfig::getConfigValue, StringUtils.EMPTY);
    }

    /**
     * 闁兼儳鍢茶ぐ鍥р枖閵娿儱鏂€鐎殿喒鍋撻柛?
     *
     * @param tenantId 缂佸鍠愰崺娌琩
     * @return true鐎殿喒鍋撻柛姘煎灲缁辨紵alse闁稿繑濞婂Λ?
     */
    @Override
    public boolean selectRegisterEnabled(String tenantId) {
        String configValue = TenantHelper.dynamic(tenantId, () ->
            this.selectConfigByKey("sys.account.registerUser")
        );
        return Convert.toBool(configValue);
    }

    /**
     * 闁哄被鍎撮妤呭矗閸屾稒娈堕梺鏉跨Ф閻ゅ棝宕氬Δ鍕┾偓?
     *
     * @param config 闁告瑥鍊归弳鐔兼煀瀹ュ洨鏋傚ǎ鍥ｅ墲娴?
     * @return 闁告瑥鍊归弳鐔兼煀瀹ュ洨鏋傞梻鍡楁閹?
     */
    @Override
    public List<SysConfigVo> selectConfigList(SysConfigBo config) {
        LambdaQueryWrapper<SysConfig> lqw = buildQueryWrapper(config);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<SysConfig> buildQueryWrapper(SysConfigBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<SysConfig> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getConfigName()), SysConfig::getConfigName, bo.getConfigName());
        lqw.eq(StringUtils.isNotBlank(bo.getConfigType()), SysConfig::getConfigType, bo.getConfigType());
        lqw.like(StringUtils.isNotBlank(bo.getConfigKey()), SysConfig::getConfigKey, bo.getConfigKey());
        lqw.between(params.get("beginTime") != null && params.get("endTime") != null,
            SysConfig::getCreateTime, params.get("beginTime"), params.get("endTime"));
        lqw.orderByAsc(SysConfig::getConfigId);
        return lqw;
    }

    /**
     * 闁哄倹婢橀·鍐矗閸屾稒娈堕梺鏉跨Ф閻?
     *
     * @param bo 闁告瑥鍊归弳鐔兼煀瀹ュ洨鏋傚ǎ鍥ｅ墲娴?
     * @return 缂備焦鎸婚悘?
     */
    @CachePut(cacheNames = CacheNames.SYS_CONFIG, key = "#bo.configKey")
    @Override
    public String insertConfig(SysConfigBo bo) {
        SysConfig config = MapstructUtils.convert(bo, SysConfig.class);
        int row = baseMapper.insert(config);
        if (row > 0) {
            return config.getConfigValue();
        }
        throw new ServiceException("操作失败");
    }

    /**
     * 濞ｅ浂鍠楅弫濂稿矗閸屾稒娈堕梺鏉跨Ф閻?
     *
     * @param bo 闁告瑥鍊归弳鐔兼煀瀹ュ洨鏋傚ǎ鍥ｅ墲娴?
     * @return 缂備焦鎸婚悘?
     */
    @CachePut(cacheNames = CacheNames.SYS_CONFIG, key = "#bo.configKey")
    @Override
    public String updateConfig(SysConfigBo bo) {
        int row = 0;
        SysConfig config = MapstructUtils.convert(bo, SysConfig.class);
        if (config.getConfigId() != null) {
            SysConfig temp = baseMapper.selectById(config.getConfigId());
            if (!StringUtils.equals(temp.getConfigKey(), config.getConfigKey())) {
                CacheUtils.evict(CacheNames.SYS_CONFIG, temp.getConfigKey());
            }
            row = baseMapper.updateById(config);
        } else {
            CacheUtils.evict(CacheNames.SYS_CONFIG, config.getConfigKey());
            row = baseMapper.update(config, new LambdaQueryWrapper<SysConfig>()
                .eq(SysConfig::getConfigKey, config.getConfigKey()));
        }
        if (row > 0) {
            return config.getConfigValue();
        }
        throw new ServiceException("操作失败");
    }

    /**
     * 闁归潧缍婇崳娲礆閻樼粯鐝熼柛娆忓€归弳鐔哥┍閳╁啩绱?
     *
     * @param configIds 闂傚洠鍋撻悷鏇氱閸ㄥ綊姊介妶鍥ㄧ暠闁告瑥鍊归弳鐑瓺
     */
    @Override
    public void deleteConfigByIds(List<Long> configIds) {
        List<SysConfig> list = baseMapper.selectByIds(configIds);
        list.forEach(config -> {
            if (StringUtils.equals(SystemConstants.YES, config.getConfigType())) {
                throw new ServiceException("操作失败");
            }
            CacheUtils.evict(CacheNames.SYS_CONFIG, config.getConfigKey());
        });
        baseMapper.deleteByIds(configIds);
    }

    /**
     * 闂佹彃绉堕悿鍡涘矗閸屾稒娈剁紓鍌涙尭閻°劑寮悧鍫濈ウ
     */
    @Override
    public void resetConfigCache() {
        CacheUtils.clear(CacheNames.SYS_CONFIG);
    }

    /**
     * 闁哄稄绻濋悰娆撳矗閸屾稒娈堕梺娆惧枛閹洟寮伴姘剨闁哥儐鍨粩?
     *
     * @param config 闁告瑥鍊归弳鐔兼煀瀹ュ洨鏋傚ǎ鍥ｅ墲娴?
     * @return 缂備焦鎸婚悘?
     */
    @Override
    public boolean checkConfigKeyUnique(SysConfigBo config) {
        boolean exist = baseMapper.exists(new LambdaQueryWrapper<SysConfig>()
            .eq(SysConfig::getConfigKey, config.getConfigKey())
            .ne(ObjectUtil.isNotNull(config.getConfigId()), SysConfig::getConfigId, config.getConfigId()));
        return !exist;
    }

    /**
     * 闁哄秷顫夊畵渚€宕ｉ崒娑欐 key 闁兼儳鍢茶ぐ鍥矗閸屾稒娈堕柛?
     *
     * @param configKey 闁告瑥鍊归弳?key
     * @return 闁告瑥鍊归弳鐔煎磹?
     */
    @Override
    public String getConfigValue(String configKey) {
        return SpringUtils.getAopProxy(this).selectConfigByKey(configKey);
    }

    /**
     * 闁哄秷顫夊畵渚€宕ｉ崒娑欐 key 闁兼儳鍢茶ぐ?Map 缂侇偉顕ч悗鐑芥儍閸曨垰甯崇紓?
     *
     * @param configKey 闁告瑥鍊归弳?key
     * @return Dict 閻庣數顢婇挅鍕晬鐏炵瓔娲ら柡瀣矒閸樸倗绱旈鏄忕缂佸瞼鍎ら崹銊╁籍閻樺磭銆婇悷娆欑稻閻庝粙鏁嶅畝鍐闁搞儳鍋熼埞?Dict
     */
    @Override
    public Dict getConfigMap(String configKey) {
        String configValue = getConfigValue(configKey);
        return JsonUtils.parseMap(configValue);
    }

    /**
     * 闁哄秷顫夊畵渚€宕ｉ崒娑欐 key 闁兼儳鍢茶ぐ?Map 缂侇偉顕ч悗鐑芥儍閸曨垰甯崇紓鍐惧枛閸亞鎮?
     *
     * @param configKey 闁告瑥鍊归弳?key
     * @return Dict 闁告帗顨夐妴鍐晬鐏炵瓔娲ら柡瀣矒閸樸倗绱旈鏄忕缂佸瞼鍎ら崹銊╁籍閻樺磭銆婇悷娆欑稻閻庝粙鏁嶅畝鍐闁搞儳鍋熼埞鏍礆濡ゅ嫨鈧?
     */
    @Override
    public List<Dict> getConfigArrayMap(String configKey) {
        String configValue = getConfigValue(configKey);
        return JsonUtils.parseArrayMap(configValue);
    }

    /**
     * 闁哄秷顫夊畵渚€宕ｉ崒娑欐 key 闁兼儳鍢茶ぐ鍥箰閸パ呮毎缂侇偉顕ч悗鐑芥儍閸曨垰甯崇紓鍐惧枛椤曨喚鎸?
     *
     * @param configKey 闁告瑥鍊归弳?key
     * @param clazz     闁烩晩鍠楅悥锝団偓鐢殿攰閽栧嫮鐚剧拠鑼偓?
     * @return 閻庣數顢婇挅鍕偓鍦仒缁躲儵鏁嶇仦绛嬫搐闁哄绮撻崢銈囩磾椤旀槒绀嬬紒宀€鍎ら崹銊╁籍閻樺磭銆婇悷娆欑稻閻庝粙鏁嶅畝鍐闁?null
     */
    @Override
    public <T> T getConfigObject(String configKey, Class<T> clazz) {
        String configValue = getConfigValue(configKey);
        return JsonUtils.parseObject(configValue, clazz);
    }

    /**
     * 闁哄秷顫夊畵渚€宕ｉ崒娑欐 key 闁兼儳鍢茶ぐ鍥箰閸パ呮毎缂侇偉顕ч悗鐑芥儍閸曨垰甯崇紓鍐惧枛閸亞鎮?
     *
     * @param configKey 闁告瑥鍊归弳?key
     * @param clazz     闁烩晩鍠楅悥锝夊礂閸愵亞顦辩紒顐ヮ嚙閻?
     * @return 闁圭娲ら悾鍓х尵鐠囪尙鈧兘宕氬Δ鍕┾偓鍐晬鐏炵瓔娲ら柡瀣矒閸樸倗绱旈鏄忕缂佸瞼鍎ら崹銊╁籍閻樺磭銆婇悷娆欑稻閻庝粙鏁嶅畝鍐闁搞儳鍋熼埞鏍礆濡ゅ嫨鈧?
     */
    @Override
    public <T> List<T> getConfigArray(String configKey, Class<T> clazz) {
        String configValue = getConfigValue(configKey);
        return JsonUtils.parseArray(configValue, clazz);
    }

}
