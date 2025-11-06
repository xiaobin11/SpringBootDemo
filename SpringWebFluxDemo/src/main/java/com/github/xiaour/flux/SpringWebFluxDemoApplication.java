package com.github.xiaour.flux;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringWebFluxDemoApplication {

    public static void main(String[] args) {
        System.out.println("Application starting...");
        SpringApplication.run(SpringWebFluxDemoApplication.class, args);
    }

}
