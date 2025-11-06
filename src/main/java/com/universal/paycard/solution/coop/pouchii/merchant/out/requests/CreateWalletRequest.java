/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.universal.paycard.solution.coop.pouchii.merchant.out.requests;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.universal.paycard.solution.coop.pouchii.base.RequestBase;
import org.json.JSONObject;

/**
 *
 * @author bolaj
 */
public class CreateWalletRequest extends RequestBase   {
    
    
   public  String  customerReference;
   public   int   userId =  -1;
   public  int  partnerId = -1;
   public  int  applicationId =  -1;
   public  String  currency = "NGN";
   public  String  walletName;
   public  boolean  walletStatus = true;
   public  String  userType;
   public  String  firstName;
   public  String  middleName;
   public  String  lastName;
   public  String  email;
   public  String  phoneNumber;
   public  String  gender;
   public  String  city;
   public  String  state;
   public  String  dateOfBirth;
   public  String  country;
   public  String  addressLine1;
   public  String  addressLine2;
 
   
   
   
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
    
   
   
   
    
}
