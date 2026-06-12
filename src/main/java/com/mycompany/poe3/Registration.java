/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.poe3;

/**
 *
 * @author Student
 */


import java.util.regex.Pattern;
public class Registration {

   
    public String registerUser(String firstName, String lastName, String username, String password, String cellphone) {
        
        if (username == null || username.isEmpty() || password == null || password.isEmpty()) {
            return "Username or password cannot be empty.";
        }
       
        if (!username.contains("_") || username.length() > 5) {
            return "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than 5 characters in length.";
        }
        
        if (!checkPasswordComplexity(password)) {
            return "Password is not correctly formatted, please ensure that the password contains at least 8 characters, a capital letter, a number and a special character.";
        }
       
        if (!checkPhoneNumber(cellphone)) {
            return "Cellphone number is incorrectly formatted. It must start with +27 and contain 9 trailing digits.";
        }
        return "The user has successfully registered";
    }


    public boolean checkPasswordComplexity(String password) {
        if (password.length() < 8) return false;
        
        boolean hasUpper = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;
        
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasUpper = true;
            else if (Character.isDigit(c)) hasDigit = true;
            else if (!Character.isLetterOrDigit(c)) hasSpecial = true;
        }
        
        return hasUpper && hasDigit && hasSpecial;
    }

   
    public boolean checkPhoneNumber(String cellphone) {
        if (cellphone == null) return false;
        return Pattern.matches("^\\+27\\d{9}$", cellphone);
    }
}
