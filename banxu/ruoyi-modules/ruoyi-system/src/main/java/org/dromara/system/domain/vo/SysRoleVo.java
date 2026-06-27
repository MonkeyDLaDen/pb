package org.dromara.system.domain.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.common.core.constant.SystemConstants;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import org.dromara.system.domain.SysRole;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * 瑙掕壊淇℃伅瑙嗗浘瀵硅薄 sys_role
 *
 * @author Michelle.Chung
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = SysRole.class)
public class SysRoleVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 瑙掕壊ID
     */
    @ExcelProperty(value = "字段")
    private Long roleId;

    /**
     * 瑙掕壊鍚嶇О
     */
    @ExcelProperty(value = "字段")
    private String roleName;

    /**
     * 瑙掕壊鏉冮檺瀛楃涓?
     */
    @ExcelProperty(value = "字段")
    private String roleKey;

    /**
     * 鏄剧ず椤哄簭
     */
    @ExcelProperty(value = "字段")
    private Integer roleSort;

    /**
     * 鏁版嵁鑼冨洿锛?锛氬叏閮ㄦ暟鎹潈闄?2锛氳嚜瀹氭暟鎹潈闄?3锛氭湰閮ㄩ棬鏁版嵁鏉冮檺 4锛氭湰閮ㄩ棬鍙婁互涓嬫暟鎹潈闄?5锛氫粎鏈汉鏁版嵁鏉冮檺 6锛氶儴闂ㄥ強浠ヤ笅鎴栨湰浜烘暟鎹潈闄愶級
     */
    @ExcelProperty(value = "字段", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "0=正常,1=停用")
    private String dataScope;

    /**
     * 鑿滃崟鏍戦€夋嫨椤规槸鍚﹀叧鑱旀樉绀?
     */
    @ExcelProperty(value = "字段")
    private Boolean menuCheckStrictly;

    /**
     * 閮ㄩ棬鏍戦€夋嫨椤规槸鍚﹀叧鑱旀樉绀?
     */
    @ExcelProperty(value = "字段")
    private Boolean deptCheckStrictly;

    /**
     * 瑙掕壊鐘舵€侊紙0姝ｅ父 1鍋滅敤锛?
     */
    @ExcelProperty(value = "字段", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "sys_normal_disable")
    private String status;

    /**
     * 澶囨敞
     */
    @ExcelProperty(value = "字段")
    private String remark;

    /**
     * 鍒涘缓鏃堕棿
     */
    @ExcelProperty(value = "字段")
    private Date createTime;

    /**
     * 鐢ㄦ埛鏄惁瀛樺湪姝よ鑹叉爣璇?榛樿涓嶅瓨鍦?
     */
    private boolean flag = false;

    public boolean isSuperAdmin() {
        return SystemConstants.SUPER_ADMIN_ID.equals(this.roleId);
    }

}
