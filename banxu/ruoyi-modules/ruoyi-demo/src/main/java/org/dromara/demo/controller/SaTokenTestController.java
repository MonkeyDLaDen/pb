package org.dromara.demo.controller;

import cn.dev33.satoken.annotation.*;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.domain.R;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * SaToken 鏉冮檺娴嬭瘯 鎺ュ彛鏂囨。杈撳嚭娴嬭瘯
 *
 * @author AprilWind
 */
@Slf4j
@RestController
@RequestMapping("/demo/saTokenDoc")
public class SaTokenTestController {

    // ====================== 鍩虹鍦烘櫙锛氬崟涓€鏍￠獙瑙勫垯 ======================

    /**
     * 鍦烘櫙1锛氫粎鐧诲綍鏍￠獙锛堟棤瑙掕壊/鏉冮檺闄愬埗锛屽彧闇€鐧诲綍鎬侊級
     */
    @SaCheckLogin
    @GetMapping("/basic/loginOnly")
    public R<Void> loginOnly() {
        log.info("銆愬満鏅?銆戜粎鐧诲綍鏍￠獙閫氳繃");
        return R.ok("浠呯櫥褰曟牎楠岄€氳繃锛屾棤闇€瑙掕壊/鏉冮檺");
    }

    /**
     * 鍦烘櫙2锛氬崟涓€瑙掕壊鏍￠獙锛圓ND妯″紡锛岄粯璁わ級
     */
    @SaCheckRole("admin")
    @GetMapping("/basic/singleRole")
    public R<Void> singleRole() {
        log.info("銆愬満鏅?銆戝崟涓€瑙掕壊(admin)鏍￠獙閫氳繃");
        return R.ok("鎷ユ湁admin瑙掕壊锛屾牎楠岄€氳繃");
    }

    /**
     * 鍦烘櫙3锛氬崟涓€鏉冮檺鏍￠獙锛圓ND妯″紡锛岄粯璁わ級
     */
    @SaCheckPermission("system:user:view")
    @GetMapping("/basic/singlePermission")
    public R<Void> singlePermission() {
        log.info("銆愬満鏅?銆戝崟涓€鏉冮檺(system:user:view)鏍￠獙閫氳繃");
        return R.ok("鎷ユ湁system:user:view鏉冮檺锛屾牎楠岄€氳繃");
    }

    /**
     * 鍦烘櫙4锛氬拷鐣ユ墍鏈夋潈闄愭牎楠岋紙SaIgnore浼樺厛绾ф渶楂橈級
     */
    @SaIgnore
    @SaCheckRole("none_exist") // 璇ユ敞瑙ｄ細琚拷鐣?
    @GetMapping("/basic/ignoreAll")
    public R<Void> ignoreAll() {
        log.info("操作日志");
        return R.ok("SaIgnore鐢熸晥锛屾墍鏈夋潈闄愭牎楠岃蹇界暐");
    }

    // ====================== 杩涢樁鍦烘櫙锛氬鏉′欢缁勫悎锛圓ND/OR锛?======================

    /**
     * 鍦烘櫙5锛氬瑙掕壊AND妯″紡锛堝繀椤诲悓鏃舵嫢鏈夋墍鏈夎鑹诧級
     */
    @SaCheckRole(value = {"admin", "operator"}, mode = SaMode.AND)
    @GetMapping("/advance/multiRoleAnd")
    public R<Void> multiRoleAnd() {
        log.info("銆愬満鏅?銆戝瑙掕壊AND妯″紡(admin+operator)鏍￠獙閫氳繃");
        return R.ok("鍚屾椂鎷ユ湁admin鍜宱perator瑙掕壊锛屾牎楠岄€氳繃");
    }

    /**
     * 鍦烘櫙6锛氬瑙掕壊OR妯″紡锛堟嫢鏈変换涓€瑙掕壊鍗冲彲锛?
     */
    @SaCheckRole(value = {"admin", "test"}, mode = SaMode.OR)
    @GetMapping("/advance/multiRoleOr")
    public R<Void> multiRoleOr() {
        log.info("銆愬満鏅?銆戝瑙掕壊OR妯″紡(admin|test)鏍￠獙閫氳繃");
        return R.ok("鎷ユ湁admin鎴杢est瑙掕壊锛屾牎楠岄€氳繃");
    }

    /**
     * 鍦烘櫙7锛氬鏉冮檺AND妯″紡锛堝繀椤诲悓鏃舵嫢鏈夋墍鏈夋潈闄愶級
     */
    @SaCheckPermission(value = {"system:user:edit", "system:log:view"}, mode = SaMode.AND)
    @GetMapping("/advance/multiPermAnd")
    public R<Void> multiPermAnd() {
        log.info("銆愬満鏅?銆戝鏉冮檺AND妯″紡(system:user:edit+system:log:view)鏍￠獙閫氳繃");
        return R.ok("鍚屾椂鎷ユ湁system:user:edit鍜宻ystem:log:view鏉冮檺锛屾牎楠岄€氳繃");
    }

    /**
     * 鍦烘櫙8锛氬鏉冮檺OR妯″紡锛堟嫢鏈変换涓€鏉冮檺鍗冲彲锛?
     */
    @SaCheckPermission(value = {"system:user:add", "system:user:delete"}, mode = SaMode.OR)
    @GetMapping("/advance/multiPermOr")
    public R<Void> multiPermOr() {
        log.info("銆愬満鏅?銆戝鏉冮檺OR妯″紡(system:user:add|system:user:delete)鏍￠獙閫氳繃");
        return R.ok("鎷ユ湁system:user:add鎴杝ystem:user:delete鏉冮檺锛屾牎楠岄€氳繃");
    }

    // ====================== 楂樼骇鍦烘櫙锛氶€氶厤绗?娣峰悎缁勫悎 ======================

    /**
     * 鍦烘櫙9锛氭潈闄愰€氶厤绗﹀尮閰嶏紙鍓嶇紑鍖归厤锛?
     * 鎷ユ湁system:user:* 鍗冲彲鍖归厤鎵€鏈夌敤鎴锋ā鍧楁潈闄?
     */
    @SaCheckPermission("system:user:*")
    @GetMapping("/advanced/permWildcardPrefix")
    public R<Void> permWildcardPrefix() {
        log.info("銆愬満鏅?銆戞潈闄愰€氶厤绗?system:user:*)鏍￠獙閫氳繃");
        return R.ok("鎷ユ湁system:user:*鍓嶇紑鏉冮檺锛屾牎楠岄€氳繃");
    }

    /**
     * 鍦烘櫙10锛氳鑹查€氶厤绗﹀尮閰嶏紙鍓嶇紑鍖归厤锛?
     * 鎷ユ湁admin_* 鍗冲彲鍖归厤鎵€鏈塧dmin寮€澶寸殑瑙掕壊
     */
    @SaCheckRole("admin_*")
    @GetMapping("/advanced/roleWildcardPrefix")
    public R<Void> roleWildcardPrefix() {
        log.info("銆愬満鏅?0銆戣鑹查€氶厤绗?admin_*)鏍￠獙閫氳繃");
        return R.ok("鎷ユ湁admin_*鍓嶇紑瑙掕壊锛屾牎楠岄€氳繃");
    }

    /**
     * 鍦烘櫙11锛氭潈闄?瑙掕壊娣峰悎AND妯″紡锛堟墍鏈夋潯浠跺繀椤绘弧瓒筹級
     * 闇€鍚屾椂婊¤冻锛氭嫢鏈塧dmin瑙掕壊 + 鎷ユ湁system:user:all鏉冮檺
     */
    @SaCheckRole("admin")
    @SaCheckPermission("system:user:all")
    @GetMapping("/advanced/mixRolePermAnd")
    public R<Void> mixRolePermAnd() {
        log.info("銆愬満鏅?1銆戣鑹?鏉冮檺娣峰悎AND(admin+system:user:all)鏍￠獙閫氳繃");
        return R.ok("鎷ユ湁admin瑙掕壊涓旀嫢鏈塻ystem:user:all鏉冮檺锛屾牎楠岄€氳繃");
    }

    /**
     * 鍦烘櫙12锛氭潈闄?瑙掕壊娣峰悎OR妯″紡锛堜换涓€鏉′欢婊¤冻鍗冲彲锛?
     * 婊¤冻浠讳竴锛氭嫢鏈塻uper_admin瑙掕壊 | 鎷ユ湁system:manage鏉冮檺
     */
    @SaCheckRole(value = {"super_admin"}, mode = SaMode.OR)
    @SaCheckPermission(value = {"system:manage"}, mode = SaMode.OR)
    @GetMapping("/advanced/mixRolePermOr")
    public R<Void> mixRolePermOr() {
        log.info("銆愬満鏅?2銆戣鑹?鏉冮檺娣峰悎OR(super_admin|system:manage)鏍￠獙閫氳繃");
        return R.ok("鎷ユ湁super_admin瑙掕壊鎴杝ystem:manage鏉冮檺锛屾牎楠岄€氳繃");
    }

    /**
     * 鍦烘櫙13锛歰rRole鍙傛暟锛堟潈闄愭牎楠屽け璐ユ椂锛屽厹搴曡鑹叉牎楠岋級
     * 鏍稿績閫昏緫锛氭棤system:user:export鏉冮檺鏃讹紝妫€鏌ユ槸鍚︽湁admin/operator瑙掕壊
     */
    @SaCheckPermission(value = "system:user:export", orRole = {"admin", "operator"})
    @GetMapping("/advanced/permWithOrRole")
    public R<Void> permWithOrRole() {
        log.info("銆愬満鏅?3銆戞潈闄?orRole鍏滃簳鏍￠獙閫氳繃");
        return R.ok("鎷ユ湁system:user:export鏉冮檺锛屾垨鎷ユ湁admin/operator瑙掕壊锛屾牎楠岄€氳繃");
    }

    // ====================== 鐗规畩鍦烘櫙锛氫复鏃舵潈闄?娉ㄨВ瑕嗙洊 ======================

    /**
     * 鍦烘櫙14锛歋aIgnore灞€閮ㄨ鐩栵紙鏂规硶娉ㄨВ瑕嗙洊绫绘敞瑙ｏ紝鑻ユ湁锛?
     * 鍋囪绫讳笂鏈堾SaCheckLogin锛屾柟娉曚笂@SaIgnore浼氳鐩?
     */
    @SaIgnore
    @GetMapping("/special/ignoreOverride")
    public R<Void> ignoreOverride() {
        log.info("操作日志");
        return R.ok("操作成功");
    }

    /**
     * 鍦烘櫙15锛氫复鏃舵潈闄愭牎楠岋紙SaCheckPermission閫昏緫锛氫复鏃舵潈闄?姘镐箙鏉冮檺锛?
     * 娉細涓存椂鏉冮檺闇€閫氳繃SaToken API鎵嬪姩璁剧疆锛屽 SaHolder.getStpLogic().setTempPermission("system:temp:test")
     */
    @SaCheckPermission("system:temp:test")
    @GetMapping("/special/tempPermission")
    public R<Void> tempPermission() {
        log.info("銆愬満鏅?5銆戜复鏃舵潈闄?system:temp:test)鏍￠獙閫氳繃");
        return R.ok("操作成功");
    }

    /**
     * 鍦烘櫙16锛氱櫥褰曠被鍨嬫寚瀹氾紙澶氱鐧诲綍鍦烘櫙锛屽PC/APP/灏忕▼搴忥級
     * 娉細闇€閰嶅悎SaToken澶氳处鍙蜂綋绯婚厤缃?
     */
    @SaCheckLogin(type = "PC") // 浠呮牎楠孭C绔殑鐧诲綍鎬?
    @GetMapping("/special/loginTypeSpecify")
    public R<Void> loginTypeSpecify() {
        log.info("銆愬満鏅?6銆戞寚瀹氱櫥褰曠被鍨?PC)鏍￠獙閫氳繃");
        return R.ok("浠匬C绔櫥褰曟€佹牎楠岄€氳繃");
    }
}
