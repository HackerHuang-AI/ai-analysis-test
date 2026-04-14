package com.example.aianalysistest.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

/**
 * @Description: 环境配置类
 * @ProjectName: ai-analysis-test
 * @Package: com.example.aianalysistest.config
 * @ClassName: EnvironmentConfig
 * @Author: HUANGcong
 * @Date: Created in 17:13 2026/4/12
 * @Version: 1.0
 * @Modified By: HuangCong
 */
@Configuration
@PropertySource(value = "classpath:${app.config.dir}/application.properties", ignoreResourceNotFound = false)
public class EnvironmentConfig {

    @Value("${spring.profiles.active}")
    private String activeProfile;

    public String getActiveProfile() {
        return activeProfile;
    }
}
