package com.college.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.college.model")  // Scans for @Component classes
public class AppConfig {
    // No code needed — annotations do everything!
}