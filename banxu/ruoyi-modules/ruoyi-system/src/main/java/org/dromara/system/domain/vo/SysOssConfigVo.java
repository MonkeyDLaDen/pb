package org.dromara.system.domain.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import org.dromara.system.domain.SysOssConfig;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;


/**
 * 瀵硅薄瀛樺偍閰嶇疆瑙嗗浘瀵硅薄 sys_oss_config
 *
 * @author Lion Li
 * @author 瀛よ垷鐑熼洦
 * @date 2021-08-13
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = SysOssConfig.class)
public class SysOssConfigVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 涓婚敭
     */
    private Long ossConfigId;

    /**
     * 閰嶇疆key
     */
    private String configKey;

    /**
     * accessKey
     */
    private String accessKey;

    /**
     * 绉橀挜
     */
    private String secretKey;

    /**
     * 妗跺悕绉?
     */
    private String bucketName;

    /**
     * 鍓嶇紑
     */
    private String prefix;

    /**
     * 璁块棶绔欑偣
     */
    private String endpoint;

    /**
     * 鑷畾涔夊煙鍚?
     */
    private String domain;

    /**
     * 鏄惁https锛圷=鏄?N=鍚︼級
     */
    private String isHttps;

    /**
     * 鍩?
     */
    private String region;

    /**
     * 鏄惁榛樿锛?=鏄?1=鍚︼級
     */
    private String status;

    /**
     * 鎵╁睍瀛楁
     */
    private String ext1;

    /**
     * 澶囨敞
     */
    private String remark;

    /**
     * 妗舵潈闄愮被鍨?0private 1public 2custom)
     */
    private String accessPolicy;

}
