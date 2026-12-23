package com.macro.mall.tiny.security.component;

import org.springframework.security.access.ConfigAttribute;

import java.util.Map;

/**
 * 动态权限业务类
 *
 * @author Echo
 * @date 2026-12-19 20:18:53
 */
public interface DynamicSecurityService {
    /**
     * 加载资源ANT通配符和资源对应MAP
     *
     * @author Echo
     * @date 2026-12-19 20:19:04
     */
    Map<String, ConfigAttribute> loadDataSource();
}
