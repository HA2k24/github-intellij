package org.example;

import org.junit.Test;
import static org.junit.Assert.*;

public class LoginTest {

    @Test
    public void testValidUsername() {
        Login login = new Login();
        assertTrue(login.checkUserName("Ky_l"));
    }

    @Test
    public void testInvalidUsername() {
        Login login = new Login();
        assertFalse(login.checkUserName("Kyle!!!!!"));
    }

    @Test
    public void testValidPassword() {
        Login login = new Login();
        assertTrue(login.checkPasswordComplexity("Password123!"));
    }

    @Test
    public void testInvalidPassword() {
        Login login = new Login();
        assertFalse(login.checkPasswordComplexity("weak"));
    }

    @Test
    public void testSuccessfulRegistration() {
        Login login = new Login();
        String result = login.registerUser("Kyle", "Aries", "Ky_l", "Password123!", "+1234567890");
        assertEquals("User registered successfully!", result);
        assertTrue(login.isRegistered());
    }

    @Test
    public void testFailedRegistrationBadUsername() {
        Login login = new Login();
        String result = login.registerUser("Kyle", "Aries", "Kyle!!!!!", "Password123!", "+1234567890");
        assertEquals("Username is not correctly formatted.", result);
        assertFalse(login.isRegistered());
    }

    @Test
    public void testSuccessfulLogin() {
        Login login = new Login();
        login.registerUser("Kyle", "Aries", "Ky_l", "Password123!", "+1234567890");
        assertTrue(login.loginUser("Ky_l", "Password123!"));
    }

    @Test
    public void testFailedLogin() {
        Login login = new Login();
        login.registerUser("Kyle", "Aries", "Ky_l", "Password123!", "+1234567890");
        assertFalse(login.loginUser("Ky_l", "WrongPassword!"));
    }
}