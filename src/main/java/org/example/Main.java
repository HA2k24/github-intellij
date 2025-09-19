package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Login loginSystem = new Login();

        System.out.println("=== Chat App Registration ===");
        // Get user details
        System.out.print("Enter your first name: ");
        String firstName = scanner.nextLine();

        System.out.print("Enter your last name: ");
        String lastName = scanner.nextLine();

        System.out.print("Enter your username (must contain _ and be ≤5 chars): ");
        String username = scanner.nextLine();

        System.out.print("Enter your password (must be ≥8 chars, with capital, number, and special char): ");
        String password = scanner.nextLine();

        System.out.print("Enter your cell phone number (with international code, e.g., +27123456789): ");
        String cellPhone = scanner.nextLine();

        // Register user
        String registrationResult = loginSystem.registerUser(firstName, lastName, username, password, cellPhone);
        System.out.println("\nRegistration Result:");
        System.out.println(registrationResult);

        // If registration was successful, proceed to login
        if (loginSystem.isRegistered()) {
            System.out.println("\n=== Login ===");

            System.out.print("Enter username: ");
            String inputUsername = scanner.nextLine();

            System.out.print("Enter password: ");
            String inputPassword = scanner.nextLine();

            // Attempt login
            String loginStatus = loginSystem.returnLoginStatus(inputUsername, inputPassword);
            System.out.println("\nLogin Result:");
            System.out.println(loginStatus);
        }

        scanner.close();
    }
}