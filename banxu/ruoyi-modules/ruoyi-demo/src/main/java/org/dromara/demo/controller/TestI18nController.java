package org.dromara.demo.controller;

import org.dromara.common.core.domain.R;
import org.dromara.common.core.utils.MessageUtils;
import lombok.Data;
import org.hibernate.validator.constraints.Range;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


/**
 * 娴嬭瘯鍥介檯鍖?
 *
 * @author Lion Li
 */
@Validated
@RestController
@RequestMapping("/demo/i18n")
public class TestI18nController {

    /**
     * 閫氳繃code鑾峰彇鍥介檯鍖栧唴瀹?
     * code涓?messages.properties 涓殑 key
     * <p>
     * 娴嬭瘯浣跨敤 user.register.success
     *
     * @param code 鍥介檯鍖朿ode
     */
    @GetMapping()
    public R<Void> get(String code) {
        return R.ok(MessageUtils.message(code));
    }

    /**
     * Validator 鏍￠獙鍥介檯鍖?
     * 涓嶄紶鍊?鍒嗗埆鏌ョ湅寮傚父杩斿洖
     * <p>
     * 娴嬭瘯浣跨敤 not.null
     */
    @GetMapping("/test1")
    public R<Void> test1(@NotBlank(message = "参数不合法") String str) {
        return R.ok(str);
    }

    /**
     * Bean 鏍￠獙鍥介檯鍖?
     * 涓嶄紶鍊?鍒嗗埆鏌ョ湅寮傚父杩斿洖
     * <p>
     * 娴嬭瘯浣跨敤 not.null
     */
    @GetMapping("/test2")
    public R<TestI18nBo> test2(@Validated TestI18nBo bo) {
        return R.ok(bo);
    }

    @Data
    public static class TestI18nBo {

        @NotBlank(message = "参数不合法")
        private String name;

        @NotNull(message = "参数不合法")
        @Range(min = 0, max = 100, message = "参数不合法")
        private Integer age;
    }
}
