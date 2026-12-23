package com.macro.mall.tiny.security.component;

import cn.hutool.core.util.URLUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.ConfigAttribute;
import org.springframework.security.web.FilterInvocation;
import org.springframework.security.web.access.intercept.FilterInvocationSecurityMetadataSource;
import org.springframework.util.AntPathMatcher;
import org.springframework.util.PathMatcher;

import javax.annotation.PostConstruct;
import java.util.*;

/**
 * 动态权限数据源
 *
 * @author Echo
 * @date 2026-12-19 20:12:55
 */
public class DynamicSecurityMetadataSource implements FilterInvocationSecurityMetadataSource {

    private volatile Map<String, ConfigAttribute> configAttributeMap = Collections.emptyMap();
    @Autowired
    private DynamicSecurityService dynamicSecurityService;
    private final PathMatcher pathMatcher = new AntPathMatcher();

    @PostConstruct
    public void loadDataSource() {
        Map<String, ConfigAttribute> newMap = configAttributeMap = dynamicSecurityService.loadDataSource();
        configAttributeMap = Collections.unmodifiableMap(
                new HashMap<>(newMap));
    }

    public void clearDataSource() {
        configAttributeMap = null;
    }

    @Override
    public Collection<ConfigAttribute> getAttributes(Object o) throws IllegalArgumentException {
        if (configAttributeMap == null) this.loadDataSource();
        List<ConfigAttribute> configAttributes = new ArrayList<>();
        //获取当前访问的路径
        String url = ((FilterInvocation) o).getRequestUrl();
        String path = URLUtil.getPath(url);
        //获取访问该路径所需资源
        for (String pattern : configAttributeMap.keySet()) {
            if (pathMatcher.match(pattern, path)) {
                configAttributes.add(configAttributeMap.get(pattern));
            }
        }
        // 未设置操作请求权限，返回空集合
        return configAttributes;
    }

    @Override
    public Collection<ConfigAttribute> getAllConfigAttributes() {
        return configAttributeMap == null
                ? Collections.emptyList()
                : new HashSet<>(configAttributeMap.values());
    }

    @Override
    public boolean supports(Class<?> aClass) {
        return true;
    }

}
