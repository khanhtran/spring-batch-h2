package com.example.spring_batch_h2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class SpringBatchH2Application {

	public static void main(String[] args) {
		SpringApplication.run(SpringBatchH2Application.class, args);
	}

}
