package com.macro.mall.tiny.common.api;

import lombok.Getter;

/**
 * Api操作码
 *
 * @author Echo
 * @date 2026-12-19 15:38:44
 */
@Getter
public enum ResultCode implements IErrorCode {
    SUCCESS(200, "操作成功"),
    FAILED(500, "操作失败"),
    VALIDATE_FAILED(400, "参数检验失败"),
    UNAUTHORIZED(401, "暂未登录或 Token 已过期"),
    FORBIDDEN(403, "没有相关权限");
    private final long code;
    private final String message;

    ResultCode(long code, String message) {
        this.code = code;
        this.message = message;
    }

}
