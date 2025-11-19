package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.thymeleaf.spring6.SpringTemplateEngine;

@Configuration
@ComponentScan(basePackages = "com.example.demo")
public class WebConfig implements WebMvcConfigurer{

    @Bean
    public SpringTemplateEngine templateEngine() {
        
    }
    
}

