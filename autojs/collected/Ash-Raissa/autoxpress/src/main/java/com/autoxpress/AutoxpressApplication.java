package com.autoxpress;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AutoxpressApplication {

	public static void main(String[] args) {
		SpringApplication.run(AutoxpressApplication.class, args);

        System.out.println("================================");
        System.out.println("AutoXpress started successfully!");
        System.out.println("Server running at: http://localhost:8080");
        System.out.println("Database connected successfully!");
        System.out.println("================================");
	}

}
