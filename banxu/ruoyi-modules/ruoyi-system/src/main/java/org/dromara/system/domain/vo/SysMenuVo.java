package org.dromara.system.domain.vo;

import org.dromara.system.domain.SysMenu;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * 鑿滃崟鏉冮檺瑙嗗浘瀵硅薄 sys_menu
 *
 * @author Michelle.Chung
 */
@Data
@AutoMapper(target = SysMenu.class)
public class SysMenuVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 鑿滃崟ID
     */
    private Long menuId;

    /**
     * 鑿滃崟鍚嶇О
     */
    private String menuName;

    /**
     * 鐖惰彍鍗旾D
     */
    private Long parentId;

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
     * 鑿滃崟绫诲瀷锛圡鐩綍 C鑿滃崟 F鎸夐挳锛?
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
     * 鏉冮檺鏍囪瘑
     */
    private String perms;

    /**
     * 鑿滃崟鍥炬爣
     */
    private String icon;

    /**
     * 鍒涘缓閮ㄩ棬
     */
    private Long createDept;

    /**
     * 澶囨敞
     */
    private String remark;

    /**
     * 鍒涘缓鏃堕棿
     */
    private Date createTime;

    /**
     * 瀛愯彍鍗?
     */
    private List<SysMenuVo> children = new ArrayList<>();

}
