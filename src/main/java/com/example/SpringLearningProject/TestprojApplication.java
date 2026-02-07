package com.example.SpringLearningProject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@ComponentScan(basePackages = {"com.example.SpringLearningProject.exception",
								"com.example.SpringLearningProject.controller",
								"com.example.SpringLearningProject.config",
								"com.example.SpringLearningProject.security",
								"com.example.SpringLearningProject",})
@EntityScan(basePackages = "com.example.SpringLearningProject.entity")
@EnableJpaRepositories(basePackages = "com.example.SpringLearningProject.repository")
@EnableAutoConfiguration
@SpringBootApplication
public class TestprojApplication {

	public static void main(String[] args) {
		SpringApplication.run(TestprojApplication.class, args);
	}
}
