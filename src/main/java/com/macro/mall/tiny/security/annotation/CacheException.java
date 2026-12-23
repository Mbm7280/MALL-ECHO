package com.macro.mall.tiny.security.annotation;

import java.lang.annotation.*;

/**
 * 缓存注解
 *
 * @author Echo
 * @date 2026-12-19 19:56:17
 */
@Documented
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface CacheException {
}
