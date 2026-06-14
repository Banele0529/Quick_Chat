/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quickchat;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author Student
 */
class login{
    String storedFirstName;
    String storedLastName;
    String storedUserName;
    String storedUserPassword;
    String storedUserCellPhoneNumber;
    
    Scanner inputuser = new Scanner(System.in);
    
    boolean checkUserName(String UserName){
        if(UserName.contains("_") && UserName.length()==5){
           return true; 
        }else{
            System.out.println("Username is not correctly formatted; please ensure that your username contains an underscore amd is no more than five characters in length");
              return false;

        }
        
    }
        
    
       
   boolean checkPasswordcomplexity(String UserPassword){

    if (UserPassword != null && UserPassword.length() >= 8){

        boolean hasCapital =
                !UserPassword.equals(UserPassword.toLowerCase());

        boolean hasNumber =
                UserPassword.matches(".*\\d.*");

        boolean hasSpecial =
                UserPassword.matches(".*[^A-Za-z0-9].*");

        return hasCapital && hasNumber && hasSpecial;

    } else {

        System.out.println(
        "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.");

        return false;
    }
}
      
    
    
    boolean checkCellPhoneNumber(String UserCellPhoneNumber){
        if(UserCellPhoneNumber.startsWith("+27") && UserCellPhoneNumber.length()==12){
           return true; 
        }else{
            System.out.println("Cell number is incorrectly formatted or does not contain an international code; please correct the number and try again.");
            return false;
        } 
        
        
    } 
   
  void registeruser(){
     System.out.println("\n========= REGISTER ==========");
     
      System.out.println("Enter FirstName");
     String FirstName= inputuser.nextLine();
      System.out.println("Enter LastName");
    String LastName= inputuser.nextLine();
     System.out.println("Enter UserName");
     String UserName= inputuser.nextLine();
      System.out.println("Enter Password");
    String UserPassword= inputuser.nextLine();
      System.out.println("Enter Cell Phone Number");
     String UserCellPhoneNumber= inputuser.nextLine();
     
     if(checkUserName(UserName) && checkPasswordcomplexity(UserPassword) && checkCellPhoneNumber(UserCellPhoneNumber)){
         storedFirstName=FirstName;
        storedLastName=LastName;
        storedUserName=UserName;
        storedUserPassword=UserPassword;
        storedUserCellPhoneNumber=UserCellPhoneNumber;
    
        System.out.println("Registeration Successfully");
     }else{
         System.out.println("Registration not Successful, try again");
     }
  }
  void userlogin(){
      if(storedUserName==null){
         System.out.println("No user registered yet");
         return;     
      }
      int attempts=3;
      boolean success=false;        
       
      System.out.println("\n========= LOGIN ==========");
     
      while(attempts>0 && !success){ 
      System.out.println("Enter FirstName");
     String FirstName= inputuser.nextLine();
      System.out.println("Enter LastName");
     String LastName= inputuser.nextLine();
     System.out.println("Enter UserName");
     String UserName= inputuser.nextLine();
      System.out.println("Enter Password");
     String UserPassword= inputuser.nextLine();
      System.out.println("Enter Cell Phone Number");
     String UserCellPhoneNumber= inputuser.nextLine();
     
     if(UserName.equals(storedUserName) && UserPassword.equals(storedUserPassword) && UserCellPhoneNumber.equals(storedUserCellPhoneNumber)){
         System.out.println("Welcome "+FirstName +"," +LastName+" it is great to see you.");
         success=true;
     }else{
         attempts--;
         if(attempts>0){
             System.out.println("Username or password incorrect, please try again. Attempts left:"+attempts);
         }
     }
      }
      if(!success){
         System.out.println("Too many failed attempts.Account is locked");
      }
  }
  public String returnstatus(){
      
        return null;
      
  }

    
     boolean userlogin(String username, String password) {

    if (storedUserName == null) {
        return false;
    }

    return storedUserName.equals(username)
            && storedUserPassword.equals(password);
}   
    

    String returnStatus(String username, String password) {
    
    if (userlogin(username, password)) {

        return "Login successful. Welcome " 
                + storedFirstName +" "
                + storedLastName + ".";

    } else {

        return "Username or password incorrect, please try again.";
    }
}
    

    String registeruser(String username, String password,
                    String phone, String firstName,
                    String lastName) {

    if (checkUserName(username)&& checkPasswordcomplexity(password) && checkCellPhoneNumber(phone)) {

        storedFirstName = firstName;
        storedLastName = lastName;
        storedUserName = username;
        storedUserPassword = password;
        storedUserCellPhoneNumber = phone;

        return "User successfully registered!";

    } else {

        return "Registration failed!";
    }
   }
}

  


class Message{
    public String messageID;
    public String recipient;
    public String messageText;
    public String messageHash;
    
    public static String[] allMessageIDs = new String[100];
    public static String[] allRecipients = new String[100];
    public static String[] allMessageTexts = new String[100];
    public static String[] allMessageHashes = new String[100];
    public static int totalMessagesStored = 0;
    
    public Message(String recipient, String messageText){
        this.messageID = generateMessageID(); 
        this.messageText = messageText;
        this.messageHash = createMessageHash(); 
        this.recipient = recipient;
    }
    public String generateMessageID(){
        Random rand = new Random();
        StringBuilder id = new StringBuilder();
        for(int i = 0; i<10;i++){
            id.append(rand.nextInt(10));
        }
        return id.toString();
    }
    
    public boolean checkMessageID(){
        if(messageID == null){
            return false;
        }
        return messageID.length()<=10;
    }
    
    public String checkRecipientCell(){
        if(recipient == null){
            return "Cell number incorrectly formatted or does not conmtain international code";
        }
        if(recipient.startsWith("+27") && recipient.length() <=13){
            return "Cell number correctly formatted";
        }else{
            return "Cell number incorrectly formatted or does not conmtain international code";
        }
    }
    public String createMessageHash(){
         String firstTwoDigits = messageID.substring(0,2);
         int messageNum = totalMessagesStored +1;
         
         String[] words = messageText.trim().split("\\s+");
         String firstWord = words[0];
         String lastWord = words[words.length - 1];
         firstWord = firstWord.replaceAll("[^A-Za-z0-9]","");
         lastWord = lastWord.replaceAll("[^A-Za-z0-9]","");
         
         String hash = firstTwoDigits + ":" + messageNum + ":" + firstWord + lastWord;
         return hash.toUpperCase();
    }
    
    public String sentMessage(Scanner sc) throws IOException{
        System.out.println("\nChoose an option:");
        System.out.println("1. Send Message");
        System.out.println("0. Disgard Message");
        System.out.println("2. Store Message to send later");
        System.out.println("Enter choice:");
        
        String choice = sc.nextLine();
        switch (choice){
            case "1": 
                return "Message successfully sent";
            case "0":
                return "Press 0 to delete the message";
            case "2":
                storeMessage();
                return "Message successfully stored";
            default:
                return "Invalid choice";                  
        }
    }
    
    public void storeMessage() throws IOException{
        if(totalMessagesStored < 100){
            allMessageIDs[totalMessagesStored] = messageID;
            allRecipients[totalMessagesStored] = recipient;
            allMessageTexts[totalMessagesStored] = messageText;
            allMessageHashes[totalMessagesStored] = messageHash;
            totalMessagesStored++;
        }
        String json = String.format("{\"messageID\":\"%s\",\"recipient\":\"%s\",\"message\":\"%s\",\"hash\":\"%s\"}\n",messageID,recipient,messageText, messageHash);
            try(FileWriter writer = new FileWriter("message.json", true)){
              writer.write(json);
            }catch(IOException e){
                System.out.println("Error storing message: " + e.getMessage());
            }
    }
    
    public String printMessage(){
        return String.format("Message ID: %s\nMessage Hash: %s\nRecipient: %s\nMessage:%s\n", messageID, messageHash, recipient, messageText);
    }
    public static String printALLMessages(){
        if(totalMessagesStored ==0){
            return "No message sent yet.";
        }
        StringBuilder output = new StringBuilder();
        output.append("\n" + "=".repeat(50));
        output.append("\nALL SENT MESSAGES");
        output.append("\n" + "=".repeat(50));
        
        for(int i=0; i<totalMessagesStored; i++){
           output.append("\nMessage").append(i+1).append(":");
           output.append("\nMessageID: ").append(allMessageIDs[i]);
           output.append("\nMessageHash: ").append(allMessageHashes[i]);
           output.append("\nRecipient: ").append(allRecipients[i]);
           output.append("\nMessage: ").append(allMessageTexts[i]);
           output.append("\n" + "-".repeat(40));
        }
        return output.toString();
    }
    public static int returnTotalMessage(){
        return totalMessagesStored;
    }
public static void readStoredMessages() {

    try {

        java.io.File file = new java.io.File("message.json");

        Scanner reader = new Scanner(file);

        System.out.println("\n===== STORED JSON MESSAGES =====");

        while (reader.hasNextLine()) {

            System.out.println(reader.nextLine());
        }

        reader.close();

    } catch (Exception e) {

        System.out.println("Error reading file: " + e.getMessage());
    }
}

public static void loadMessagesFromJson() {
    try {
        java.io.File file = new java.io.File("message.json");
        
        if (!file.exists()) {
            System.out.println("No existing messages file found. Starting fresh.");
            return;
        }
        
        Scanner reader = new Scanner(file);
        

        totalMessagesStored = 0;
        
        while (reader.hasNextLine()) {
            String line = reader.nextLine();
            
            String messageID = extractValue(line, "messageID");
            String recipient = extractValue(line, "recipient");
            String messageText = extractValue(line, "message");
            String messageHash = extractValue(line, "hash");
            
            if (totalMessagesStored < 100 && !messageID.isEmpty()) {
                allMessageIDs[totalMessagesStored] = messageID;
                allRecipients[totalMessagesStored] = recipient;
                allMessageTexts[totalMessagesStored] = messageText;
                allMessageHashes[totalMessagesStored] = messageHash;
                totalMessagesStored++;
            }
        }
        
        reader.close();
        System.out.println("Loaded " + totalMessagesStored + " messages from JSON file.");
        
    } catch (Exception e) {
        System.out.println("Error loading messages: " + e.getMessage());
    }
}


private static String extractValue(String json, String key) {
    String searchKey = "\"" + key + "\":\"";
    int startIndex = json.indexOf(searchKey);
    
    if (startIndex == -1) {
        return "";
    }
    
    startIndex += searchKey.length();
    int endIndex = json.indexOf("\"", startIndex);
    
    if (endIndex == -1) {
        return "";
    }
    
    return json.substring(startIndex, endIndex);
    }   
}
public class QuickChat {

    
    public static Message[] sentMessages = new Message[100];
    public static int messageIndex = 0;
    public static boolean loggedIn = false;
    
    public static String[] sentMessagesList = new String[100];
    public static String[] disregardedMessagesList = new String[100];
    public static String[] storedMessagesList = new String[100];
    public static int sentCount = 0;
    public static int disregardedCount = 0;
    public static int storedCount = 0;


    public static login quickChat = new login();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=".repeat(50));
        System.out.println("WELCOME TO QUICKCHAT");
        System.out.println("=".repeat(50));

        boolean authenticated = false;

        
        while (!authenticated) {

            System.out.println("\n1. Register New Account");
            System.out.println("2. Login to Existing Account");
            System.out.print("Choose option: ");

            String initialChoice = sc.nextLine();

            if (initialChoice.equals("1")) {

                authenticated = registerNewUser(sc);

            } else if (initialChoice.equals("2")) {

                authenticated = loginExistingUser(sc);

            }else{

                System.out.println("Invalid choice. Please enter 1 or 2.");
            }
        }

        System.out.println("\nWelcome to QuickChat!");

        System.out.print("How many messages do you want to enter? ");
        int maxMessages = Integer.parseInt(sc.nextLine());

        
        while (true) {

            System.out.println("\n" + "=".repeat(30));
            System.out.println("MENU");
            System.out.println("=".repeat(30));
            System.out.println("1. Send Messages");
            System.out.println("2. Show Recently Sent Messages");
            System.out.println("3. Stored Mesages");
            System.out.println("4. Quit");

            System.out.print("Choose an option: ");

            String choice = sc.nextLine();

            switch (choice) {

                case "1":

                    if (!loggedIn) {
                        System.out.println("You must be logged in to send messages.");
                        break;
                    }

                    if (messageIndex >= maxMessages) {
                        System.out.println("You have reached the maximum number of messages (" + maxMessages + ").");
                        break;
                    }

                {
                    try {
                        sendMessageFlow(sc);
                    } catch (IOException ex) {
                        System.getLogger(QuickChat.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                    }
                }
                    break;


                case "2":

                    System.out.println("\nRecently Sent Messages:");

                    if (messageIndex == 0) {
                        System.out.println("No messages sent yet.");
                    } else {

                        for (int i = 0; i < messageIndex; i++) {
                            System.out.println(sentMessages[i].printMessage());
                        }
                    }
                    Message.readStoredMessages();
                    
                    break;
                    
                case "3":
                    
                    storedMessagesMenu(sc);
                    
                    break;

                case "4":

                    System.out.println("Total messages sent: " + messageIndex);
                    System.out.println("Goodbye!");

                    sc.close();
                    System.exit(0);

                    break;

                default:

                    System.out.println("Invalid option.");
            }
        }
    }

    
    public static boolean registerNewUser(Scanner sc) {

        System.out.println("\n---- REGISTRATION ----");

        System.out.print("Enter First Name: ");
        String firstName = sc.nextLine();

        System.out.print("Enter Last Name: ");
        String lastName = sc.nextLine();

        String username = "";
        boolean validUsername = false;

        while (!validUsername) {

            System.out.print("Enter Username (must contain _ and be less than 5 characters): ");

            username = sc.nextLine();

            if (quickChat.checkUserName(username)) {

                validUsername = true;
                System.out.println("Username successfully captured.");

            } else {

                System.out.println("Username is not correctly formatted.");
            }
        }

        String password = "";
        boolean validPassword = false;

        while (!validPassword) {

            System.out.print("Enter Password (8+ chars, 1 capital, 1 number, 1 special): ");

            password = sc.nextLine();

            if (quickChat.checkPasswordcomplexity(password)) {

                validPassword = true;
                System.out.println("Password successfully captured.");

            } else {

                System.out.println("Password is not correctly formatted.");
            }
        }

        String phone = "";
        boolean validPhone = false;

        while (!validPhone) {

            System.out.print("Enter Cell Phone Number (+27XXXXXXXXX): ");

            phone = sc.nextLine();

            if (quickChat.checkCellPhoneNumber(phone)) {

                validPhone = true;
                System.out.println("Cell phone number successfully added.");

            } else {

                System.out.println("Cell phone number incorrectly formatted.");
            }
        }

        String result = quickChat.registeruser(username,password,phone,firstName,lastName);

        System.out.println("\n" + result);

        if (result.equals("User successfully registered!")) {

            System.out.println("Registration complete! Please login.");
            return loginExistingUser(sc);
        }

        return false;
    }

    
    public static boolean loginExistingUser(Scanner sc) {

        System.out.println("\n---- LOGIN ----");

        System.out.print("Username: ");
        String username = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        String status = quickChat.returnStatus(username,password);

        System.out.println("\n" + status);

        if (quickChat.userlogin(username, password)) {

            loggedIn = true;
            return true;
        }

        return false;
    }

    
public static void sendMessageFlow(Scanner sc) throws IOException {
    
    System.out.println("\n---- SEND MESSAGE ----");
    
    System.out.print("Enter recipient cell number (+27XXXXXXXXX): ");
    String recipient = sc.nextLine();
    
    System.out.print("Enter Message (max 250 chars): ");
    String text = sc.nextLine();

    if (text.length() > 250) {
        
        System.out.println("Please enter a message less than 250 characters.");
        return;
    }

    Message msg = new Message(recipient, text);
    
    System.out.println("\n---- MESSAGE PREVIEW ----");
    
    System.out.println("Message ID: " + msg.messageID);
    System.out.println("Message Hash: " + msg.messageHash);
    System.out.println("Recipient: " + msg.recipient);
    System.out.println("Message: " + msg.messageText);

    String result = msg.sentMessage(sc);
    
    System.out.println(result);

    if (result.equals("Message successfully sent")) {
        
        sentMessages[messageIndex] = msg;
        sentMessagesList[sentCount] = msg.messageText;
        sentCount++;
        messageIndex++;
        
        msg.storeMessage();
        
        System.out.println("\n" + "=".repeat(40));
        System.out.println("Message sent successfully!");
        System.out.println("=".repeat(40));
        
        System.out.println(msg.printMessage());
        
    } else if (result.equals("Press 0 to delete the message")) {
        disregardedMessagesList[disregardedCount] = msg.messageText;
        disregardedCount++;
        System.out.println("Message disregarded and deleted.");
        
    } else if (result.equals("Message successfully stored")) {
        storedMessagesList[storedCount] = msg.messageText;
        storedCount++;
        System.out.println("Message stored for later.");
    }
}     
   public static void storedMessagesMenu(Scanner sc) {
    boolean backToMain = false;
    
    while (!backToMain) {
        System.out.println("\n" + "=".repeat(40));
        System.out.println("STORED MESSAGES MENU");
        System.out.println("=".repeat(40));
        System.out.println("a. Display sender and recipient of all stored messages");
        System.out.println("b. Display the longest stored message");
        System.out.println("c. Search for a message ID");
        System.out.println("d. Search for all messages for a particular recipient");
        System.out.println("e. Delete a message using message hash");
        System.out.println("f. Display full report of all stored messages");
        System.out.println("g. Back to Main Menu");
        System.out.print("Choose an option: ");
        
        String choice = sc.nextLine().toLowerCase();
        switch (choice) {
            case "a":
                displaySendersAndRecipients();
                break;
            case "b":
                displayLongestMessage();
                break;
            case "c":
                searchByMessageID(sc);
                break;
            case "d":
                searchByRecipient(sc);
                break;
            case "e":
                deleteByMessageHash(sc);
                break;
            case "f":
                displayFullReport();
                break;
            case "g":
                backToMain = true;
                break;
            default:
                System.out.println("Invalid option. Please choose a-g.");
        }
    }
}  
     public static void displaySendersAndRecipients() {
    System.out.println("\n" + "=".repeat(50));
    System.out.println("SENDER AND RECIPIENT OF STORED MESSAGES");
    System.out.println("=".repeat(50));
    
    if (Message.totalMessagesStored == 0) {
        System.out.println("No stored messages found.");
        return;
    }
    
    for (int i = 0; i < Message.totalMessagesStored; i++) {
        System.out.println("\nMessage " + (i + 1) + ":");
        System.out.println("  Recipient: " + Message.allRecipients[i]);
        System.out.println("  Message: " + Message.allMessageTexts[i]);
     }
   }
     public static void displayLongestMessage() {
    System.out.println("\n" + "=".repeat(50));
    System.out.println("LONGEST STORED MESSAGE");
    System.out.println("=".repeat(50));
    
    if (Message.totalMessagesStored == 0) {
        System.out.println("No stored messages found.");
        return;
    }
    
    String longestMessage = Message.allMessageTexts[0];
    int longestIndex = 0;
    
    for (int i = 1; i < Message.totalMessagesStored; i++) {
        if (Message.allMessageTexts[i].length() > longestMessage.length()) {
            longestMessage = Message.allMessageTexts[i];
            longestIndex = i;
        }
    }
    
    System.out.println("\nLongest Message:");
    System.out.println("  Message: " + longestMessage);
    System.out.println("  Length: " + longestMessage.length() + " characters");
    System.out.println("  Recipient: " + Message.allRecipients[longestIndex]);
    System.out.println("  Message ID: " + Message.allMessageIDs[longestIndex]);
    }
     public static void searchByMessageID(Scanner sc) {
    System.out.println("\n" + "=".repeat(50));
    System.out.println("SEARCH MESSAGE BY ID");
    System.out.println("=".repeat(50));
    
    System.out.print("Enter Message ID to search: ");
    String searchID = sc.nextLine();
    
    boolean found = false;
    
    for (int i = 0; i < Message.totalMessagesStored; i++) {
        if (Message.allMessageIDs[i].equals(searchID)) {
            System.out.println("\nMessage Found!");
            System.out.println("  Recipient: " + Message.allRecipients[i]);
            System.out.println("  Message: " + Message.allMessageTexts[i]);
            found = true;
            break;
        }
    }
    
    if (!found) {
        System.out.println("\nNo message found with ID: " + searchID);
    }
  }
     public static void searchByRecipient(Scanner sc) {
    System.out.println("\n" + "=".repeat(50));
    System.out.println("SEARCH MESSAGES BY RECIPIENT");
    System.out.println("=".repeat(50));
    
    System.out.print("Enter recipient number to search: ");
    String searchRecipient = sc.nextLine();
    
    boolean found = false;
    int count = 0;
    
    for (int i = 0; i < Message.totalMessagesStored; i++) {
        if (Message.allRecipients[i].equals(searchRecipient)) {
            if (!found) {
                System.out.println("\nMessages for recipient: " + searchRecipient);
                System.out.println("-".repeat(40));
            }
            System.out.println("\nMessage " + (count + 1) + ":");
            System.out.println("  Message: " + Message.allMessageTexts[i]);
            System.out.println("  Message ID: " + Message.allMessageIDs[i]);
            found = true;
            count++;
        }
    }
    
    if (!found) {
        System.out.println("\nNo messages found for recipient: " + searchRecipient);
    } else {
        System.out.println("\nTotal messages found: " + count);
    }
  }
 public static void deleteByMessageHash(Scanner sc) {
    System.out.println("\n" + "=".repeat(50));
    System.out.println("DELETE MESSAGE BY HASH");
    System.out.println("=".repeat(50));
    
    System.out.print("Enter Message Hash to delete: ");
    String searchHash = sc.nextLine().toUpperCase();
    
    boolean found = false;
    int deleteIndex = -1;
    
    for (int i = 0; i < Message.totalMessagesStored; i++) {
        if (Message.allMessageHashes[i].equals(searchHash)) {
            deleteIndex = i;
            found = true;
            break;
        }
    }
    
    if (!found) {
        System.out.println("\nNo message found with hash: " + searchHash);
        return;
    }
    
    System.out.println("\nMessage to delete:");
    System.out.println("  Message: " + Message.allMessageTexts[deleteIndex]);
    System.out.println("  Recipient: " + Message.allRecipients[deleteIndex]);
    
    System.out.print("\nAre you sure? (yes/no): ");
    String confirm = sc.nextLine().toLowerCase();
    
    if (confirm.equals("yes")) {
        for (int i = deleteIndex; i < Message.totalMessagesStored - 1; i++) {
            Message.allMessageIDs[i] = Message.allMessageIDs[i + 1];
            Message.allRecipients[i] = Message.allRecipients[i + 1];
            Message.allMessageTexts[i] = Message.allMessageTexts[i + 1];
            Message.allMessageHashes[i] = Message.allMessageHashes[i + 1];
        }
        
        Message.totalMessagesStored--;
        System.out.println("\n Message successfully deleted");
    } else {
        System.out.println("\nDeletion cancelled.");
    }
  }
 public static void displayFullReport() {
    System.out.println("\n" + "=".repeat(60));
    System.out.println("FULL REPORT OF ALL STORED MESSAGES");
    System.out.println("=".repeat(60));
    
    if (Message.totalMessagesStored == 0) {
        System.out.println("No stored messages found.");
        return;
    }
    
    System.out.println("\n" + String.format("%-15s %-20s %-30s %-15s", 
                       "Message Hash", "Recipient", "Message", "Message ID"));
    System.out.println("-".repeat(80));
    
    for (int i = 0; i < Message.totalMessagesStored; i++) {
        String hash = Message.allMessageHashes[i];
        String recipient = Message.allRecipients[i];
        String message = Message.allMessageTexts[i];
        String id = Message.allMessageIDs[i];
        
        if (message.length() > 27) {
            message = message.substring(0, 24) + "...";
        }
        
        System.out.println(String.format("%-15s %-20s %-30s %-15s", 
                         hash, recipient, message, id));
    }
    
    System.out.println("\n" + "=".repeat(60));
    System.out.println("SUMMARY");
    System.out.println("=".repeat(60));
    System.out.println("Total Messages Stored: " + Message.totalMessagesStored);
    System.out.println("Total Messages Sent: " + sentCount);
    System.out.println("Total Messages Disregarded: " + disregardedCount);
    System.out.println("Total Messages Stored: " + storedCount);
  }
}