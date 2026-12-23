package com.macro.mall.tiny.common.exception;

import com.macro.mall.tiny.common.api.CommonResult;
import org.springframework.validation.BindException;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 全局异常处理
 *
 * @author Echo
 * @date 2026-12-19 16:59:46
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(value = ApiException.class)
    public CommonResult<?> handle(ApiException e) {
        if (e.getErrorCode() != null) {
            return CommonResult.failed(e.getErrorCode());
        }
        return CommonResult.failed(e.getMessage());
    }

    @ExceptionHandler(value = MethodArgumentNotValidException.class)
    public CommonResult<?> handleValidException(MethodArgumentNotValidException e) {
        return handleBindingResult(e.getBindingResult());
    }

    @ExceptionHandler(value = BindException.class)
    public CommonResult<?> handleValidException(BindException e) {
        return handleBindingResult(e.getBindingResult());
    }

    /**
     * 统一处理参数校验结果
     *
     * @author Echo
     * @date 2026-12-19 17:04:27
     */
    private CommonResult<?> handleBindingResult(BindingResult bindingResult) {
        List<String> errors = bindingResult.getAllErrors()
                .stream()
                .map(error -> {
                    if (error instanceof FieldError) {
                        FieldError fieldError = (FieldError) error;
                        return fieldError.getField()
                                + fieldError.getDefaultMessage();
                    }
                    return error.getDefaultMessage();
                })
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
        String message = errors.isEmpty()
                ? "参数校验失败"
                : String.join("; ", errors);

        return CommonResult.validateFailed(message);
    }
}
