package org.dromara.demo.domain;

import com.baomidou.mybatisplus.annotation.*;
import org.dromara.common.tenant.core.TenantEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 娴嬭瘯鍗曡〃瀵硅薄 test_demo
 *
 * @author Lion Li
 * @date 2021-07-26
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("test_demo")
public class TestDemo extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 涓婚敭
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 閮ㄩ棬id
     */
    private Long deptId;

    /**
     * 鐢ㄦ埛id
     */
    private Long userId;

    /**
     * 鎺掑簭鍙?
     */
    @OrderBy(asc = false, sort = 1)
    private Integer orderNum;

    /**
     * key閿?
     */
    private String testKey;

    /**
     * 鍊?
     */
    private String value;

    /**
     * 鐗堟湰
     */
    @Version
    private Long version;

    /**
     * 鍒犻櫎鏍囧織
     */
    @TableLogic
    private Long delFlag;

}
