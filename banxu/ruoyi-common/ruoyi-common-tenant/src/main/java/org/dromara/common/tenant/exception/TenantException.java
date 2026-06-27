package org.dromara.common.tenant.exception;

import org.dromara.common.core.exception.base.BaseException;

import java.io.Serial;

/**
 * 绉熸埛寮傚父绫?
 *
 * @author Lion Li
 */
public class TenantException extends BaseException {

    @Serial
    private static final long serialVersionUID = 1L;

    public TenantException(String code, Object... args) {
        super("tenant", code, args, null);
    }
}
