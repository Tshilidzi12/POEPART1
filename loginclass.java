/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.poe1;

/**
 *
 * @author Ndala
 */
public class loginclass {
    private String savedUsername;
    private String savedPassword;
    private String firstName;
    private String lastName;
    
    public loginclass(String username ,String password, String firstName,String lastName){
        this.savedUsername=username;
        this.savedPassword=password;
        this.firstName=firstName;
        this.lastName=lastName;
    }
    public boolean login(String username,String password){
        return savedUsername.equals(username)&& savedPassword.equals(password);
    }
    public String getFirstName(){return firstName;}
    public String getLastName(){return lastName;}

   
            
}
