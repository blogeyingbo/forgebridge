/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.universal.forge.forgebridge.utils;

/**
 *
 * @author bolaj
 */

import java.util.UUID;
import java.security.SecureRandom;


public class RandomStringUtil {
    
    
       public  static  String  generateRandomStr(){
           // Generate a random UUID
             UUID uuid = UUID.randomUUID();

            // Convert the UUID to a string
           String randomString = uuid.toString();
           System.out.println("Random String (UUID): " + randomString);
           
           return   randomString;
       }
       
       
       
       public static  String  generateSecureRandomStr(){
                int length = 16;
                String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*()";
                SecureRandom random = new SecureRandom();
                StringBuilder sb = new StringBuilder(length);

                for (int i = 0; i < length; i++) {
                    int randomIndex = random.nextInt(characters.length());
                    sb.append(characters.charAt(randomIndex));
                }

                String randomString = sb.toString();
                System.out.println("Random String (SecureRandom): " + randomString); 
            return  randomString;
        }
       
       
       
       
       public static  long  generateSecureRandomNum(){
                int length = 10;
                String characters = "0123456789";
                SecureRandom random = new SecureRandom();
                StringBuilder sb = new StringBuilder(length);

                for (int i = 0; i < length; i++) {
                    int randomIndex = random.nextInt(characters.length());
                    sb.append(characters.charAt(randomIndex));
                }

                String randomString = sb.toString();
                System.out.println("Random String (SecureRandom): " + randomString); 
            return  Long.valueOf(randomString);
        }
       
    
       
       
    public static void main(String[] args) {
        
      //  System.out.println("Random String (UUID): " + randomString);
        
        System.out.println(generateSecureRandomNum());
    }
    
}
