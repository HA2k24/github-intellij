package org.example;

public class Login {
    private String firstName;
    private String lastName;
    private String username;
    private String password;
    private String cellPhoneNumber;
    private boolean isRegistered;

    public Login() {
        this.isRegistered = false;
    }

    public boolean checkUserName(String username) {
        return username.contains("_") && username.length() <= 5;
    }

    public boolean checkPasswordComplexity(String password) {
        boolean hasMinLength = password.length() >= 8;
        boolean hasCapitalLetter = !password.equals(password.toLowerCase());
        boolean hasNumber = password.matches(".*\\d.*");
        boolean hasSpecialChar = password.matches(".*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>\\/?].*");

        return hasMinLength && hasCapitalLetter && hasNumber && hasSpecialChar;
    }

    public String registerUser(String firstName, String lastName, String username,
                               String password, String cellPhoneNumber) {

        if (!checkUserName(username)) {
            return "Username is not correctly formatted.";
        }

        if (!checkPasswordComplexity(password)) {
            return "Password does not meet complexity requirements.";
        }

        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.password = password;
        this.cellPhoneNumber = cellPhoneNumber;
        this.isRegistered = true;

        return "User registered successfully!";
    }

    public boolean loginUser(String inputUsername, String inputPassword) {
        return this.isRegistered &&
                this.username.equals(inputUsername) &&
                this.password.equals(inputPassword);
    }

    public String returnLoginStatus(String inputUsername, String inputPassword) {
        if (loginUser(inputUsername, inputPassword)) {
            return "Welcome " + firstName + " " + lastName + ", great to see you!";
        } else {
            return "Login failed. Please try again.";
        }
    }

    // Simple getters
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getUsername() { return username; }
    public boolean isRegistered() { return isRegistered; }
}