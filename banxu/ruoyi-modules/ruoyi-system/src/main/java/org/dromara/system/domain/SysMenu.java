package org.dromara.system.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.core.constant.Constants;
import org.dromara.common.core.constant.SystemConstants;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.domain.BaseEntity;

import java.util.ArrayList;
import java.util.List;

/**
 * 鑿滃崟鏉冮檺琛?sys_menu
 *
 * @author Lion Li
 */

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_menu")
public class SysMenu extends BaseEntity {

    /**
     * 鑿滃崟ID
     */
    @TableId(value = "menu_id")
    private Long menuId;

    /**
     * 鐖惰彍鍗旾D
     */
    private Long parentId;

    /**
     * 鑿滃崟鍚嶇О
     */
    private String menuName;

    /**
     * 鏄剧ず椤哄簭
     */
    private Integer orderNum;

    /**
     * 璺敱鍦板潃
     */
    private String path;

    /**
     * 缁勪欢璺緞
     */
    private String component;

    /**
     * 璺敱鍙傛暟
     */
    private String queryParam;

    /**
     * 鏄惁涓哄閾撅紙0鏄?1鍚︼級
     */
    private String isFrame;

    /**
     * 鏄惁缂撳瓨锛?缂撳瓨 1涓嶇紦瀛橈級
     */
    private String isCache;

    /**
     * 绫诲瀷锛圡鐩綍 C鑿滃崟 F鎸夐挳锛?
     */
    private String menuType;

    /**
     * 鏄剧ず鐘舵€侊紙0鏄剧ず 1闅愯棌锛?
     */
    private String visible;

    /**
     * 鑿滃崟鐘舵€侊紙0姝ｅ父 1鍋滅敤锛?
     */
    private String status;

    /**
     * 鏉冮檺瀛楃涓?
     */
    private String perms;

    /**
     * 鑿滃崟鍥炬爣
     */
    private String icon;

    /**
     * 澶囨敞
     */
    private String remark;

    /**
     * 鐖惰彍鍗曞悕绉?
     */
    @TableField(exist = false)
    private String parentName;

    /**
     * 瀛愯彍鍗?
     */
    @TableField(exist = false)
    private List<SysMenu> children = new ArrayList<>();

    /**
     * 鑾峰彇璺敱鍚嶇О
     */
    public String getRouteName() {
        String routerName = StringUtils.capitalize(path);
        // 闈炲閾惧苟涓旀槸涓€绾х洰褰曪紙绫诲瀷涓虹洰褰曪級
        if (isMenuFrame()) {
            routerName = StringUtils.EMPTY;
        }
        return routerName;
    }

    /**
     * 鑾峰彇璺敱鍦板潃
     */
    public String getRouterPath() {
        String routerPath = this.path;
        // 鍐呴摼鎵撳紑澶栫綉鏂瑰紡
        if (!Constants.TOP_PARENT_ID.equals(getParentId()) && isInnerLink()) {
            routerPath = innerLinkReplaceEach(routerPath);
        }
        // 闈炲閾惧苟涓旀槸涓€绾х洰褰曪紙绫诲瀷涓虹洰褰曪級
        if (Constants.TOP_PARENT_ID.equals(getParentId()) && SystemConstants.TYPE_DIR.equals(getMenuType())
            && SystemConstants.NO_FRAME.equals(getIsFrame())) {
            routerPath = "/" + this.path;
        }
        // 闈炲閾惧苟涓旀槸涓€绾х洰褰曪紙绫诲瀷涓鸿彍鍗曪級
        else if (isMenuFrame()) {
            routerPath = "/";
        }
        return routerPath;
    }

    /**
     * 鑾峰彇缁勪欢淇℃伅
     */
    public String getComponentInfo() {
        String component = SystemConstants.LAYOUT;
        if (StringUtils.isNotEmpty(this.component) && !isMenuFrame()) {
            component = this.component;
        } else if (StringUtils.isEmpty(this.component) && !Constants.TOP_PARENT_ID.equals(getParentId()) && isInnerLink()) {
            component = SystemConstants.INNER_LINK;
        } else if (StringUtils.isEmpty(this.component) && isParentView()) {
            component = SystemConstants.PARENT_VIEW;
        }
        return component;
    }

    /**
     * 鏄惁涓鸿彍鍗曞唴閮ㄨ烦杞?
     */
    public boolean isMenuFrame() {
        return Constants.TOP_PARENT_ID.equals(getParentId()) && SystemConstants.TYPE_MENU.equals(menuType) && isFrame.equals(SystemConstants.NO_FRAME);
    }

    /**
     * 鏄惁涓哄唴閾剧粍浠?
     */
    public boolean isInnerLink() {
        return isFrame.equals(SystemConstants.NO_FRAME) && StringUtils.ishttp(path);
    }

    /**
     * 鏄惁涓簆arent_view缁勪欢
     */
    public boolean isParentView() {
        return !Constants.TOP_PARENT_ID.equals(getParentId()) && SystemConstants.TYPE_DIR.equals(menuType);
    }

    /**
     * 鍐呴摼鍩熷悕鐗规畩瀛楃鏇挎崲
     */
    public static String innerLinkReplaceEach(String path) {
        return StringUtils.replaceEach(path, new String[]{Constants.HTTP, Constants.HTTPS, Constants.WWW, ".", ":"},
            new String[]{"", "", "", "/", "/"});
    }
}
