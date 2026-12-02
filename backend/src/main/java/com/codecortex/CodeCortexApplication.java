package com.codecortex;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class CodeCortexApplication {
    public static void main(String[] args) {
        SpringApplication.run(CodeCortexApplication.class, args);
    }
}