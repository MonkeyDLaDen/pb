package org.dromara.system.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.system.domain.SysDictData;

/**
 * 鐎涙鍚€閺佺増宓佹稉姘鐎电钖?sys_dict_data
 *
 * @author Michelle.Chung
 */

@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = SysDictData.class, reverseConvertGenerate = false)
public class SysDictDataBo extends BaseEntity {

    /**
     * 鐎涙鍚€缂傛牜鐖?
     */
    private Long dictCode;

    /**
     * 鐎涙鍚€閹烘帒绨?
     */
    private Integer dictSort;

    /**
     * 鐎涙鍚€閺嶅洨顒?
     */
    @NotBlank(message = "参数不合法")
    @Size(min = 0, max = 100, message = "参数不合法")
    private String dictLabel;

    /**
     * 鐎涙鍚€闁款喖鈧?
     */
    @NotBlank(message = "参数不合法")
    @Size(min = 0, max = 100, message = "参数不合法")
    private String dictValue;

    /**
     * 鐎涙鍚€缁鐎?
     */
    @NotBlank(message = "参数不合法")
    @Size(min = 0, max = 100, message = "参数不合法")
    private String dictType;

    /**
     * 閺嶅嘲绱＄仦鐐粹偓褝绱欓崗鏈电铂閺嶅嘲绱￠幍鈺佺潔閿?
     */
    @Size(min = 0, max = 100, message = "参数不合法")
    private String cssClass;

    /**
     * 鐞涖劍鐗搁崶鐐存▔閺嶅嘲绱?
     */
    private String listClass;

    /**
     * 閺勵垰鎯佹妯款吇閿涘湻閺?N閸氾讣绱?
     */
    private String isDefault;

    /**
     * 閸掓稑缂撻柈銊╂，
     */
    private Long createDept;

    /**
     * 婢跺洦鏁?
     */
    private String remark;

}
