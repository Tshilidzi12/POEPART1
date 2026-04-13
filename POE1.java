/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.poe1;

/**
 *
 * @author Ndala
 */

import java.util.Scanner;
public class POE1 {
   static Scanner input = new Scanner(System.in);
   static loginclass loggedInUser=null;
   static Registration registeredUser =null;
   
   public static void main(String[] args) {
       int choice;
       do{
        
        System.out.println("\n=====Menue=====");
        System.out.println("1.Registration");
        System.out.println("2.Login");
        System.out.println("3.Exit");
        System.out.print("Enter menue Option");
        
        choice = input.nextInt();
        input.nextLine();
        
        switch (choice){
            case 1:
                doRegistration();
                break; 
            case 2:
                doLogin();
                break;
            case 3:
                System.out.println("BYE!");
                break;
                default:
                System.out.println("Option isnt available only 1 ,2 or 3 are choices that you can choose");
                }
       }while(choice !=3);
   }
       
     static void doRegistration(){
         Registration reg = new Registration();
    
    
    
    System.out.println("\n=====Registration======");
    
         System.out.println("Enter First Name");
         reg.setfirstName(input.nextLine());
         
         System.out.println("Enter Last Name");
         reg.setlastName(input.nextLine());
        
         String username;
         while (true){
             System.out.println("Enter a username that must be les  or equal to 5 characters and containds a underscore(_):");
             
            username = input.nextLine();
      if (reg.checkusername(username)){
          reg.setusername(username);
          System.out.println("Username corrctly captured ");
            break;
        }else{
            System.out.println("Username is not correctly formated please insure that your username contains undescore and is no more than five charcters in lenght");
        } 
         }
        
        String Password;
        while(true){
            System.out.println("Enter a password that 8 or more characters long contains a upper case letter a Digit and a specail character");
            Password =input.nextLine();
        
        
        if(reg.checkPasswordFormat(Password)){
            reg.setpassword(Password);
            System.out.println("Password correctly captured");
            break;
        }else{
            System.out.println("Password is not correctly formatted please ensure that the password coantains at least eight characters a cappital letter a number and a specail character");
        }
        }
        
        
        while(true){
            System.out.println("Enter Phone Number");
        String phonenumber = input.nextLine();
        
        if (reg.checkphoneNumber(phonenumber)){
            reg.setphonenumber(phonenumber);
            System.out.println("Cell phone number successsfuly added ");
            break;
            
        }else{
            System.out.println("cellphone number incorrectly formated or does not contain international code ");
        }
    }
        
        registeredUser=reg;
        loggedInUser=new loginclass(reg.getusername(),reg.getpassword(),reg.getFirstName(),reg.getLastName());
         System.out.println("You have completed the registration process head to Login");
        }
        
    static void doLogin(){
        if (loggedInUser == null){
            System.out.println("Acount cannot be found pls register your account first then try again");
            return;
        }
        System.out.println("\n=====LOGIN=====");
        
        
        System.out.println("Enter username ");
        String username = input.nextLine();
        System.out.println("Enter password ");
        String password =input.nextLine();
        
        
        if (loggedInUser.login(username,password)){
            System.out.println("Welcome"+loggedInUser.getFirstName()+""+loggedInUser.getLastName()+" "+"its nice to see you" );
    }else{
            
            System.out.println("Username or assword is incorrect please try agian");
}
        
    
    }



}
    
    

    
    
    
    





