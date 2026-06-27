package org.dromara.system.domain.vo;

import org.dromara.common.translation.annotation.Translation;
import org.dromara.common.translation.constant.TransConstant;
import org.dromara.system.domain.SysNotice;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



/**
 * 閫氱煡鍏憡瑙嗗浘瀵硅薄 sys_notice
 *
 * @author Michelle.Chung
 */
@Data
@AutoMapper(target = SysNotice.class)
public class SysNoticeVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 鍏憡ID
     */
    private Long noticeId;

    /**
     * 鍏憡鏍囬
     */
    private String noticeTitle;

    /**
     * 鍏憡绫诲瀷锛?閫氱煡 2鍏憡锛?
     */
    private String noticeType;

    /**
     * 鍏憡鍐呭
     */
    private String noticeContent;

    /**
     * 鍏憡鐘舵€侊紙0姝ｅ父 1鍏抽棴锛?
     */
    private String status;

    /**
     * 澶囨敞
     */
    private String remark;

    /**
     * 鍒涘缓鑰?
     */
    private Long createBy;

    /**
     * 鍒涘缓浜哄悕绉?
     */
    @Translation(type = TransConstant.USER_ID_TO_NAME, mapper = "createBy")
    private String createByName;

    /**
     * 鍒涘缓鏃堕棿
     */
    private Date createTime;

}
