package com.healthcare.healthcaresystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.retry.annotation.EnableRetry;

@EnableRetry
@SpringBootApplication
public class HealthcareSystemApplication {
    public static void main(String[] args) {
        SpringApplication.run(HealthcareSystemApplication.class, args);
    }
}
