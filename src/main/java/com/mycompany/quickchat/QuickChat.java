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
                return "Message succesfully sent";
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
    
}
public class QuickChat {

    // Arrays and Variables
    public static Message[] sentMessages = new Message[100];
    public static int messageIndex = 0;
    public static boolean loggedIn = false;

    // Login Object
    public static login quickChat = new login();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=".repeat(50));
        System.out.println("WELCOME TO QUICKCHAT");
        System.out.println("=".repeat(50));

        boolean authenticated = false;

        // Registration/Login Menu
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

        // Main Menu
        while (true) {

            System.out.println("\n" + "=".repeat(30));
            System.out.println("MENU");
            System.out.println("=".repeat(30));
            System.out.println("1. Send Messages");
            System.out.println("2. Show Recently Sent Messages");
            System.out.println("3. Quit");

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

    // Register User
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

    // Login Existing User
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

    // Send Message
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
            messageIndex++;

            msg.storeMessage();

            System.out.println("\n" + "=".repeat(40));
            System.out.println("Message sent successfully!");
            System.out.println("=".repeat(40));

            System.out.println(msg.printMessage());
        }
    }
}   