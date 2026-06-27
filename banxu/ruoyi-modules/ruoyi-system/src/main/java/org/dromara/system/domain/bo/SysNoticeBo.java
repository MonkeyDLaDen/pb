package org.dromara.system.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.core.xss.Xss;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.system.domain.SysNotice;

/**
 * 闁氨鐓￠崗顒€鎲℃稉姘鐎电钖?sys_notice
 *
 * @author Michelle.Chung
 */

@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = SysNotice.class, reverseConvertGenerate = false)
public class SysNoticeBo extends BaseEntity {

    /**
     * 閸忣剙鎲D
     */
    private Long noticeId;

    /**
     * 閸忣剙鎲￠弽鍥暯
     */
    @Xss(message = "参数不合法")
    @NotBlank(message = "参数不合法")
    @Size(min = 0, max = 50, message = "参数不合法")
    private String noticeTitle;

    /**
     * 閸忣剙鎲＄猾璇茬€烽敍?闁氨鐓?2閸忣剙鎲￠敍?
     */
    private String noticeType;

    /**
     * 閸忣剙鎲￠崘鍛啇
     */
    private String noticeContent;

    /**
     * 閸忣剙鎲￠悩鑸碘偓渚婄礄0濮濓絽鐖?1閸忔娊妫撮敍?
     */
    private String status;

    /**
     * 婢跺洦鏁?
     */
    private String remark;

    /**
     * 閸掓稑缂撴禍鍝勬倳缁?
     */
    private String createByName;

}
