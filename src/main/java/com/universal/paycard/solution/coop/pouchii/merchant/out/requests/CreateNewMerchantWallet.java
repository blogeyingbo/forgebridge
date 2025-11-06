/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.universal.paycard.solution.coop.pouchii.merchant.out.requests;
 
  
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.databind.ObjectMapper; 
import java.sql.Connection;
// import org.json.JSONObject;

import  com.universal.paycard.solution.coop.pouchii.base.RequestBase;
import org.json.JSONObject;

/**
 *
 * @author BOLAJI-OGEYINGBO
 */
public class CreateNewMerchantWallet   extends   RequestBase   {
         
    private  String  walletName = "-";
    private  boolean  createNubanAccount = true;
    private  String  currency = "NGN";
     
    
    
    
   public  final  JSONObject  convertToJSON(){
        JSONObject  returnedJson =  null;
        ObjectMapper objectMapper = new ObjectMapper();
        try{
             objectMapper.setVisibility(PropertyAccessor.FIELD, JsonAutoDetect.Visibility.ANY);
           returnedJson =  new JSONObject(objectMapper.writeValueAsString(this));
        }catch(Exception ex){
            ex.printStackTrace();
        }finally{
            objectMapper = null;
        }
      return  returnedJson;
    }
    
   
   
      
    
    
     public  void  setWalletName(String  inWalletName){
            walletName = inWalletName;
    }
    
    
    public  void  setCreateNubanAccount(boolean  inCreateNubanAccount){
            createNubanAccount = inCreateNubanAccount;
    }
    
    
    public  void  setCurrency(String  inCurrency){
            currency = inCurrency;
    }
    
    
    
    
    
    public  String  getWalletName(){
        return   walletName;
    }
    
    
    public  boolean  getCreateNubanAccount(){
        return   createNubanAccount;
    }
    
    
    public  String  getCurrency(){
        return   currency;
    }
    
    
    
    
    
    
    
    
}
