package org.dromara.common.tenant.core;

import org.dromara.common.core.constant.GlobalConstants;
import org.dromara.common.cache.utils.CacheStoreUtils;
import org.dromara.common.satoken.core.dao.PlusSaTokenDao;

import java.time.Duration;
import java.util.List;

/**
 * SaToken 璁よ瘉鏁版嵁鎸佷箙灞?閫傞厤澶氱鎴?
 *
 * @author Lion Li
 */
public class TenantSaTokenDao extends PlusSaTokenDao {

    @Override
    public String get(String key) {
        return super.get(GlobalConstants.GLOBAL_REDIS_KEY + key);
    }

    @Override
    public void set(String key, String value, long timeout) {
        super.set(GlobalConstants.GLOBAL_REDIS_KEY + key, value, timeout);
    }

    /**
     * 淇慨鏀规寚瀹歬ey-value閿€煎 (杩囨湡鏃堕棿涓嶅彉)
     */
    @Override
    public void update(String key, String value) {
        long expire = getTimeout(key);
        // -2 = 鏃犳閿?
        if (expire == NOT_VALUE_EXPIRE) {
            return;
        }
        this.set(key, value, expire);
    }

    /**
     * 鍒犻櫎Value
     */
    @Override
    public void delete(String key) {
        super.delete(GlobalConstants.GLOBAL_REDIS_KEY + key);
    }

    /**
     * 鑾峰彇Value鐨勫墿浣欏瓨娲绘椂闂?(鍗曚綅: 绉?
     */
    @Override
    public long getTimeout(String key) {
        return super.getTimeout(GlobalConstants.GLOBAL_REDIS_KEY + key);
    }

    /**
     * 淇敼Value鐨勫墿浣欏瓨娲绘椂闂?(鍗曚綅: 绉?
     */
    @Override
    public void updateTimeout(String key, long timeout) {
        // 鍒ゆ柇鏄惁鎯宠璁剧疆涓烘案涔?
        if (timeout == NEVER_EXPIRE) {
            long expire = getTimeout(key);
            if (expire == NEVER_EXPIRE) {
                // 濡傛灉鍏跺凡缁忚璁剧疆涓烘案涔咃紝鍒欎笉浣滀换浣曞鐞?
            } else {
                // 濡傛灉灏氭湭琚缃负姘镐箙锛岄偅涔堝啀娆et涓€娆?
                this.set(key, this.get(key), timeout);
            }
            return;
        }
        CacheStoreUtils.expire(GlobalConstants.GLOBAL_REDIS_KEY + key, Duration.ofSeconds(timeout));
    }


    /**
     * 鑾峰彇Object锛屽鏃犺繑绌?
     */
    @Override
    public Object getObject(String key) {
        return super.getObject(GlobalConstants.GLOBAL_REDIS_KEY + key);
    }

    /**
     * 鑾峰彇 Object (鎸囧畾鍙嶅簭鍒楀寲绫诲瀷)锛屽鏃犺繑绌?
     *
     * @param key 閿悕绉?
     * @return object
     */
    @Override
    public <T> T getObject(String key, Class<T> classType) {
        return super.getObject(GlobalConstants.GLOBAL_REDIS_KEY + key, classType);
    }

    /**
     * 鍐欏叆Object锛屽苟璁惧畾瀛樻椿鏃堕棿 (鍗曚綅: 绉?
     */
    @Override
    public void setObject(String key, Object object, long timeout) {
        super.setObject(GlobalConstants.GLOBAL_REDIS_KEY + key, object, timeout);
    }

    /**
     * 鏇存柊Object (杩囨湡鏃堕棿涓嶅彉)
     */
    @Override
    public void updateObject(String key, Object object) {
        long expire = getObjectTimeout(key);
        // -2 = 鏃犳閿?
        if (expire == NOT_VALUE_EXPIRE) {
            return;
        }
        this.setObject(key, object, expire);
    }

    /**
     * 鍒犻櫎Object
     */
    @Override
    public void deleteObject(String key) {
        super.deleteObject(GlobalConstants.GLOBAL_REDIS_KEY + key);
    }

    /**
     * 鑾峰彇Object鐨勫墿浣欏瓨娲绘椂闂?(鍗曚綅: 绉?
     */
    @Override
    public long getObjectTimeout(String key) {
        return super.getObjectTimeout(GlobalConstants.GLOBAL_REDIS_KEY + key);
    }

    /**
     * 淇敼Object鐨勫墿浣欏瓨娲绘椂闂?(鍗曚綅: 绉?
     */
    @Override
    public void updateObjectTimeout(String key, long timeout) {
        // 鍒ゆ柇鏄惁鎯宠璁剧疆涓烘案涔?
        if (timeout == NEVER_EXPIRE) {
            long expire = getObjectTimeout(key);
            if (expire == NEVER_EXPIRE) {
                // 濡傛灉鍏跺凡缁忚璁剧疆涓烘案涔咃紝鍒欎笉浣滀换浣曞鐞?
            } else {
                // 濡傛灉灏氭湭琚缃负姘镐箙锛岄偅涔堝啀娆et涓€娆?
                this.setObject(key, this.getObject(key), timeout);
            }
            return;
        }
        CacheStoreUtils.expire(GlobalConstants.GLOBAL_REDIS_KEY + key, Duration.ofSeconds(timeout));
    }

    /**
     * 鎼滅储鏁版嵁
     */
    @Override
    public List<String> searchData(String prefix, String keyword, int start, int size, boolean sortType) {
        return super.searchData(GlobalConstants.GLOBAL_REDIS_KEY + prefix, keyword, start, size, sortType);
    }
}
