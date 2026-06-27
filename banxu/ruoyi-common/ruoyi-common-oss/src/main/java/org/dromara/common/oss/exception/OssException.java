package org.dromara.common.oss.exception;

import java.io.Serial;

/**
 * OSS寮傚父绫?
 *
 * @author Lion Li
 */
public class OssException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = 1L;

    public OssException(String msg) {
        super(msg);
    }

}
