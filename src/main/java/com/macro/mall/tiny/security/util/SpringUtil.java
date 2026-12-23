package com.macro.mall.tiny.security.util;

import lombok.Getter;
import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

/**
 * Spring工具类
 *
 * @author Echo
 * @date 2026-12-19 20:33:02
 */
@Component
public class SpringUtil implements ApplicationContextAware {

    // 获取applicationContext
    @Getter
    private static volatile ApplicationContext applicationContext;

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        if (SpringUtil.applicationContext == null) {
            SpringUtil.applicationContext = applicationContext;
        }
    }

    // 通过name获取Bean
    public static Object getBean(String name) {
        return getContext().getBean(name);
    }

    // 通过class获取Bean
    public static <T> T getBean(Class<T> clazz) {
        return getContext().getBean(clazz);
    }

    // 通过name,以及Clazz返回指定的Bean
    public static <T> T getBean(String name, Class<T> clazz) {
        return getContext().getBean(name, clazz);
    }

    private static ApplicationContext getContext() {
        if (applicationContext == null) {
            throw new IllegalStateException(
                    "Spring ApplicationContext 尚未初始化"
            );
        }
        return applicationContext;
    }

}
