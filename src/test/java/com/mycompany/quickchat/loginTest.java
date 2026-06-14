/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.quickchat;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeAll;

/**
 *
 * @author Student
 */
public class loginTest {
    login quickChat = new login();
     login loginSystem;
    public loginTest() {
       
    }

    @BeforeAll
    public static void setUpClass() throws Exception {
    }

    @AfterAll
    public static void tearDownClass() throws Exception {
    }
    
    @BeforeEach
    public void setUp() {
        loginSystem = new login();
    }
    
    @AfterEach
    public void tearDown() {
    }

    @Test
    public void testCheckUserNameTrue() {
       System.out.println("Testing: Username correctly formatted");
       boolean result = loginSystem.checkUserName("kyl_1");
       assertTrue(result, "Username 'kyl_1' should be valid");
    }
    
    @Test
    public void testCheckUserNameFalse() {
       System.out.println("Testing: Username correctly formatted");
       boolean result = loginSystem.checkUserName("kyle!!!!!!!");
       assertFalse(result, "Username 'kyle!!!!!!!' should be invalid");
    }

    @Test
    public void testCheckPasswordcomplexityTrue() {
        System.out.println("Testing: Password meets complexity requirements");
       boolean result = loginSystem.checkPasswordcomplexity("Ch&secke99!");
       assertTrue(result, "Password 'Ch&sec@ke99!' should be valid");
    }

    @Test
    public void testCheckPasswordcomplexityFalse() {
        System.out.println("Testing: Password does not meet complexity requirements");
       boolean result = loginSystem.checkPasswordcomplexity("password");
       assertFalse(result, "Password 'password' should be invalid");
    }

    @Test
    public void testCheckCellPhoneNumberTrue() {
        System.out.println("Testing: Cell phone correctly formastted");
       boolean result = loginSystem.checkCellPhoneNumber("+27838968976");
       assertTrue(result, "Cell phone '+27838968976' should be valid");
    }

     @Test
    public void testCheckCellPhoneNumberFalse() {
         System.out.println("Testing: Cell phone incorrectly formastted");
       boolean result = loginSystem.checkCellPhoneNumber("0838968976");
       assertFalse(result, "Cell phone '0838968976' should be invalid");
    }

    @Test
    public void testRegisteruser() {
        System.out.println("Testing: Login Succesful");
        loginSystem.storedFirstName ="Kyle";
        loginSystem.storedLastName ="Smith";
        loginSystem.storedUserName ="kyl_1";
        loginSystem.storedUserPassword ="Ch&sec@ke99!";
        loginSystem.storedUserCellPhoneNumber ="+27838968976";
        
    }

    @Test
    public void testUserlogin() {
    }

    @Test
    public void testReturnstatus() {
    }

    /**
     * Test of checkUserName method, of class login.
     */
    @Test
    public void testCheckUserName() {
        System.out.println("checkUserName");
        String UserName = "";
        login instance = new login();
        boolean expResult = false;
        boolean result = instance.checkUserName(UserName);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of checkPasswordcomplexity method, of class login.
     */
    @Test
    public void testCheckPasswordcomplexity() {
        System.out.println("checkPasswordcomplexity");
        String UserPassword = "";
        login instance = new login();
        boolean expResult = false;
        boolean result = instance.checkPasswordcomplexity(UserPassword);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of checkCellPhoneNumber method, of class login.
     */
    @Test
    public void testCheckCellPhoneNumber() {
        System.out.println("checkCellPhoneNumber");
        String UserCellPhoneNumber = "";
        login instance = new login();
        boolean expResult = false;
        boolean result = instance.checkCellPhoneNumber(UserCellPhoneNumber);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of registeruser method, of class login.
     */
    @Test
    public void testRegisteruser_0args() {
        System.out.println("registeruser");
        login instance = new login();
        instance.registeruser();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of userlogin method, of class login.
     */
    @Test
    public void testUserlogin_0args() {
        System.out.println("userlogin");
        login instance = new login();
        instance.userlogin();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of userlogin method, of class login.
     */
    @Test
    public void testUserlogin_String_String() {
        System.out.println("userlogin");
        String username = "";
        String password = "";
        login instance = new login();
        boolean expResult = false;
        boolean result = instance.userlogin(username, password);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of returnStatus method, of class login.
     */
    @Test
    public void testReturnStatus() {
        System.out.println("returnStatus");
        String username = "";
        String password = "";
        login instance = new login();
        String expResult = "";
        String result = instance.returnStatus(username, password);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of registeruser method, of class login.
     */
    @Test
    public void testRegisteruser_5args() {
        System.out.println("registeruser");
        String username = "";
        String password = "";
        String phone = "";
        String firstName = "";
        String lastName = "";
        login instance = new login();
        String expResult = "";
        String result = instance.registeruser(username, password, phone, firstName, lastName);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    
    }
    

