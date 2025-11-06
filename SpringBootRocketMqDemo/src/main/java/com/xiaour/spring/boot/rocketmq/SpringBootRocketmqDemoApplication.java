package com.xiaour.spring.boot.rocketmq;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringBootRocketmqDemoApplication {

	public static void main(String[] args) {
		System.out.println("Application starting...");
		SpringApplication.run(SpringBootRocketmqDemoApplication.class, args);
	}
}
