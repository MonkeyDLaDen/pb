package org.dromara.system.domain.vo;

import org.dromara.common.core.utils.StringUtils;
import lombok.Data;

/**
 * 璺敱鏄剧ず淇℃伅
 *
 * @author ruoyi
 */

@Data
public class MetaVo {

    /**
     * 璁剧疆璇ヨ矾鐢卞湪渚ц竟鏍忓拰闈㈠寘灞戜腑灞曠ず鐨勫悕瀛?
     */
    private String title;

    /**
     * 璁剧疆璇ヨ矾鐢辩殑鍥炬爣锛屽搴旇矾寰剆rc/assets/icons/svg
     */
    private String icon;

    /**
     * 璁剧疆涓簍rue锛屽垯涓嶄細琚?<keep-alive>缂撳瓨
     */
    private Boolean noCache;

    /**
     * 鍐呴摼鍦板潃锛坔ttp(s)://寮€澶达級
     */
    private String link;

    /**
     * 婵€娲昏彍鍗?
     */
    private String activeMenu;

    public MetaVo(String title, String icon) {
        this.title = title;
        this.icon = icon;
    }

    public MetaVo(String title, String icon, Boolean noCache) {
        this.title = title;
        this.icon = icon;
        this.noCache = noCache;
    }

    public MetaVo(String title, String icon, String link) {
        this.title = title;
        this.icon = icon;
        this.link = link;
    }

    public MetaVo(String title, String icon, Boolean noCache, String link) {
        this.title = title;
        this.icon = icon;
        this.noCache = noCache;
        if (StringUtils.ishttp(link)) {
            this.link = link;
        }
    }

    public MetaVo(String title, String icon, Boolean noCache, String link, String activeMenu) {
        this.title = title;
        this.icon = icon;
        this.noCache = noCache;
        if (StringUtils.ishttp(link)) {
            this.link = link;
        }
        if (StringUtils.startWithAnyIgnoreCase(activeMenu, "/")) {
            this.activeMenu = activeMenu;
        }
    }

}
