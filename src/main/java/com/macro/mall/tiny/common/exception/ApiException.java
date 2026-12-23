package com.macro.mall.tiny.common.exception;


import com.macro.mall.tiny.common.api.IErrorCode;
import lombok.Getter;

import java.util.Objects;

/**
 * API异常
 *
 * @author Echo
 * @date 2026-12-19 16:47:49
 */
@Getter
public class ApiException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    private final IErrorCode errorCode;

    public ApiException(IErrorCode errorCode) {
        super(Objects.requireNonNull(errorCode, "errorCode cannot be null").getMessage());
        this.errorCode = errorCode;
    }

    public ApiException(String message) {
        super(message);
        this.errorCode = null;
    }

    public ApiException(Throwable cause) {
        super(cause);
        this.errorCode = null;
    }

    public ApiException(String message, Throwable cause) {
        super(message, cause);
        this.errorCode = null;
    }

}
