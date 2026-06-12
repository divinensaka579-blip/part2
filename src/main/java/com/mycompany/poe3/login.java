package com.mycompany.poe3;

/**
 * Handles authentication mechanics and tracks the registered user for QuickChat.
 * @author User
 */
public class login {

    private user registereduser;


    public void setRegisteredUser(user registereduser) {
        this.registereduser = registereduser;
    }
    public boolean loginUser(String username, String password) {
        if (registereduser == null) {
            return false;
        }
        
        return registereduser.getUsername().equals(username) && 
               registereduser.getPassword().equals(password);
    }

    
    public String returnLoginStatus(String username, String password) {
        if (registereduser == null) {
            return "Login Failed. No user registered on system.";
        }

        boolean isUsernameCorrect = registereduser.getUsername().equals(username);
        boolean isPasswordCorrect = registereduser.getPassword().equals(password);

        if (isUsernameCorrect && isPasswordCorrect) {
            return "A successful login status. Welcome " + registereduser.getFirstName() + " " + registereduser.getLastName() + ", it is great to see you again.";
        } else {
            return "A failed login status. Username or password incorrect, please try again.";
        }
    }
}