/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.universal.forge.forgebridge.pojo;

import com.universal.forge.forgebridge.dai.AuthourizationInterface;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

/**
 *
 * @author bolaj
 */
public class Authourization  extends  AuthourizationInterface {
        
    private  long id = -1;
    
    private  String  partnerCode;
    
    private  String  status;
    
    private  boolean  isLive = false;
    
    private  boolean  isActive = false;
    
    private  String  username;
    
    private   String  password;
    
    private   String  bearerToken;
    
    private   String   refreshToken;
    
    private   int   responseCode = 401;

    /**
     * @return the id
     */
    public long getId() {
        return id;
    }

    /**
     * @return the partnerCode
     */
    public String getPartnerCode() {
        return partnerCode;
    }

    /**
     * @return the isLive
     */
    public boolean isIsLive() {
        return isLive;
    }

    /**
     * @return the username
     */
    public String getUsername() {
        return username;
    }

    /**
     * @return the password
     */
    public String getPassword() {
        return password;
    }
      public   static  Authourization    fetchAuthourization(Connection conn){
        
             Statement stmt = null; 
             ResultSet rs = null;
             Authourization    auth =  null;
       
             StringBuilder    selectQuery  =  new  StringBuilder(200);
             selectQuery.append(" SELECT  id,  partner_code, status, is_live,  username, password "); 
             selectQuery.append("  FROM  login_credentials  WHERE  is_active  = true "); 
                
            try{
                 stmt = conn.createStatement();
                 rs = stmt.executeQuery(String.format(selectQuery.toString()));
                 auth  = AuthourizationInterface.mapAuthRow(rs);
            
            }catch(Exception ex){
               ex.printStackTrace();
            }finally{
                 try{
                     rs.close();  rs = null;
                     stmt.close();  stmt = null;
                     selectQuery = null;
                 }catch(Exception ers){
                     ers.printStackTrace();
                 }
             }
        return  auth;
    }
    
      
      
   

    /**
     * @param id the id to set
     */
    public void setId(long id) {
        this.id = id;
    }

    /**
     * @param partnerCode the partnerCode to set
     */
    public void setPartnerCode(String partnerCode) {
        this.partnerCode = partnerCode;
    }

    /**
     * @param isLive the isLive to set
     */
    public void setIsLive(boolean isLive) {
        this.isLive = isLive;
    }

    /**
     * @param username the username to set
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * @param password the password to set
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * @return the status
     */
    public String getStatus() {
        return status;
    }

    /**
     * @param status the status to set
     */
    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * @return the isActive
     */
    public boolean isIsActive() {
        return isActive;
    }

    /**
     * @param isActive the isActive to set
     */
    public void setIsActive(boolean isActive) {
        this.isActive = isActive;
    }

    /**
     * @return the bearerToken
     */
    public String getBearerToken() {
        return bearerToken;
    }

    /**
     * @param bearerToken the bearerToken to set
     */
    public void setBearerToken(String bearerToken) {
        this.bearerToken = bearerToken;
    }

    /**
     * @return the refreshToken
     */
    public String getRefreshToken() {
        return refreshToken;
    }

    /**
     * @param refreshToken the refreshToken to set
     */
    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }

    /**
     * @return the responseCode
     */
    public int getResponseCode() {
        return responseCode;
    }

    /**
     * @param responseCode the responseCode to set
     */
    public void setResponseCode(int responseCode) {
        this.responseCode = responseCode;
    }
      
       

    
   
   

     
    
    
    
}
