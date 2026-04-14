/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.registrationloginapp;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Login class.
 * Covers assertEquals and assertTrue/assertFalse test cases
 * as specified in the requirements table.
 * 
 * @author molem
 */
public class LoginTest {

    private Login login;

    @BeforeEach
    public void setUp() {
        // Create a registered user for login tests
        login = new Login("John", "Doe", "kyl_1", "Ch&&sec@ke99!", "+27838968976");
    }

    // ─────────────────────────────────────────────────────────────
    // assertEquals Tests – Username Validation
    // ─────────────────────────────────────────────────────────────

    /**
     * Test: Username is correctly formatted.
     * Test Data: "kyl_1"
     * Expected: "Welcome <user first name> ,<user last name> it is great to see you."
     */
    @Test
    public void testUsernameCorrectlyFormatted_assertEquals() {
        String result = login.returnLoginStatus("kyl_1", "Ch&&sec@ke99!");
        assertEquals("Welcome John, Doe it is great to see you again.", result);
    }

    /**
     * Test: Username is incorrectly formatted.
     * Test Data: "kyle!!!!!!!"
     * Expected: "Username is not correctly formatted; please ensure that your username
     *            contains an underscore and is no more than five characters in length."
     */
    @Test
    public void testUsernameIncorrectlyFormatted_assertEquals() {
        Login tempLogin = new Login();
        // Use registerUser to trigger the username validation message
        String result = tempLogin.registerUser("kyle!!!!!!!", "Ch&&sec@ke99!", "+27838968976");
        assertEquals(
            "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.",
            result
        );
    }

    // ─────────────────────────────────────────────────────────────
    // assertEquals Tests – Password Validation
    // ─────────────────────────────────────────────────────────────

    /**
     * Test: Password meets complexity requirements.
     * Test Data: "Ch&&sec@ke99!"
     * Expected: "Cell phone number successfully added."
     */
    @Test
    public void testPasswordMeetsComplexity_assertEquals() {
        Login tempLogin = new Login();
        String result = tempLogin.registerUser("kyl_1", "Ch&&sec@ke99!", "+27838968976");
        assertEquals("Cell phone number successfully added.", result);
    }

    /**
     * Test: Password does NOT meet complexity requirements.
     * Test Data: "password"
     * Expected: "Password is not correctly formatted; please ensure that the password
     *            contains at least eight characters, a capital letter, a number,
     *            and a special character."
     */
    @Test
    public void testPasswordDoesNotMeetComplexity_assertEquals() {
        Login tempLogin = new Login();
        String result = tempLogin.registerUser("kyl_1", "password", "+27838968976");
        assertEquals(
            "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.",
            result
        );
    }

    // ─────────────────────────────────────────────────────────────
    // assertEquals Tests – Cell Phone Number Validation
    // ─────────────────────────────────────────────────────────────

    /**
     * Test: Cell phone number is correctly formatted.
     * Test Data: "+27838968976"
     * Expected: "Cell phone number successfully added." (via registerUser)
     */
    @Test
    public void testCellPhoneCorrectlyFormatted_assertEquals() {
        Login tempLogin = new Login();
        String result = tempLogin.registerUser("kyl_1", "Ch&&sec@ke99!", "+27838968976");
        assertEquals("Cell phone number successfully added.", result);
    }

    /**
     * Test: Cell phone number is incorrectly formatted.
     * Test Data: "08966553"
     * Expected: "Cell number is incorrectly formatted or does not contain an international code;
     *            please correct the number and try again."
     */
    @Test
    public void testCellPhoneIncorrectlyFormatted_assertEquals() {
        Login tempLogin = new Login();
        String result = tempLogin.registerUser("kyl_1", "Ch&&sec@ke99!", "08966553");
        assertEquals(
            "Cell number is incorrectly formatted or does not contain an international code; please correct the number and try again.",
            result
        );
    }

    // ─────────────────────────────────────────────────────────────
    // assertTrue / assertFalse Tests – Login Status
    // ─────────────────────────────────────────────────────────────

    /**
     * Test: Login Successful → returns True
     */
    @Test
    public void testLoginSuccessful_assertTrue() {
        assertTrue(login.loginUser("kyl_1", "Ch&&sec@ke99!"));
    }

    /**
     * Test: Login Failed → returns False
     */
    @Test
    public void testLoginFailed_assertFalse() {
        assertFalse(login.loginUser("wrong_user", "wrongPassword1!"));
    }

    // ─────────────────────────────────────────────────────────────
    // assertTrue / assertFalse Tests – Username Validation
    // ─────────────────────────────────────────────────────────────

    /**
     * Test: Username correctly formatted → returns True
     * Test Data: "kyl_1"
     */
    @Test
    public void testUsernameCorrectlyFormatted_assertTrue() {
        Login tempLogin = new Login();
        assertTrue(tempLogin.checkUserName("kyl_1"));
    }

    /**
     * Test: Username incorrectly formatted → returns False
     * Test Data: "kyle!!!!!!!"
     */
    @Test
    public void testUsernameIncorrectlyFormatted_assertFalse() {
        Login tempLogin = new Login();
        assertFalse(tempLogin.checkUserName("kyle!!!!!!!"));
    }

    // ─────────────────────────────────────────────────────────────
    // assertTrue / assertFalse Tests – Password Complexity
    // ─────────────────────────────────────────────────────────────

    /**
     * Test: Password meets complexity requirements → returns True
     * Test Data: "Ch&&sec@ke99!"
     */
    @Test
    public void testPasswordMeetsComplexity_assertTrue() {
        Login tempLogin = new Login();
        assertTrue(tempLogin.checkPasswordComplexity("Ch&&sec@ke99!"));
    }

    /**
     * Test: Password does not meet complexity requirements → returns False
     * Test Data: "password"
     */
    @Test
    public void testPasswordDoesNotMeetComplexity_assertFalse() {
        Login tempLogin = new Login();
        assertFalse(tempLogin.checkPasswordComplexity("password"));
    }

    // ─────────────────────────────────────────────────────────────
    // assertTrue / assertFalse Tests – Cell Phone Number
    // ─────────────────────────────────────────────────────────────

    /**
     * Test: Cell phone number correctly formatted → returns True
     * Test Data: "+27838968976"
     */
    @Test
    public void testCellPhoneCorrectlyFormatted_assertTrue() {
        Login tempLogin = new Login();
        assertTrue(tempLogin.checkCellPhoneNumber("+27838968976"));
    }

    /**
     * Test: Cell phone number incorrectly formatted → returns False
     * Test Data: "08966553"
     */
    @Test
    public void testCellPhoneIncorrectlyFormatted_assertFalse() {
        Login tempLogin = new Login();
        assertFalse(tempLogin.checkCellPhoneNumber("08966553"));
    }
}