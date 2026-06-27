package org.dromara.demo.controller;

import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.mail.utils.MailUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.File;
import java.util.Arrays;


/**
 * 閭欢鍙戦€佹渚?
 *
 * @author Michelle.Chung
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/demo/mail")
public class MailSendController {

    /**
     * 鍙戦€侀偖浠?
     *
     * @param to      鎺ユ敹浜?
     * @param subject 鏍囬
     * @param text    鍐呭
     */
    @GetMapping("/sendSimpleMessage")
    public R<Void> sendSimpleMessage(String to, String subject, String text) {
        MailUtils.sendText(to, subject, text);
        return R.ok();
    }

    /**
     * 鍙戦€侀偖浠讹紙甯﹂檮浠讹級
     *
     * @param to       鎺ユ敹浜?
     * @param subject  鏍囬
     * @param text     鍐呭
     */
    @GetMapping("/sendMessageWithAttachment")
    public R<Void> sendMessageWithAttachment(String to, String subject, String text) {
        // 闄勪欢璺緞 绂佹鍓嶇浼犻€?鏈変换鎰忚鍙栫郴缁熸枃浠堕闄?
        MailUtils.sendText(to, subject, text, new File("/xxx/xxx"));
        return R.ok();
    }

    /**
     * 鍙戦€侀偖浠讹紙澶氶檮浠讹級
     *
     * @param to       鎺ユ敹浜?
     * @param subject  鏍囬
     * @param text     鍐呭
     */
    @GetMapping("/sendMessageWithAttachments")
    public R<Void> sendMessageWithAttachments(String to, String subject, String text) {
        // 闄勪欢璺緞 绂佹鍓嶇浼犻€?鏈変换鎰忚鍙栫郴缁熸枃浠堕闄?
        String[] paths = new String[]{"/xxx/xxx", "/xxx/xxx"};
        File[] array = Arrays.stream(paths).map(File::new).toArray(File[]::new);
        MailUtils.sendText(to, subject, text, array);
        return R.ok();
    }

}
