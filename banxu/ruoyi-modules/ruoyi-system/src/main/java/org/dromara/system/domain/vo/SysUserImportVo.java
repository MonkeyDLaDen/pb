package org.dromara.system.domain.vo;

import cn.idev.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

/**
 * 鐢ㄦ埛瀵硅薄瀵煎叆VO
 *
 * @author Lion Li
 */

@Data
@NoArgsConstructor
// @Accessors(chain = true) // 瀵煎叆涓嶅厑璁镐娇鐢?浼氭壘涓嶅埌set鏂规硶
public class SysUserImportVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 鐢ㄦ埛ID
     */
    @ExcelProperty(value = "字段")
    private Long userId;

    /**
     * 閮ㄩ棬ID
     */
    @ExcelProperty(value = "字段")
    private Long deptId;

    /**
     * 鐢ㄦ埛璐﹀彿
     */
    @ExcelProperty(value = "字段")
    private String userName;

    /**
     * 鐢ㄦ埛鏄电О
     */
    @ExcelProperty(value = "字段")
    private String nickName;

    /**
     * 鐢ㄦ埛閭
     */
    @ExcelProperty(value = "字段")
    private String email;

    /**
     * 鎵嬫満鍙风爜
     */
    @ExcelProperty(value = "字段")
    private String phonenumber;

    /**
     * 鐢ㄦ埛鎬у埆
     */
    @ExcelProperty(value = "字段", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "sys_user_sex")
    private String sex;

    /**
     * 璐﹀彿鐘舵€侊紙0姝ｅ父 1鍋滅敤锛?
     */
    @ExcelProperty(value = "字段", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "sys_normal_disable")
    private String status;

}
