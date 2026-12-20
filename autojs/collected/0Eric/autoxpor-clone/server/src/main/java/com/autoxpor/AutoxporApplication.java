package com.autoxpor;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Autoxpor Clone - Spring Boot entry point.
 * MyBatis mappers are discovered via their own @Mapper annotations.
 */
@SpringBootApplication
public class AutoxporApplication {

    public static void main(String[] args) {
        SpringApplication.run(AutoxporApplication.class, args);
    }
}
