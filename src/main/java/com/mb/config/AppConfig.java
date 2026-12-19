package com.mb.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

import com.mb.aspect.ApiLoggingAspect;

@EnableAspectJAutoProxy
@Configuration
public class AppConfig {

    @Bean
    public ApiLoggingAspect apiLoggingAspect() {
        return new ApiLoggingAspect();
    }
}
