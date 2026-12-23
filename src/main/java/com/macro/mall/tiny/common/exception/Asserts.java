package com.macro.mall.tiny.common.exception;


import com.macro.mall.tiny.common.api.IErrorCode;

/**
 * 断言处理类
 *
 * @author Echo
 * @date 2026-12-19 16:56:20
 */
public class Asserts {

    private Asserts() {
    }

    public static void fail(String message) {
        throw new ApiException(message);
    }

    public static void fail(IErrorCode errorCode) {
        throw new ApiException(errorCode);
    }

    public static void isNull(Object object, String message) {
        if (object == null) {
            fail(message);
        }
    }

    public static void notNull(Object object, String message) {
        if (object != null) {
            fail(message);
        }
    }
}
