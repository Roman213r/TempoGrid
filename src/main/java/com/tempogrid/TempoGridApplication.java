package com.tempogrid;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class TempoGridApplication {

    public static void main(String[] args) {
        SpringApplication.run(TempoGridApplication.class, args);
    }
}