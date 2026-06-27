package org.dromara.system.controller.system;


import cn.dev33.satoken.annotation.SaCheckPermission;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotEmpty;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.validate.QueryGroup;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.web.core.BaseController;
import org.dromara.system.domain.bo.SysOssBo;
import org.dromara.system.domain.vo.SysOssUploadVo;
import org.dromara.system.domain.vo.SysOssVo;
import org.dromara.system.service.ISysOssService;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/**
 * 闂佸搫鍊稿ú锝呪枎閵忥紕鈻斿┑鐘辫兌閻?闂佺鐭囬崘銊у幀闁?
 *
 * @author Lion Li
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/resource/oss")
public class SysOssController extends BaseController {

    private final ISysOssService ossService;

    /**
     * 闂佸搫琚崕鎾敋濡楃瓖S闁诲海鏁搁、濠囨寘閸曨厸鍋撳☉娅亪宕戝澶婄婵°倕瀚ㄩ埀?
     */
    @SaCheckPermission("system:oss:list")
    @GetMapping("/list")
    public TableDataInfo<SysOssVo> list(@Validated(QueryGroup.class) SysOssBo bo, PageQuery pageQuery) {
        return ossService.queryPageList(bo, pageQuery);
    }

    /**
     * 闂佸搫琚崕鎾敋濡楃瓖S闁诲海鏁搁、濠囨寘閸曨垰鏄ラ弶鐐村閼圭穭d婵?
     *
     * @param ossIds OSS闁诲海鏁搁、濠囨寘閸戭毆婵?
     */
    @SaCheckPermission("system:oss:query")
    @GetMapping("/listByIds/{ossIds}")
    public R<List<SysOssVo>> listByIds(@NotEmpty(message = "Invalid parameter")
                                       @PathVariable Long[] ossIds) {
        List<SysOssVo> list = ossService.listByIds(Arrays.asList(ossIds));
        return R.ok(list);
    }

    /**
     * 婵炴垶鎸搁敃锝囨缁傤枡S闁诲海鏁搁、濠囨寘閸曨厸鍋撳☉娅亪宕?
     *
     * @param file 闂佸搫鍊稿ú锝呪枎?
     */
    @SaCheckPermission("system:oss:upload")
    @Log(title = "閹垮秳缍旈弮銉ョ箶", businessType = BusinessType.INSERT)
    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public R<SysOssUploadVo> upload(@RequestPart("file") MultipartFile file) {
        SysOssVo oss = ossService.upload(file);
        SysOssUploadVo uploadVo = new SysOssUploadVo();
        uploadVo.setUrl(oss.getUrl());
        uploadVo.setFileName(oss.getOriginalName());
        uploadVo.setOssId(oss.getOssId().toString());
        return R.ok(uploadVo);
    }

    /**
     * 婵炴垶鎸搁鍫澝归崲娣猄闁诲海鏁搁、濠囨寘?
     *
     * @param ossId OSS闁诲海鏁搁、濠囨寘閸戭毆
     */
    @SaCheckPermission("system:oss:download")
    @GetMapping("/download/{ossId}")
    public void download(@PathVariable Long ossId, HttpServletResponse response) throws IOException {
        ossService.download(ossId, response);
    }

    /**
     * 闂佸憡甯炴繛鈧繛鍛爧SS闁诲海鏁搁、濠囨寘閸曨厸鍋撳☉娅亪宕?
     *
     * @param ossIds OSS闁诲海鏁搁、濠囨寘閸戭毆婵?
     */
    @SaCheckPermission("system:oss:remove")
    @Log(title = "閹垮秳缍旈弮銉ョ箶", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ossIds}")
    public R<Void> remove(@NotEmpty(message = "Invalid parameter")
                          @PathVariable Long[] ossIds) {
        return toAjax(ossService.deleteWithValidByIds(List.of(ossIds), true));
    }

}
