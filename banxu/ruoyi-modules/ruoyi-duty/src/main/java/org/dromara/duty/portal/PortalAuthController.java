package org.dromara.duty.portal;

import cn.dev33.satoken.annotation.SaIgnore;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.duty.domain.DutyPortalAccount;
import org.dromara.duty.service.IDutyPortalService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@SaIgnore
@RequiredArgsConstructor
@RestController
@RequestMapping("/portal/auth")
public class PortalAuthController {

    private final IDutyPortalService portalService;

    @PostMapping("/login")
    public R<Map<String, Object>> login(@RequestBody PortalLoginBody body) {
        return R.ok(portalService.login(body.getTenantId(), body.getUsername(), body.getPassword()));
    }

    @PostMapping("/logout")
    public R<Void> logout(@RequestHeader("Portal-Token") String token) {
        portalService.logout(token);
        return R.ok();
    }

    @GetMapping("/profile")
    public R<DutyPortalAccount> profile(@RequestHeader("Portal-Token") String token) {
        DutyPortalAccount account = portalService.profile(token);
        account.setPassword(null);
        return R.ok(account);
    }

    @Data
    public static class PortalLoginBody {
        private String tenantId;
        private String username;
        private String password;
    }
}
