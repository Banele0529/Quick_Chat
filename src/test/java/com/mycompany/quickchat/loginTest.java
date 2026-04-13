/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.quickchat;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Student
 */
public class loginTest {
    login QuickChat = new login();
     login loginSystem;
    public loginTest() {
       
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

    
    }
    

