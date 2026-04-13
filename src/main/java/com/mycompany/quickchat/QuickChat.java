/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quickchat;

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
       if (UserPassword == null || UserPassword.length()>=8){
           
           boolean hasCapital = ! UserPassword.equals(UserPassword.toLowerCase());
    
    boolean hasNumber = UserPassword.matches(".*\\d.*");
    boolean hasSpecial = ! UserPassword.matches("[A-Za-z0-0]*");
        return true;
       }else{
           System.out.println("Password is not correctly formatted; please ensure that the password contains ar least eight characters, a capital letter, a number, and a special character.");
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

    
}
public class QuickChat {

    public static void main(String[] args) {
        
        Scanner enterMenu =new Scanner(System.in);
        login QuickChat = new login();
        int choice;        
        
        do{
        System.out.println("\n=======MENU========");
        System.out.println("1.Register");
        System.out.println("2.Login");
        System.out.println("3.Exit");
        
        System.out.println("Enter Menu option");
        choice =enterMenu.nextInt();
        switch(choice){
            case 1:
                QuickChat.registeruser();
                break;
            case 2:
                QuickChat.userlogin();
                break;
            case 3:
                System.out.println("Goodbye");
                break;
            default:
                System.out.println("Invalid choice");
        }
    }while(choice!=3);{
        enterMenu.close();
    }
   }
}
