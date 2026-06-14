/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package com.mycompany.quickchat;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import java.io.IOException;

public class QuickChatTest {
    
    @Before
    public void setUp() {
        // Reset all static arrays before each test
        Message.totalMessagesStored = 0;
        QuickChat.sentCount = 0;
        QuickChat.disregardedCount = 0;
        QuickChat.storedCount = 0;
        QuickChat.messageIndex = 0;
        
        // Clear message arrays
        for (int i = 0; i < 100; i++) {
            Message.allMessageIDs[i] = null;
            Message.allRecipients[i] = null;
            Message.allMessageTexts[i] = null;
            Message.allMessageHashes[i] = null;
        }
        
        loadTestData();
    }
    
    private void loadTestData() {
        try {
            // Test Data Message 1 - Sent
            Message m1 = new Message("+27834557896", "Did you get the cake?");
            m1.storeMessage();
            QuickChat.sentMessagesList[QuickChat.sentCount] = m1.messageText;
            QuickChat.sentMessages[QuickChat.messageIndex] = m1;
            QuickChat.sentCount++;
            QuickChat.messageIndex++;
            
            // Test Data Message 2 - Stored (long message)
            Message m2 = new Message("+27838884567", "Where are you? You are late! I have asked you to be on time.");
            m2.storeMessage();
            QuickChat.storedMessagesList[QuickChat.storedCount] = m2.messageText;
            QuickChat.storedCount++;
            
            // Test Data Message 3 - Disregard
            Message m3 = new Message("+27834484567", "Yohoooo, I am at your gate.");
            m3.storeMessage();
            QuickChat.disregardedMessagesList[QuickChat.disregardedCount] = m3.messageText;
            QuickChat.disregardedCount++;
            
            // Test Data Message 4 - Sent (invalid recipient - note missing +27)
            Message m4 = new Message("08388884567", "It is dinner time !");
            m4.storeMessage();
            QuickChat.sentMessagesList[QuickChat.sentCount] = m4.messageText;
            QuickChat.sentMessages[QuickChat.messageIndex] = m4;
            QuickChat.sentCount++;
            QuickChat.messageIndex++;
            
            // Test Data Message 5 - Stored
            Message m5 = new Message("+27838884567", "Ok, I am leaving without you.");
            m5.storeMessage();
            QuickChat.storedMessagesList[QuickChat.storedCount] = m5.messageText;
            QuickChat.storedCount++;
            
        } catch (IOException e) {
            System.out.println("Error storing test data: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    // ==============================================
    // TEST 1: Sent Messages array correctly populated
    // ==============================================
    @Test
    public void testSentMessagesArrayPopulated() {
        boolean hasFirstMessage = false;
        boolean hasFourthMessage = false;
        
        for (int i = 0; i < QuickChat.sentCount; i++) {
            if (QuickChat.sentMessagesList[i] != null) {
                if (QuickChat.sentMessagesList[i].equals("Did you get the cake?")) {
                    hasFirstMessage = true;
                }
                if (QuickChat.sentMessagesList[i].equals("It is dinner time !")) {
                    hasFourthMessage = true;
                }
            }
        }
        
        assertTrue("Sent messages should contain 'Did you get the cake?' and 'It is dinner time !'", 
                   hasFirstMessage && hasFourthMessage);
    }
    
    // ==============================================
    // TEST 2: Display the longest message
    // ==============================================
    @Test
    public void testLongestMessage() {
        String longest = "";
        
        for (int i = 0; i < Message.totalMessagesStored; i++) {
            if (Message.allMessageTexts[i] != null && 
                Message.allMessageTexts[i].length() > longest.length()) {
                longest = Message.allMessageTexts[i];
            }
        }
        
        assertEquals("Longest message should be the late message", 
                     "Where are you? You are late! I have asked you to be on time.", longest);
    }
    
    // ==============================================
    // TEST 3: Search for message ID (Message 4)
    // ==============================================
    @Test
    public void testSearchByMessageID() {
        String searchID = Message.allMessageIDs[3];
        String foundMessage = "";
        
        for (int i = 0; i < Message.totalMessagesStored; i++) {
            if (Message.allMessageIDs[i] != null && Message.allMessageIDs[i].equals(searchID)) {
                foundMessage = Message.allMessageTexts[i];
                break;
            }
        }
        
        assertEquals("Message ID should return 'It is dinner time !'", 
                     "It is dinner time !", foundMessage);
    }
    
    // ==============================================
    // TEST 4: Search by recipient +27838884567
    // ==============================================
    @Test
    public void testSearchByRecipient() {
        String searchRecipient = "+27838884567";
        int messageCount = 0;
        
        for (int i = 0; i < Message.totalMessagesStored; i++) {
            if (Message.allRecipients[i] != null && Message.allRecipients[i].equals(searchRecipient)) {
                messageCount++;
            }
        }
        
        assertEquals("Should find 2 messages for recipient +27838884567", 2, messageCount);
    }
    
    // ==============================================
    // TEST 5: Delete a message using message hash
    // ==============================================
    @Test
    public void testDeleteByMessageHash() {
        int originalCount = Message.totalMessagesStored;
        
        String hashToDelete = "";
        int deleteIndex = -1;
        
        for (int i = 0; i < Message.totalMessagesStored; i++) {
            if (Message.allMessageTexts[i] != null && 
                Message.allMessageTexts[i].equals("Where are you? You are late! I have asked you to be on time.")) {
                hashToDelete = Message.allMessageHashes[i];
                deleteIndex = i;
                break;
            }
        }
        
        assertNotEquals("Message hash should be found", "", hashToDelete);
        
        if (deleteIndex != -1) {
            for (int i = deleteIndex; i < Message.totalMessagesStored - 1; i++) {
                Message.allMessageIDs[i] = Message.allMessageIDs[i + 1];
                Message.allRecipients[i] = Message.allRecipients[i + 1];
                Message.allMessageTexts[i] = Message.allMessageTexts[i + 1];
                Message.allMessageHashes[i] = Message.allMessageHashes[i + 1];
            }
            Message.totalMessagesStored--;
        }
        
        assertEquals("Total messages should decrease by 1 after deletion", 
                     originalCount - 1, Message.totalMessagesStored);
    }
    
    // ==============================================
    // TEST 6: Display report - verify all components
    // ==============================================
    @Test
    public void testDisplayReport() {
        for (int i = 0; i < Message.totalMessagesStored; i++) {
            assertNotNull("Message Hash should not be null", Message.allMessageHashes[i]);
            assertNotNull("Recipient should not be null", Message.allRecipients[i]);
            assertNotNull("Message should not be null", Message.allMessageTexts[i]);
            assertNotNull("Message ID should not be null", Message.allMessageIDs[i]);
            
            assertTrue("Message Hash should contain colons", 
                       Message.allMessageHashes[i].contains(":"));
        }
    }
    
    // ==============================================
    // TEST 7: Check username validation
    // ==============================================
    @Test
    public void testCheckUserName() {
        login testLogin = new login();
        
        assertTrue("Username 'kyl_1' should be valid", testLogin.checkUserName("kyl_1"));
        assertFalse("Username 'kyle1' should be invalid (no underscore)", 
                    testLogin.checkUserName("kyle1"));
        assertFalse("Username 'kyle_123' should be invalid (too long)", 
                    testLogin.checkUserName("kyle_123"));
    }
    
    // ==============================================
    // TEST 8: Check password complexity
    // ==============================================
    @Test
    public void testCheckPasswordComplexity() {
        login testLogin = new login();
        
        assertTrue("Password 'Ch&sec@ke99!' should be valid", 
                   testLogin.checkPasswordcomplexity("Ch&sec@ke99!"));
        assertFalse("Password with no capital should be invalid", 
                    testLogin.checkPasswordcomplexity("password123!"));
        assertFalse("Password with no number should be invalid", 
                    testLogin.checkPasswordcomplexity("Password!!!"));
        assertFalse("Password too short should be invalid", 
                    testLogin.checkPasswordcomplexity("Pass1!"));
    }
    
    // ==============================================
    // TEST 9: Check cell phone validation
    // ==============================================
    @Test
    public void testCheckCellPhoneNumber() {
        login testLogin = new login();
        
        assertTrue("+27838968976 should be valid", testLogin.checkCellPhoneNumber("+27838968976"));
        assertFalse("0834567890 should be invalid (no +27)", 
                    testLogin.checkCellPhoneNumber("0834567890"));
    }
    
    // ==============================================
    // TEST 10: Check message hash format
    // ==============================================
    @Test
    public void testMessageHashFormat() {
        Message testMsg = new Message("+27831234567", "Hello World");
        String hash = testMsg.createMessageHash();
        
        int colonCount = hash.length() - hash.replace(":", "").length();
        assertEquals("Message hash should contain exactly 2 colons", 2, colonCount);
        assertEquals("Message hash should be uppercase", hash.toUpperCase(), hash);
    }
}