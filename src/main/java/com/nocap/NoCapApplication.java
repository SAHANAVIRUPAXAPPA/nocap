package com.nocap;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan(basePackages = "com.nocap")
@EnableJpaRepositories(basePackages = "com.nocap")
public class NoCapApplication {

    public static void main(String[] args) {
        SpringApplication.run(NoCapApplication.class, args);
    }
}
