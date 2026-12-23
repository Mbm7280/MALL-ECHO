package com.macro.mall.tiny.config;

import com.macro.mall.tiny.common.config.BaseRedisConfig;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Configuration;

/**
 * Redis配置类
 *
 * @author Echo
 * @date 2026-12-19 19:49:21
 */
@EnableCaching
@Configuration
public class RedisConfig extends BaseRedisConfig {

}
