package com.ecom.selfwise;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {"com.ecom.selfwise", "com.selfwise"})
@EnableJpaRepositories(basePackages = "com.selfwise.repository")
@EntityScan(basePackages = "com.selfwise.model")
public class SelfwiseApplication {
    public static void main(String[] args) {
        SpringApplication.run(SelfwiseApplication.class, args);
    }
}
