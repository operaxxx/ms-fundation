package com.hank.ms.common.security.config;

import cn.dev33.satoken.stp.StpInterface;
import com.hank.ms.common.security.service.DefaultStpInterfaceImpl;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;

/**
 * Security 自动配置
 */
@AutoConfiguration
public class SecurityAutoConfiguration {

    /**
     * 默认的权限接口实现，如果业务服务没有自定义，则使用此默认实现
     */
    @Bean
    @ConditionalOnMissingBean(StpInterface.class)
    public StpInterface stpInterface() {
        return new DefaultStpInterfaceImpl();
    }
}
