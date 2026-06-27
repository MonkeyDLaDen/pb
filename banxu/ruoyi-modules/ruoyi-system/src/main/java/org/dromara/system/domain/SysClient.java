package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 鎺堟潈绠＄悊瀵硅薄 sys_client
 *
 * @author Michelle.Chung
 * @date 2023-05-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_client")
public class SysClient extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 瀹㈡埛绔痠d
     */
    private String clientId;

    /**
     * 瀹㈡埛绔痥ey
     */
    private String clientKey;

    /**
     * 瀹㈡埛绔閽?
     */
    private String clientSecret;

    /**
     * 鎺堟潈绫诲瀷
     */
    private String grantType;

    /**
     * 璁惧绫诲瀷
     */
    private String deviceType;

    /**
     * token娲昏穬瓒呮椂鏃堕棿
     */
    private Long activeTimeout;

    /**
     * token鍥哄畾瓒呮椂鏃堕棿
     */
    private Long timeout;

    /**
     * 鐘舵€侊紙0姝ｅ父 1鍋滅敤锛?
     */
    private String status;

    /**
     * 鍒犻櫎鏍囧織锛?浠ｈ〃瀛樺湪 1浠ｈ〃鍒犻櫎锛?
     */
    @TableLogic
    private String delFlag;


}
