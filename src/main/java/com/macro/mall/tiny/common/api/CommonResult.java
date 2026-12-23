package com.macro.mall.tiny.common.api;

import lombok.Getter;

/**
 * 通用返回对象
 *
 * @author Echo
 * @date 2026-12-19 15:05:06
 */
@Getter
public class CommonResult<T> {
    private final long code;
    private final String message;
    private final T data;

    private CommonResult(long code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    /**
     * 成功返回
     *
     * @author Echo
     * @date 2026-12-19 15:22:27
     */
    public static CommonResult<Void> success() {
        return new CommonResult<>(ResultCode.SUCCESS.getCode(), ResultCode.SUCCESS.getMessage(), null);
    }

    /**
     * 成功并返回结果
     *
     * @author Echo
     * @date 2026-12-19 15:22:15
     */
    public static <T> CommonResult<T> success(T data) {
        return new CommonResult<>(ResultCode.SUCCESS.getCode(), ResultCode.SUCCESS.getMessage(), data);
    }

    /**
     * 成功并返回结果及信息
     *
     * @author Echo
     * @date 2026-12-19 15:22:06
     */
    public static <T> CommonResult<T> success(T data, String message) {
        return new CommonResult<>(ResultCode.SUCCESS.getCode(), message, data);
    }

    /**
     * 失败返回
     *
     * @author Echo
     * @date 2026-12-19 15:22:41
     */
    public static <T> CommonResult<T> failed() {
        return failed(ResultCode.FAILED);
    }

    /**
     * 失败返回-指定错误码
     *
     * @author Echo
     * @date 2026-12-19 15:23:05
     */
    public static <T> CommonResult<T> failed(IErrorCode errorCode) {
        return new CommonResult<>(errorCode.getCode(), errorCode.getMessage(), null);
    }

    /**
     * 失败返回-指定错误码及信息
     *
     * @author Echo
     * @date 2026-12-19 15:27:31
     */
    public static <T> CommonResult<T> failed(IErrorCode errorCode, String message) {
        return new CommonResult<>(errorCode.getCode(), message, null);
    }

    /**
     * 失败返回-指定信息
     *
     * @author Echo
     * @date 2026-12-19 15:27:51
     */
    public static <T> CommonResult<T> failed(String message) {
        return failed(ResultCode.FAILED, message);
    }

    /**
     * 参数验证失败返回
     *
     * @author Echo
     * @date 2026-12-19 15:28:12
     */
    public static <T> CommonResult<T> validateFailed() {
        return failed(ResultCode.VALIDATE_FAILED);
    }

    /**
     * 参数验证失败返回-指定信息
     *
     * @author Echo
     * @date 2026-12-19 15:28:34
     */
    public static <T> CommonResult<T> validateFailed(String message) {
        return new CommonResult<>(ResultCode.VALIDATE_FAILED.getCode(), message, null);
    }

    /**
     * 未登录返回
     *
     * @author Echo
     * @date 2026-12-19 15:28:58
     */
    public static <T> CommonResult<T> unauthorized() {
        return failed(ResultCode.UNAUTHORIZED);
    }

    /**
     * 未授权返回
     *
     * @author Echo
     * @date 2026-12-19 15:29:06
     */
    public static <T> CommonResult<T> forbidden() {
        return failed(ResultCode.FORBIDDEN);
    }
}
