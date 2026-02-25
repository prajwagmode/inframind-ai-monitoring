package com.inframind;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@EnableAsync
@SpringBootApplication
public class InframindApplication {

	public static void main(String[] args) {
		SpringApplication.run(InframindApplication.class, args);
	}

}
