/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package accountsystem;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Map;

public class AccountSystemIT {
    
    private AccountSystem.Login loginSystem;
    private AccountSystem.User user;
    
    public AccountSystemIT() {
    }
    
    @BeforeAll
    public static void setUpClass() {
        System.out.println("Setting up test class...");
    }
    
    @AfterAll
    public static void tearDownClass() {
        System.out.println("Tearing down test class...");
    }
    
    @BeforeEach
    public void setUp() {
        loginSystem = new AccountSystem.Login();
        System.out.println("Setting up test...");
    }
    
    @AfterEach
    public void tearDown() {
        System.out.println("Tearing down test...");
    }

    /**
     * Test Username Validation - Valid Cases
     */
    @Test
    public void testCheckUsernameValid() {
        assertTrue(loginSystem.checkUsername("kyl_1"));
        assertTrue(loginSystem.checkUsername("a_b"));
        assertTrue(loginSystem.checkUsername("ab_c"));
        assertTrue(loginSystem.checkUsername("_abc"));
    }
    
    /**
     * Test Username Validation - Invalid Cases
     */
    @Test
    public void testCheckUsernameInvalid() {
        assertFalse(loginSystem.checkUsername("Kyle"));           // No underscore
        assertFalse(loginSystem.checkUsername("kyl_1_"));         // >5 chars
        assertFalse(loginSystem.checkUsername("kyledoe"));        // No underscore, >5 chars
        assertFalse(loginSystem.checkUsername(""));               // Empty
        assertFalse(loginSystem.checkUsername(null));             // Null
        assertFalse(loginSystem.checkUsername("abcde"));          // >5 chars, no underscore
    }

    /**
     * Test Password Complexity - Valid Cases
     */
    @Test
    public void testCheckPasswordComplexityValid() {
        assertTrue(loginSystem.checkPasswordComplexity("Passw0rd!"));
        assertTrue(loginSystem.checkPasswordComplexity("Abc123!@"));
        assertTrue(loginSystem.checkPasswordComplexity("MyP@ssw0rd123"));
    }
    
    /**
     * Test Password Complexity - Invalid Cases
     */
    @Test
    public void testCheckPasswordComplexityInvalid() {
        assertFalse(loginSystem.checkPasswordComplexity("password"));     // No uppercase, number, special
        assertFalse(loginSystem.checkPasswordComplexity("Password"));     // No number, special
        assertFalse(loginSystem.checkPasswordComplexity("Pass123"));      // No special
        assertFalse(loginSystem.checkPasswordComplexity("Passw0rd"));     // No special
        assertFalse(loginSystem.checkPasswordComplexity("passw0rd!"));    // No uppercase
        assertFalse(loginSystem.checkPasswordComplexity("abc"));          // Too short
        assertFalse(loginSystem.checkPasswordComplexity(null));           // Null
        assertFalse(loginSystem.checkPasswordComplexity(""));             // Empty
    }

    /**
     * Test Phone Number Validation - Valid South African Numbers
     */
    @Test
    public void testCheckCellPhoneNumberValid() {
        assertTrue(loginSystem.checkCellPhoneNumber("+27821234567"));
        assertTrue(loginSystem.checkCellPhoneNumber("+27123456789"));
        assertTrue(loginSystem.checkCellPhoneNumber("+27761234567"));
    }
    
    /**
     * Test Phone Number Validation - Invalid Cases
     */
    @Test
    public void testCheckCellPhoneNumberInvalid() {
        assertFalse(loginSystem.checkCellPhoneNumber("0821234567"));     
        assertFalse(loginSystem.checkCellPhoneNumber("+27821234"));       
        assertFalse(loginSystem.checkCellPhoneNumber("+278212345678")); 
        assertFalse(loginSystem.checkCellPhoneNumber("27821234567"));    
        assertFalse(loginSystem.checkCellPhoneNumber("+2712345678"));    
        assertFalse(loginSystem.checkCellPhoneNumber(""));           
        assertFalse(loginSystem.checkCellPhoneNumber(null));             
        assertFalse(loginSystem.checkCellPhoneNumber("+1234567890"));    
    }

    /**
     * Test Register User - Successful Registration
     */
    @Test
    public void testRegisterUserSuccess() {
        String result = loginSystem.registerUser("kyl_1", "Ch&&sec@ke99!", "+27821234567", "Kyle", "Doe");
        assertEquals("Username successfully captured", result);
    }
    
    /**
     * Test Register User - Invalid Username
     */
    @Test
    public void testRegisterUserInvalidUsername() {
        String result = loginSystem.registerUser("kyledoe", "Ch&&sec@ke99!", "+27821234567", "Kyle", "Doe");
        assertEquals("Username is not correctly formatted; please ensure that your username contains an underscore and is no longer than 5 characters in length", result);
    }
    
    /**
     * Test Register User - Invalid Password
     */
    @Test
    public void testRegisterUserInvalidPassword() {
        String result = loginSystem.registerUser("kyl_1", "password", "+27821234567", "Kyle", "Doe");
        assertEquals("Password must be at least 8 characters long and contain a capital letter, a number, and a special character", result);
    }
    
    /**
     * Test Register User - Invalid Phone Number
     */
    @Test
    public void testRegisterUserInvalidPhone() {
        String result = loginSystem.registerUser("kyl_1", "Ch&&sec@ke99!", "0821234567", "Kyle", "Doe");
        assertEquals("Phone number must be a valid South African number with international code (+27 followed by 9 digits)", result);
    }

    /**
     * Test Login Status - Successful Login
     */
    @Test
    public void testReturnLoginStatusSuccess() {
        // First register a user
        loginSystem.registerUser("kyl_1", "Passw0rd!", "+27821234567", "Kyle", "Doe");
        
        String status = loginSystem.returnLoginStatus("kyl_1", "Ch&&sec@ke99!");
        assertEquals("Welcome Kyle, Doe. It's great to see you again.", status);
    }
    
    /**
     * Test Login Status - Failed Login
     */
    @Test
    public void testReturnLoginStatusFail() {
        String status1 = loginSystem.returnLoginStatus("password", "wrongpass");
        assertEquals("Invalid username or password. Please try again.", status1);
        
        String status2 = loginSystem.returnLoginStatus("nonexistent", "Passw0rd!");
        assertEquals("Invalid username or password. Please try again.", status2);
    }

    /**
     * Test Duplicate Username Registration
     */
    @Test
    public void testRegisterUserDuplicateUsername() {
        loginSystem.registerUser("kyl_1", "Ch&&sec@ke99!", "+27821234567", "Kyle", "Doe");
        
        String result = loginSystem.registerUser("kyl_1", "Ch&&sec@ke99!", "+27821234567", "Khaya", "Doe");
        assertEquals("Username already exists. Please choose a different username.", result);
    }
}
