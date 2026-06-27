package org.dromara.demo.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.Version;
import org.dromara.common.tenant.core.TenantEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 娴嬭瘯鏍戣〃瀵硅薄 test_tree
 *
 * @author Lion Li
 * @date 2021-07-26
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("test_tree")
public class TestTree extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 涓婚敭
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 鐖禝D
     */
    private Long parentId;

    /**
     * 閮ㄩ棬id
     */
    private Long deptId;

    /**
     * 鐢ㄦ埛id
     */
    private Long userId;

    /**
     * 鏍戣妭鐐瑰悕
     */
    private String treeName;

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
