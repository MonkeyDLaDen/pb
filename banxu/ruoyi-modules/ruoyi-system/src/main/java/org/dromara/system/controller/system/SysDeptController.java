package org.dromara.system.controller.system;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.core.convert.Convert;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.constant.SystemConstants;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.web.core.BaseController;
import org.dromara.system.domain.bo.SysDeptBo;
import org.dromara.system.domain.vo.SysDeptVo;
import org.dromara.system.service.ISysDeptService;
import org.dromara.system.service.ISysPostService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 闁劑妫穱鈩冧紖
 *
 * @author Lion Li
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/system/dept")
public class SysDeptController extends BaseController {

    private final ISysDeptService deptService;
    private final ISysPostService postService;

    /**
     * 閼惧嘲褰囬柈銊╂，閸掓銆?
     */
    @SaCheckPermission("system:dept:list")
    @GetMapping("/list")
    public R<List<SysDeptVo>> list(SysDeptBo dept) {
        List<SysDeptVo> depts = deptService.selectDeptList(dept);
        return R.ok(depts);
    }

    /**
     * 閺屻儴顕楅柈銊╂，閸掓銆冮敍鍫熷笓闂勩倛濡悙鐧哥礆
     *
     * @param deptId 闁劑妫琁D
     */
    @SaCheckPermission("system:dept:list")
    @GetMapping("/list/exclude/{deptId}")
    public R<List<SysDeptVo>> excludeChild(@PathVariable(value = "deptId", required = false) Long deptId) {
        List<SysDeptVo> depts = deptService.selectDeptList(new SysDeptBo());
        depts.removeIf(d -> d.getDeptId().equals(deptId)
            || StringUtils.splitList(d.getAncestors()).contains(Convert.toStr(deptId)));
        return R.ok(depts);
    }

    /**
     * 閺嶈宓侀柈銊╂，缂傛牕褰块懢宄板絿鐠囷妇绮忔穱鈩冧紖
     *
     * @param deptId 闁劑妫琁D
     */
    @SaCheckPermission("system:dept:query")
    @GetMapping(value = "/{deptId}")
    public R<SysDeptVo> getInfo(@PathVariable Long deptId) {
        deptService.checkDeptDataScope(deptId);
        return R.ok(deptService.selectDeptById(deptId));
    }

    /**
     * 閺傛澘顤冮柈銊╂，
     */
    @SaCheckPermission("system:dept:add")
    @Log(title = "操作日志", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping
    public R<Void> add(@Validated @RequestBody SysDeptBo dept) {
        if (!deptService.checkDeptNameUnique(dept)) {
            return R.fail("操作失败");
        }
        return toAjax(deptService.insertDept(dept));
    }

    /**
     * 娣囶喗鏁奸柈銊╂，
     */
    @SaCheckPermission("system:dept:edit")
    @Log(title = "操作日志", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping
    public R<Void> edit(@Validated @RequestBody SysDeptBo dept) {
        Long deptId = dept.getDeptId();
        deptService.checkDeptDataScope(deptId);
        if (!deptService.checkDeptNameUnique(dept)) {
            return R.fail("操作失败");
        } else if (dept.getParentId().equals(deptId)) {
            return R.fail("操作失败");
        } else if (StringUtils.equals(SystemConstants.DISABLE, dept.getStatus())) {
            if (deptService.selectNormalChildrenDeptById(deptId) > 0) {
                return R.fail("鐠囥儵鍎撮梻銊ュ瘶閸氼偅婀崑婊呮暏閻ㄥ嫬鐡欓柈銊╂，!");
            } else if (deptService.checkDeptExistUser(deptId)) {
                return R.fail("鐠囥儵鍎撮梻銊ょ瑓鐎涙ê婀鎻掑瀻闁板秶鏁ら幋鍑ょ礉娑撳秷鍏樼粋浣烘暏!");
            }
        }
        return toAjax(deptService.updateDept(dept));
    }

    /**
     * 閸掔娀娅庨柈銊╂，
     *
     * @param deptId 闁劑妫琁D
     */
    @SaCheckPermission("system:dept:remove")
    @Log(title = "操作日志", businessType = BusinessType.DELETE)
    @DeleteMapping("/{deptId}")
    public R<Void> remove(@PathVariable Long deptId) {
        if (SystemConstants.DEFAULT_DEPT_ID.equals(deptId)) {
            return R.warn("操作失败");
        }
        if (deptService.hasChildByDeptId(deptId)) {
            return R.warn("操作失败");
        }
        if (deptService.checkDeptExistUser(deptId)) {
            return R.warn("操作失败");
        }
        if (postService.countPostByDeptId(deptId) > 0) {
            return R.warn("操作失败");
        }
        deptService.checkDeptDataScope(deptId);
        return toAjax(deptService.deleteDeptById(deptId));
    }

    /**
     * 閼惧嘲褰囬柈銊╂，闁瀚ㄥ鍡楀灙鐞?
     *
     * @param deptIds 闁劑妫琁D娑?
     */
    @SaCheckPermission("system:dept:query")
    @GetMapping("/optionselect")
    public R<List<SysDeptVo>> optionselect(@RequestParam(required = false) Long[] deptIds) {
        return R.ok(deptService.selectDeptByIds(deptIds == null ? null : List.of(deptIds)));
    }

}
