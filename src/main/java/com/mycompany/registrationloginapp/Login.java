package com.mycompany.registrationloginapp;

public class Login {
    
    // Store user registration details
    private String registeredUsername;
    private String registeredPassword;
    private String registeredCellNumber;
    private String firstName;
    private String lastName;
    
   
    public Login() {
        this.registeredUsername = "";
        this.registeredPassword = "";
        this.registeredCellNumber = "";
        this.firstName = "";
        this.lastName = "";
    }
    
    
    public Login(String firstName, String lastName, String username, String password, String cellNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.registeredUsername = username;
        this.registeredPassword = password;
        this.registeredCellNumber = cellNumber;
    }
    
 
    public boolean checkUserName(String username) {
        // Username must contain underscore and be no more than 5 characters
        return username != null && username.contains("_") && username.length() <= 5;
    }
    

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
    
  
    public boolean checkCellPhoneNumber(String cellNumber) {
        // Regular expression for South African cell phone number
        // Format: +27 followed by 9 digits (total 12 characters including +)
        String regex = "^\\+27[0-9]{9}$";
        return cellNumber != null && cellNumber.matches(regex);
    }
    
 
    public String registerUser(String username, String password, String cellNumber) {
        boolean validUsername = checkUserName(username);
        boolean validPassword = checkPasswordComplexity(password);
        boolean validCellNumber = checkCellPhoneNumber(cellNumber);
        
        if (!validUsername) {
            return "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.";
        } else if (!validPassword) {
            return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        } else if (!validCellNumber) {
            return "Cell number is incorrectly formatted or does not contain the correct international code; please correct the number and try again.";
        } else {
            // Store the validated registration details
            this.registeredUsername = username;
            this.registeredPassword = password;
            this.registeredCellNumber = cellNumber;
            return "Cell phone number has been successfully added.";
        }
    }
    
 
    public boolean loginUser(String username, String password) {
        // Check if any user is registered
        if (registeredUsername.isEmpty()) {
            return false;
        }
        return this.registeredUsername.equals(username) && 
               this.registeredPassword.equals(password);
    }
    
  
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
