/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.registrationloginapp;


import java.util.Scanner;

/**
 * Main entry point for the Registration and Login application.
 * Displays a menu and routes the user to the correct feature.
 */
public class Main {

    static Scanner scanner = new Scanner(System.in);
    static Login currentUser = null; // holds the registered user across sessions

    public static void main(String[] args) {
        int choice = 0;

        do {
            printMenu();
            System.out.print("Enter your choice: ");

            // Handle non-integer input gracefully
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine(); // consume leftover newline
            } else {
                scanner.nextLine(); // discard invalid input
                System.out.println("\nInvalid input. Please enter 1, 2, or 3.\n");
                continue;
            }

            switch (choice) {
                case 1:
                    showRegistrationWindow();
                    break;
                case 2:
                    showLoginWindow();
                    break;
                case 3:
                    System.out.println("\nThank you for using the system. Goodbye!");
                    break;
                default:
                    System.out.println("\nInvalid choice. Please select 1, 2, or 3.\n");
            }

        } while (choice != 3);

        scanner.close();
    }

    // ─────────────────────────────────────────────────────────────
    // Prints the main menu
    // ─────────────────────────────────────────────────────────────
    private static void printMenu() {

        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.println("3. Exit");

    }

    // ─────────────────────────────────────────────────────────────
    // Registration Window with Real-time Validation
    // ─────────────────────────────────────────────────────────────
    private static void showRegistrationWindow() {
        System.out.println("\n=== REGISTRATION ===");
        System.out.println();

        // Get First Name (no validation needed)
        System.out.print("First Name      : ");
        String firstName = scanner.nextLine();

        // Get Last Name (no validation needed)
        System.out.print("Last Name       : ");
        String lastName = scanner.nextLine();

        // Get and validate Username immediately
        String username = "";
        boolean validUsername = false;
        do {
            System.out.print("Username (must contain '_' and max 5 chars): ");
            username = scanner.nextLine();
            
            if (currentUser != null && currentUser.checkUserName(username)) {
                // Check if username is valid format
                if (currentUser.checkUserName(username)) {
                    System.out.println("Username successfully captured.");
                    validUsername = true;
                }
            } else {
                // Create temporary Login object for validation if currentUser is null
                Login tempLogin = new Login();
                if (tempLogin.checkUserName(username)) {
                    System.out.println("Username successfully captured.");
                    validUsername = true;
                } else {
                    System.out.println("Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.");
                }
            }
        } while (!validUsername);

        // Get and validate Password immediately
        String password = "";
        boolean validPassword = false;
        do {
            System.out.println("Password Requirements,At least 8 characters long,Contains a capital letter,Contains a number,Contains a special character (e.g., !@#$%^&*)");
            System.out.print("Password: ");
            password = scanner.nextLine();
            
            Login tempLogin = new Login();
            if (tempLogin.checkPasswordComplexity(password)) {
                System.out.println("Password successfully captured.");
                validPassword = true;
            } else {
                System.out.println("Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.");
            }
        } while (!validPassword);

        // Get and validate Cell Phone Number immediately
        String cellPhone = "";
        boolean validCellPhone = false;
        do {
            System.out.print("\nCell Phone Number (format: +27 followed by 9 digits, e.g., +27831234567): ");
            cellPhone = scanner.nextLine();
            
            Login tempLogin = new Login();
            if (tempLogin.checkCellPhoneNumber(cellPhone)) {
                System.out.println("Cell phone number successfully added.");
                validCellPhone = true;
            } else {
                System.out.println("Cell number is incorrectly formatted or does not contain an international code; please correct the number and try again.");
            }
        } while (!validCellPhone);

        // All fields are valid, create the user
        currentUser = new Login(firstName, lastName, username, password, cellPhone);
        
        System.out.println("\n? Registration completed successfully!");
        System.out.println("Your account has been created.\n");
    }

    // ─────────────────────────────────────────────────────────────
    // Login Window
    // ─────────────────────────────────────────────────────────────
    private static void showLoginWindow() {
        System.out.println("\n=== LOGIN ===");
        System.out.println();

        // Check if anyone has registered yet
        if (currentUser == null) {
            System.out.println("No account found. Please register first.\n");
            return;
        }

        String loginUsername = "";
        String loginPassword = "";
        boolean loginSuccess = false;
        int attempts = 0;
        final int MAX_ATTEMPTS = 3;

        do {
            if (attempts > 0) {
                System.out.println("\n⚠️  Invalid credentials. Attempts remaining: " + (MAX_ATTEMPTS - attempts));
            }
            
            System.out.print("Username : ");
            loginUsername = scanner.nextLine();

            System.out.print("Password : ");
            loginPassword = scanner.nextLine();

            if (currentUser.loginUser(loginUsername, loginPassword)) {
                loginSuccess = true;
                String status = currentUser.returnLoginStatus(loginUsername, loginPassword);
                System.out.println("\n✅ " + status + "\n");
            } else {
                attempts++;
                if (attempts >= MAX_ATTEMPTS) {
                    System.out.println("\n Too many failed attempts. Please contact support.\n");
                    return;
                }
            }
        } while (!loginSuccess);
    }
}