/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.universal.forge.forgebridge.dai;

import com.universal.forge.forgebridge.pojo.Authourization;
import java.sql.ResultSet;

/**
 *
 * @author bolaj
 */
public abstract class AuthourizationInterface {
    
     public  final   static boolean  LIVE  =  true;
     public  final   static boolean  TEST  =  false;
    
    
     public   static  Authourization     mapAuthRow(ResultSet rs) {
          
         Authourization   outAuth  =  new   Authourization();
         
        try{

             while(rs.next()){
                 
                outAuth.setId(rs.getLong("id")); 
                outAuth.setPartnerCode(rs.getString("partner_code")); 
                outAuth.setStatus(rs.getString("status"));
                outAuth.setIsLive(rs.getBoolean("is_live"));
                outAuth.setUsername(rs.getString("username"));
                outAuth.setPassword(rs.getString("password")); 
                               
             }
        }catch(Exception ex){
            ex.printStackTrace();
        } 
      return  outAuth;
    }
     
     
     
     
     
     
    
}
