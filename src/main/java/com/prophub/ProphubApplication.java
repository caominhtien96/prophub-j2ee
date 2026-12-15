package com.prophub;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class ProphubApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProphubApplication.class, args);
    }
}
