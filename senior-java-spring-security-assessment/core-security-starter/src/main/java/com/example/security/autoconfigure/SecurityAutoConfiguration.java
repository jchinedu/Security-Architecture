package com.example.security.autoconfigure;

import com.example.security.config.SecurityBeansConfig;
import com.example.security.config.SecurityStarterProperties;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Import;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

@AutoConfiguration
@ConditionalOnClass(AuthenticationManager.class)
@EnableMethodSecurity
@EnableConfigurationProperties(SecurityStarterProperties.class)
@Import(SecurityBeansConfig.class)
public class SecurityAutoConfiguration {
}
