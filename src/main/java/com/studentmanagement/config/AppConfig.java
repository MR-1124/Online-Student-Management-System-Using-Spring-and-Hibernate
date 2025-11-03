package com.studentmanagement.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Configuration
@ComponentScan(basePackages = {
    "com.studentmanagement.dao",
    "com.studentmanagement.service",
    "com.studentmanagement.controller"
})
@Import(DatabaseConfig.class)
public class AppConfig {
    // Main application configuration
}