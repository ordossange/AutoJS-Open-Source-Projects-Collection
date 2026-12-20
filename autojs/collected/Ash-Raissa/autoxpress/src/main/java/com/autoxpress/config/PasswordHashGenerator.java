package com.autoxpress.config;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import java.util.Scanner;

public class PasswordHashGenerator {

    public static void main(String[] args) {

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter ADMIN password: ");
        String adminPassword = scanner.nextLine();

        System.out.print("Enter STOREKEEPER password: ");
        String storekeeperPassword = scanner.nextLine();

        System.out.println("\nADMIN password hash:");
        System.out.println(encoder.encode(adminPassword));

        System.out.println("\nSTOREKEEPER password hash:");
        System.out.println(encoder.encode(storekeeperPassword));

        scanner.close();
    }
}
