/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.poe1;

/**
 *
 * @author Ndala
 */
public class Registration {
    private String username;
    private String password;
    private String phoneNumber;
    private String firstName;
    private String lastName;
    
    
    public void setfirstName(String firstName){
        this.firstName=firstName;
    }
    public String getFirstName(){
        return firstName;
    }
            
    public void setlastName(String lastName){
        this.lastName=lastName;
    }
    public String getLastName(){
        return lastName;
    }
    
    
    public void setusername(String username){
        this.username=username;
    }
    public String getusername(){
        return this.username;
    }
    
    public void setpassword(String password){
        this.password=password;
    }
    public String getpassword(){
        return this.password;
    }
    public void setphonenumber(String phoneNumber){
        this.phoneNumber=phoneNumber;
        
    }
    public String getphoneNumber(){
        return this.phoneNumber;
    }
    
    public boolean checkusername(String username){
        return username.contains("_")&&username.length()<=5;
    }
    public boolean checkPasswordFormat(String password){
        return password.matches("^(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,}$");
    }
    public boolean checkphoneNumber(String phoneNumber){
        return phoneNumber.matches("^\\+27\\d{9}$");
    }
   
    
    
}


