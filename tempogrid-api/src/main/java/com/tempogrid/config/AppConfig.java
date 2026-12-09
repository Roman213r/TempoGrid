package com.tempogrid.config;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties({TempoGridProperties.class, AllocatorProperties.class})
public class AppConfig {
}