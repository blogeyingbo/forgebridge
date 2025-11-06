/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.universal.paycard.solution.coop.pouchii.merchant.out.requests;
 
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.databind.ObjectMapper;  
import org.json.JSONObject;

import  com.universal.paycard.solution.coop.pouchii.base.RequestBase;

/**
 *
 * @author BOLAJI-OGEYINGBO
 */
public class SendMerchResetPinReq   extends   RequestBase  {
      
    private  String  verificationEvent = "PinReset";
     
     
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
    
    
    public  final  String  convertToJSONString(){
        String  returnedJsonString =  null;
        ObjectMapper objectMapper = new ObjectMapper();
        try{
            objectMapper.setVisibility(PropertyAccessor.FIELD, JsonAutoDetect.Visibility.ANY);
            returnedJsonString  =   objectMapper.writeValueAsString(this);
        }catch(Exception ex){
            ex.printStackTrace();
        }finally{
            objectMapper = null;
        }
      return  returnedJsonString;
    }
     
     
  
     
     
     
    public  static  SendMerchResetPinReq  readFromJSON(String  inObjectJSON){ 
        SendMerchResetPinReq  sendMerchResetPinReq  =  null;
        ObjectMapper objectMapper = new ObjectMapper();
        try{
              objectMapper.setVisibility(PropertyAccessor.FIELD, JsonAutoDetect.Visibility.ANY);
              sendMerchResetPinReq = objectMapper.readValue(inObjectJSON, SendMerchResetPinReq.class);
            }catch(Exception ex){
                  ex.printStackTrace();
            }finally{
               objectMapper = null;
            }
        return  sendMerchResetPinReq;
    }
 
    
    public  String  getVerificationEvent(){
        return  verificationEvent;
    }
    
    
    public  void  setVerificationEvent(String  inVerificationEvent){
           verificationEvent =  inVerificationEvent;
    }
    
    
    
}
