package org.dromara.system.controller.system;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.core.lang.tree.Tree;
import cn.hutool.core.util.ObjectUtil;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.constant.SystemConstants;
import org.dromara.common.core.domain.R;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.web.core.BaseController;
import org.dromara.system.domain.bo.SysDeptBo;
import org.dromara.system.domain.bo.SysPostBo;
import org.dromara.system.domain.vo.SysPostVo;
import org.dromara.system.service.ISysDeptService;
import org.dromara.system.service.ISysPostService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 瀹€妞剧秴娣団剝浼呴幙宥勭稊婢跺嫮鎮?
 *
 * @author Lion Li
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/system/post")
public class SysPostController extends BaseController {

    private final ISysPostService postService;
    private final ISysDeptService deptService;

    /**
     * 閼惧嘲褰囧畝妞剧秴閸掓銆?
     */
    @SaCheckPermission("system:post:list")
    @GetMapping("/list")
    public TableDataInfo<SysPostVo> list(SysPostBo post, PageQuery pageQuery) {
        return postService.selectPagePostList(post, pageQuery);
    }

    /**
     * 鐎电厧鍤畝妞剧秴閸掓銆?
     */
    @Log(title = "操作日志", businessType = BusinessType.EXPORT)
    @SaCheckPermission("system:post:export")
    @PostMapping("/export")
    public void export(SysPostBo post, HttpServletResponse response) {
        List<SysPostVo> list = postService.selectPostList(post);
        ExcelUtil.exportExcel(list, "导出数据", SysPostVo.class, response);
    }

    /**
     * 閺嶈宓佸畝妞剧秴缂傛牕褰块懢宄板絿鐠囷妇绮忔穱鈩冧紖
     *
     * @param postId 瀹€妞剧秴ID
     */
    @SaCheckPermission("system:post:query")
    @GetMapping(value = "/{postId}")
    public R<SysPostVo> getInfo(@PathVariable Long postId) {
        return R.ok(postService.selectPostById(postId));
    }

    /**
     * 閺傛澘顤冨畝妞剧秴
     */
    @SaCheckPermission("system:post:add")
    @Log(title = "操作日志", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping
    public R<Void> add(@Validated @RequestBody SysPostBo post) {
        if (!postService.checkPostNameUnique(post)) {
            return R.fail("操作失败");
        } else if (!postService.checkPostCodeUnique(post)) {
            return R.fail("操作失败");
        }
        return toAjax(postService.insertPost(post));
    }

    /**
     * 娣囶喗鏁煎畝妞剧秴
     */
    @SaCheckPermission("system:post:edit")
    @Log(title = "操作日志", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping
    public R<Void> edit(@Validated @RequestBody SysPostBo post) {
        if (!postService.checkPostNameUnique(post)) {
            return R.fail("操作失败");
        } else if (!postService.checkPostCodeUnique(post)) {
            return R.fail("操作失败");
        } else if (SystemConstants.DISABLE.equals(post.getStatus())
            && postService.countUserPostById(post.getPostId()) > 0) {
            return R.fail("鐠囥儱鐭栨担宥勭瑓鐎涙ê婀鎻掑瀻闁板秶鏁ら幋鍑ょ礉娑撳秷鍏樼粋浣烘暏!");
        }
        return toAjax(postService.updatePost(post));
    }

    /**
     * 閸掔娀娅庡畝妞剧秴
     *
     * @param postIds 瀹€妞剧秴ID娑?
     */
    @SaCheckPermission("system:post:remove")
    @Log(title = "操作日志", businessType = BusinessType.DELETE)
    @DeleteMapping("/{postIds}")
    public R<Void> remove(@PathVariable Long[] postIds) {
        return toAjax(postService.deletePostByIds(Arrays.asList(postIds)));
    }

    /**
     * 閼惧嘲褰囧畝妞剧秴闁瀚ㄥ鍡楀灙鐞?
     *
     * @param postIds 瀹€妞剧秴ID娑?
     * @param deptId  闁劑妫琲d
     */
    @SaCheckPermission("system:post:query")
    @GetMapping("/optionselect")
    public R<List<SysPostVo>> optionselect(@RequestParam(required = false) Long[] postIds, @RequestParam(required = false) Long deptId) {
        List<SysPostVo> list = new ArrayList<>();
        if (ObjectUtil.isNotNull(deptId)) {
            SysPostBo post = new SysPostBo();
            post.setDeptId(deptId);
            list = postService.selectPostList(post);
        } else if (postIds != null) {
            list = postService.selectPostByIds(List.of(postIds));
        }
        return R.ok(list);
    }

    /**
     * 閼惧嘲褰囬柈銊╂，閺嶆垵鍨悰?
     */
    @SaCheckPermission("system:post:list")
    @GetMapping("/deptTree")
    public R<List<Tree<Long>>> deptTree(SysDeptBo dept) {
        return R.ok(deptService.selectDeptTreeList(dept));
    }


}
