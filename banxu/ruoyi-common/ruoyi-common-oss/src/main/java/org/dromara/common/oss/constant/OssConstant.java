package org.dromara.common.oss.constant;

import org.dromara.common.core.constant.GlobalConstants;

import java.util.Arrays;
import java.util.List;

/**
 * 瀵硅薄瀛樺偍甯搁噺
 *
 * @author Lion Li
 */
public interface OssConstant {

    /**
     * 榛樿閰嶇疆KEY
     */
    String DEFAULT_CONFIG_KEY = GlobalConstants.GLOBAL_REDIS_KEY + "sys_oss:default_config";

    /**
     * 棰勮鍒楄〃璧勬簮寮€鍏矺ey
     */
    String PEREVIEW_LIST_RESOURCE_KEY = "sys.oss.previewListResource";

    /**
     * 绯荤粺鏁版嵁ids
     */
    List<Long> SYSTEM_DATA_IDS = Arrays.asList(1L, 2L, 3L, 4L);

    /**
     * 浜戞湇鍔″晢
     */
    String[] CLOUD_SERVICE = new String[] {"aliyun", "qcloud", "qiniu", "obs"};

    /**
     * https 鐘舵€?
     */
    String IS_HTTPS = "Y";

}
