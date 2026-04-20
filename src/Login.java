/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Student
 */
public class Login {
    
    // Data storage
    private String savedUsername;
    private String savedPassword;
    private String firstName;
    private String lastName;

    // 1. Check if the username is valid
    public boolean checkUserName(String username) {
        return username.contains("_") && username.length() <= 5;
    }

    // 2. Check if the password is complex enough
    public boolean checkPasswordComplexity(String password) {
        boolean hasCap = false, hasNum = false, hasSpec = false;
        
        if (password.length() >= 8) {
            for (int i = 0; i < password.length(); i++) {
                char c = password.charAt(i);
                if (Character.isUpperCase(c)) hasCap = true;
                if (Character.isDigit(c)) hasNum = true;
                if (!Character.isLetterOrDigit(c)) hasSpec = true;
            }
        }
        return hasCap && hasNum && hasSpec;
    }

    // 3. Check South African cell phone number
    public boolean checkCellPhoneNumber(String cellNumber) {
        // This Regex checks for international code (+27) and length
        String regex = "^\\+27[0-9]{9}$";
        return cellNumber.matches(regex);
    }
    // 4. This method checks if the login attempt matches the registered data
    public boolean loginUser(String username, String password) {
        // It returns true ONLY if both match exactly
        return username.equals(savedUsername) && password.equals(savedPassword);
    }

    // 5. This method returns the specific welcome or error message
    public String returnLoginStatus(boolean isLoggedIn) {
        if (isLoggedIn) {
            // Success message uses the user's first and last name
            return "Welcome " + firstName + ", " + lastName + " it is great to see you again.";
        } else {
            // Failure message
            return "Username or password incorrect, please try again.";
        }
    }

    public String registerUser(String user, String pass, String fName, String lName) {
    if (!checkUserName(user)) {
        return "Username is not correctly formatted...";
    } else if (!checkPasswordComplexity(pass)) {
        return "Password is not correctly formatted...";
    } else {
        // Success! Save the info for login later
        this.savedUsername = user;
        this.savedPassword = pass;
        this.firstName = fName;
        this.lastName = lName;
        return "The two registration conditions have been met";
    }
}

} 