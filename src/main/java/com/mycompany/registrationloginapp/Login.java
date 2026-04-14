package com.mycompany.registrationloginapp;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 * Login class for user registration and authentication
 * 
 * @author Student Name
 * @version 1.0
 * @date 2026-04-14
 * Reference: Based on assignment specifications for registration and login feature
 */
/**
 * Login class for user registration and authentication
 * 
 * @author Student Name
 * @version 1.0
 * @date 2026-04-14
 * Reference: Based on assignment specifications for registration and login feature
 */
public class Login {
    
    // Store user registration details
    private String registeredUsername;
    private String registeredPassword;
    private String registeredCellNumber;
    private String firstName;
    private String lastName;
    
    /**
     * Default constructor
     */
    public Login() {
        this.registeredUsername = "";
        this.registeredPassword = "";
        this.registeredCellNumber = "";
        this.firstName = "";
        this.lastName = "";
    }
    
    /**
     * Parameterized constructor
     * @param firstName user's first name
     * @param lastName user's last name
     * @param username user's chosen username
     * @param password user's chosen password
     * @param cellNumber user's cell phone number
     */
    public Login(String firstName, String lastName, String username, String password, String cellNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.registeredUsername = username;
        this.registeredPassword = password;
        this.registeredCellNumber = cellNumber;
    }
    
    /**
     * Checks if username contains an underscore and is no more than 5 characters
     * @param username the username to validate
     * @return true if valid, false otherwise
     */
    public boolean checkUserName(String username) {
        // Username must contain underscore and be no more than 5 characters
        return username != null && username.contains("_") && username.length() <= 5;
    }
    
    /**
     * Checks if password meets complexity requirements:
     * - At least 8 characters long
     * - Contains a capital letter
     * - Contains a number
     * - Contains a special character
     * @param password the password to validate
     * @return true if valid, false otherwise
     */
    public boolean checkPasswordComplexity(String password) {
        if (password == null || password.length() < 8) {
            return false;
        }
        
        boolean hasCapital = false;
        boolean hasNumber = false;
        boolean hasSpecial = false;
        
        // Check each character in password
        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            if (Character.isUpperCase(c)) {
                hasCapital = true;
            } else if (Character.isDigit(c)) {
                hasNumber = true;
            } else if (!Character.isLetterOrDigit(c)) {
                hasSpecial = true;
            }
        }
        
        return hasCapital && hasNumber && hasSpecial;
    }
    
    /**
     * Checks if cell phone number contains international country code (+27 for South Africa)
     * and is no more than 10 characters after the country code
     * Reference: Regular expression based on South African international format
     * @param cellNumber the cell phone number to validate
     * @return true if valid, false otherwise
     */
    public boolean checkCellPhoneNumber(String cellNumber) {
        // Regular expression for South African cell phone number
        // Format: +27 followed by 9 digits (total 12 characters including +)
        String regex = "^\\+27[0-9]{9}$";
        return cellNumber != null && cellNumber.matches(regex);
    }
    
    /**
     * Registers a user with username, password, and cell number
     * @param username the username to register
     * @param password the password to register
     * @param cellNumber the cell number to register
     * @return registration status message
     */
    public String registerUser(String username, String password, String cellNumber) {
        boolean validUsername = checkUserName(username);
        boolean validPassword = checkPasswordComplexity(password);
        boolean validCellNumber = checkCellPhoneNumber(cellNumber);
        
        if (!validUsername) {
            return "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.";
        } else if (!validPassword) {
            return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        } else if (!validCellNumber) {
            return "Cell number is incorrectly formatted or does not contain an international code; please correct the number and try again.";
        } else {
            // Store the validated registration details
            this.registeredUsername = username;
            this.registeredPassword = password;
            this.registeredCellNumber = cellNumber;
            return "Cell phone number successfully added.";
        }
    }
    
    /**
     * Verifies if login details match stored registration details
     * @param username the entered username
     * @param password the entered password
     * @return true if credentials match, false otherwise
     */
    public boolean loginUser(String username, String password) {
        // Check if any user is registered
        if (registeredUsername.isEmpty()) {
            return false;
        }
        return this.registeredUsername.equals(username) && 
               this.registeredPassword.equals(password);
    }
    
    /**
     * Returns login status message based on authentication result
     * @param username the entered username
     * @param password the entered password
     * @return login status message
     */
    public String returnLoginStatus(String username, String password) {
        if (loginUser(username, password)) {
            return "Welcome " + firstName + ", " + lastName + " it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }
    
    // Getters and Setters
    public String getRegisteredUsername() {
        return registeredUsername;
    }
    
    public void setRegisteredUsername(String registeredUsername) {
        this.registeredUsername = registeredUsername;
    }
    
    public String getRegisteredPassword() {
        return registeredPassword;
    }
    
    public void setRegisteredPassword(String registeredPassword) {
        this.registeredPassword = registeredPassword;
    }
    
    public String getRegisteredCellNumber() {
        return registeredCellNumber;
    }
    
    public void setRegisteredCellNumber(String registeredCellNumber) {
        this.registeredCellNumber = registeredCellNumber;
    }
    
    public String getFirstName() {
        return firstName;
    }
    
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    
    public String getLastName() {
        return lastName;
    }
    
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
}