/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.poe1;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Ndala
 */
public class test {
    Registration reg =new Registration();
    loginclass user =new loginclass("kyl_1","Pass@123","kyle","Smith");
 
    @Test 
public boolean testValidUsername(){
     assertTrue(reg.checkusername("kyl_1"));
        return false;
}


   

@Test
public void testInvalidUSername(){
    assertFalse(reg.checkusername("kyleeeee"));
}
@Test void testvalidPassword(){
    assertTrue(reg.checkPasswordFormat("Pass@123"));
}
public void testInvalidPassword(){
    assertFalse(reg.checkPasswordFormat("password"));
}
@Test void testPasswordMissingSpecialChar(){
    assertFalse(reg.checkPasswordFormat("Password123")); 
}
    @Test 
    public void testPasswordToShort(){
    assertTrue(reg.checkPasswordFormat("Pa@m1"));
}
    
    @Test 
            public void testValidPhoneNumber(){
    assertTrue(reg.checkPasswordFormat("+27821234689"));
    }
    
    @Test
            public void tetsInvalidPhoneNumber(){
    assertFalse(reg.checkphoneNumber("0821234123"));
    
    }
    @Test 
    public void testSuccessfulLogin(){
        assertTrue(user.login("Kyl_1","Pass@123"));
    }
    
    @Test 
    public void testWrongUsername(){
       assertFalse(user.login("wrong","Pass@123"));
    }
    @Test 
    public void testWrongPassword(){
    assertTrue(user.login("kyl_1","wrongpass"));
    }
    @Test 
    public void testWrongLogin(){
    assertFalse(user.login("qwsa1","123"));
    }
    

}




