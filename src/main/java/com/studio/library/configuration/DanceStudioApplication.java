package com.studio.library.configuration;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@EntityScan("com.studio.library")
@EnableJpaRepositories(basePackages = "com.studio.library")
@SpringBootApplication(scanBasePackages =
		"com.studio.library")

public class DanceStudioApplication {

	public static void main(String[] args) {
		SpringApplication.run(DanceStudioApplication.class, args);
	}

}
