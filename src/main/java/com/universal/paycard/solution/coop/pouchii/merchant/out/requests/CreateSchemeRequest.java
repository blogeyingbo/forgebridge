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
public class CreateSchemeRequest  extends RequestBase   {
    
    
   public  String   name;
   public  String   schemeCode;
   public  int   providerId =  -1;
   public  String   poolAccountNumber;
    public  String   publicKey;
   public  String   secretKey;
   public  String   encryptionKey;
   public  String   schemeMode;
   public  boolean   status = true;
   
   
   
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
