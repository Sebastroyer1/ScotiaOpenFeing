package com.example.examOpenFeing;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class ExamOpenFeingApplication {

	public static void main(String[] args) {
		SpringApplication.run(ExamOpenFeingApplication.class, args);
	}

}
