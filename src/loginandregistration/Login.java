package loginandregistration;

import java.util.regex.Pattern;
import java.util.regex.Matcher;


public class Login {
    private String username;
    private String password;
    private String cellPhoneNumber;
    private String firstName;
    private String lastName;
    
    // Constructor
    public Login(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }
    
    /**
     * Checks if username contains underscore and is no more than 5 characters
     */
    public boolean checkUserName(String username) {
        return username.contains("_") && username.length() <= 5;
    }
    
    /**
     * Checks password complexity requirements
     * AI-assisted regex pattern for password validation
     */
    public boolean checkPasswordComplexity(String password) {
        // Regex pattern: at least 8 chars, one capital, one number, one special character
        String passwordPattern = "^(?=.*[A-Z])(?=.*[0-9])(?=.*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>\\/?]).{8,}$";
        Pattern pattern = Pattern.compile(passwordPattern);
        Matcher matcher = pattern.matcher(password);
        return matcher.matches();
    }
    
    /**
     * Checks South African cell phone number format with international code
     * AI-assisted regex pattern for SA phone numbers
     */
    public boolean checkCellPhoneNumber(String cellPhoneNumber) {
        // Regex for South African numbers: +27 followed by 9 digits
        String phonePattern = "^\\+27[0-9]{9}$";
        Pattern pattern = Pattern.compile(phonePattern);
        Matcher matcher = pattern.matcher(cellPhoneNumber);
        return matcher.matches();
    }
    
    /**
     * Registers user with validation messages
     */
    public String registerUser(String username, String password, String cellPhoneNumber) {
        boolean isUsernameValid = checkUserName(username);
        boolean isPasswordValid = checkPasswordComplexity(password);
        boolean isPhoneValid = checkCellPhoneNumber(cellPhoneNumber);
        
        if (!isUsernameValid) {
            return "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.";
        }
        
        if (!isPasswordValid) {
            return "Password is not correctly formatted, please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }
        
        if (!isPhoneValid) {
            return "Cell phone number incorrectly formatted or does not contain international code.";
        }
        
        // Store the credentials
        this.username = username;
        this.password = password;
        this.cellPhoneNumber = cellPhoneNumber;
        
        return "Username successfully captured.\nPassword successfully captured.\nCell phone number successfully added.\nUser registered successfully!";
    }
    
    /**
     * Verifies login credentials
     */
    public boolean loginUser(String enteredUsername, String enteredPassword) {
        return enteredUsername.equals(this.username) && enteredPassword.equals(this.password);
    }
    
    /**
     * Returns login status message
     */
    public String returnLoginStatus(String enteredUsername, String enteredPassword) {
        boolean loginSuccess = loginUser(enteredUsername, enteredPassword);
        
        if (loginSuccess) {
            return "Welcome " + firstName + " " + lastName + ", it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }
    
    // Getters
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getCellPhoneNumber() { return cellPhoneNumber; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getFullName() { return firstName + " " + lastName; }
}