package com.example.SpringLearningProject.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ConfigurationProperties
@PropertySource(value = "file:{confpath}/config/application-{env}.properties")
public class ApplicationConfig {


}
