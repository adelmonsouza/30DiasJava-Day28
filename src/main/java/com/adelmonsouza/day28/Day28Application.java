package com.adelmonsouza.day28;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Day 28 of #30DiasJava
 * Multi-tenancy Architecture
 * 
 * isolamento de dados e configurações por tenant
 */
@SpringBootApplication
public class Day28Application {
    public static void main(String[] args) {
        SpringApplication.run(Day28Application.class, args);
    }
}
