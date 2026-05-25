/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.part2;

/**
 *
 * @author Student
 */

    import java.util.regex.Pattern;

public class Login {
    private String username;
    private String password;
    private String cellNumber;
    private String firstName;
    private String lastName;

    // Checks if the username contains an underscore and is <= 5 characters
    public boolean checkUserName(String username) {
        return username.contains("_") && username.length() <= 5;
    }

    // Validates password complexity rules
    public boolean checkPasswordComplexity(String password) {
        boolean hasLength = password.length() >= 8;
        boolean hasCapital = Pattern.compile("[A-Z]").matcher(password).find();
        boolean hasNumber = Pattern.compile("[0-9]").matcher(password).find();
        boolean hasSpecial = Pattern.compile("[^a-zA-Z0-9]").matcher(password).find();
       
        return hasLength && hasCapital && hasNumber && hasSpecial;
    }

    // Validates South African phone numbers (+27 international code followed by 9 digits)
    public boolean checkCellPhoneNumber(String cellNumber) {
        // Matches +27 followed by exactly 9 digits (total 11 chars including '+', matching max 10 numeric digits requirement)
        String regex = "^\\+27\\d{9}$";
        return Pattern.matches(regex, cellNumber);
    }

    // Evaluates registration inputs and returns the appropriate status message
    public String registerUser(String username, String password, String cellNumber, String firstName, String lastName) {
        if (!checkUserName(username)) {
            return "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.";
        }
        if (!checkPasswordComplexity(password)) {
            return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }
        if (!checkCellPhoneNumber(cellNumber)) {
            return "Cell phone number incorrectly formatted or does not contain international code.";
        }
       
        // Save user data upon successful validation
        this.username = username;
        this.password = password;
        this.cellNumber = cellNumber;
        this.firstName = firstName;
        this.lastName = lastName;
       
        return "Username successfully captured.\nPassword successfully captured.\nCell phone number successfully added.";
    }

    // Verifies credentials match registered data
    public boolean loginUser(String loginUsername, String loginPassword) {
        if (this.username == null || this.password == null) {
            return false;
        }
        return this.username.equals(loginUsername) && this.password.equals(loginPassword);
    }

    // Returns structural confirmation text for authentication states
    public String returnLoginStatus(boolean isLoggedIn) {
        if (isLoggedIn) {
            return "Welcome " + firstName + ", " + lastName + " it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }

    // Getters for integration with the messaging loop
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
}

