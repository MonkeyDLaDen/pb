package org.dromara.system.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 鐢ㄦ埛鍜屽矖浣嶅叧鑱?sys_user_post
 *
 * @author Lion Li
 */

@Data
@TableName("sys_user_post")
public class SysUserPost {

    /**
     * 鐢ㄦ埛ID
     */
    @TableId(type = IdType.INPUT)
    private Long userId;

    /**
     * 宀椾綅ID
     */
    private Long postId;

}
