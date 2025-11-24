package com.hank.ms.common.core.config;

import com.hank.ms.common.core.handler.GlobalExceptionHandler;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;

/**
 * Core 模块自动配置
 */
@AutoConfiguration
@Import({ GlobalExceptionHandler.class })
public class CoreAutoConfiguration {

}
