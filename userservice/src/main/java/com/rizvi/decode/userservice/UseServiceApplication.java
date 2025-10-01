package com.rizvi.decode.userservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories("com.rizvi.decode.userservice")
@ComponentScan(basePackages = "com.rizvi.decode.userservice")
public class UseServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(UseServiceApplication.class, args);
	}

}
