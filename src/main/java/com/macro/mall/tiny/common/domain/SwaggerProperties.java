package com.macro.mall.tiny.common.domain;

import lombok.Builder;
import lombok.Data;
import org.springframework.validation.annotation.Validated;

import javax.validation.constraints.NotBlank;

/**
 * Swagger参数配置
 *
 * @author Echo
 * @date 2026-12-19 16:18:56
 */
@Data
@Builder
@Validated
public class SwaggerProperties {
    /**
     * API文档生成基础路径
     */
    @NotBlank
    private String apiBasePackage;
    /**
     * 是否要启用登录认证
     */
    private boolean enableSecurity;
    /**
     * 文档标题
     */
    @NotBlank
    private String title;
    /**
     * 文档描述
     */
    private String description;
    /**
     * 文档版本
     */
    @NotBlank
    private String version;
    /**
     * 文档联系人姓名
     */
    private String contactName;
    /**
     * 文档联系人网址
     */
    private String contactUrl;
    /**
     * 文档联系人邮箱
     */
    private String contactEmail;
}
