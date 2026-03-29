package com.example.security.config;

import com.example.security.exception.JwtAccessDeniedHandler;
import com.example.security.exception.JwtAuthenticationEntryPoint;
import com.example.security.filter.JwtAuthenticationFilter;
import com.example.security.jwt.JwtTokenService;
import com.example.security.logging.RequestLoggingFilter;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.UserDetailsService;

@Configuration(proxyBeanMethods = false)
public class SecurityBeansConfig {

    @Bean
    @ConditionalOnMissingBean
    public JwtTokenService jwtTokenService(SecurityStarterProperties properties) {
        return new JwtTokenService(properties);
    }

    @Bean
    @ConditionalOnMissingBean
    public JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint(ObjectMapper objectMapper) {
        return new JwtAuthenticationEntryPoint(objectMapper);
    }

    @Bean
    @ConditionalOnMissingBean
    public JwtAccessDeniedHandler jwtAccessDeniedHandler(ObjectMapper objectMapper) {
        return new JwtAccessDeniedHandler(objectMapper);
    }

    @Bean
    @ConditionalOnMissingBean
    public JwtAuthenticationFilter jwtAuthenticationFilter(
            JwtTokenService jwtTokenService,
            UserDetailsService userDetailsService,
            SecurityStarterProperties properties
    ) {
        return new JwtAuthenticationFilter(jwtTokenService, userDetailsService, properties);
    }

    @Bean
    @ConditionalOnMissingBean
    public RequestLoggingFilter requestLoggingFilter() {
        return new RequestLoggingFilter();
    }
}
