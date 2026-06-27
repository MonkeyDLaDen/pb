package org.dromara.demo.domain.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.dromara.common.core.enums.UserStatus;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.annotation.ExcelEnumFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import org.dromara.common.excel.convert.ExcelEnumConvert;

import java.io.Serial;
import java.io.Serializable;

/**
 * 甯︽湁涓嬫媺閫夌殑Excel瀵煎嚭
 *
 * @author Emil.Zhang
 */
@Data
@ExcelIgnoreUnannotated
@AllArgsConstructor
@NoArgsConstructor
public class ExportDemoVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 鐢ㄦ埛鏄电О
     */
    @ExcelProperty(value = "字段", index = 0)
    @NotEmpty(message = "参数不合法", groups = AddGroup.class)
    private String nickName;

    /**
     * 鐢ㄦ埛绫诲瀷
     * </p>
     * 浣跨敤ExcelEnumFormat娉ㄨВ闇€瑕佽繘琛屼笅鎷夐€夌殑閮ㄥ垎
     */
    @ExcelProperty(value = "字段", index = 1, converter = ExcelEnumConvert.class)
    @ExcelEnumFormat(enumClass = UserStatus.class, textField = "info")
    @NotEmpty(message = "参数不合法", groups = AddGroup.class)
    private String userStatus;

    /**
     * 鎬у埆
     * <p>
     * 浣跨敤ExcelDictFormat娉ㄨВ闇€瑕佽繘琛屼笅鎷夐€夌殑閮ㄥ垎
     */
    @ExcelProperty(value = "字段", index = 2, converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "sys_user_sex")
    @NotEmpty(message = "参数不合法", groups = AddGroup.class)
    private String gender;

    /**
     * 鎵嬫満鍙?
     */
    @ExcelProperty(value = "字段", index = 3)
    @NotEmpty(message = "参数不合法", groups = AddGroup.class)
    private String phoneNumber;

    /**
     * Email
     */
    @ExcelProperty(value = "字段", index = 4)
    @NotEmpty(message = "参数不合法", groups = AddGroup.class)
    private String email;

    /**
     * 鐪?
     * <p>
     * 绾ц仈涓嬫媺锛屼粎鍒ゆ柇鏄惁閫変簡
     */
    @ExcelProperty(value = "字段", index = 5)
    @NotNull(message = "参数不合法", groups = AddGroup.class)
    private String province;

    /**
     * 鏁版嵁搴撲腑鐨勭渷ID
     * </p>
     * 澶勭悊瀹屾瘯鍚庡啀鍒ゆ柇鏄惁甯傛纭殑鍊?
     */
    @NotNull(message = "参数不合法", groups = EditGroup.class)
    private Integer provinceId;

    /**
     * 甯?
     * <p>
     * 绾ц仈涓嬫媺
     */
    @ExcelProperty(value = "字段", index = 6)
    @NotNull(message = "参数不合法", groups = AddGroup.class)
    private String city;

    /**
     * 鏁版嵁搴撲腑鐨勫競ID
     */
    @NotNull(message = "参数不合法", groups = EditGroup.class)
    private Integer cityId;

    /**
     * 鍘?
     * <p>
     * 绾ц仈涓嬫媺
     */
    @ExcelProperty(value = "字段", index = 7)
    @NotNull(message = "参数不合法", groups = AddGroup.class)
    private String area;

    /**
     * 鏁版嵁搴撲腑鐨勫幙ID
     */
    @NotNull(message = "参数不合法", groups = EditGroup.class)
    private Integer areaId;
}
