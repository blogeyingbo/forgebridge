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
public class CreateMerchantAuthPin   extends   RequestBase  {
     
    private  String  pin = "-";
    private  String  confirmPin = "-";
    
      
     
    
    public  void  setPin(String  inPin){
        pin =  inPin;
    }
    
    
    public  void  setConfirmPin(String  inConfirmPin){
        confirmPin =  inConfirmPin;
    }
    
    
    
    public  String  getPin(){
       return  pin;
    }
    
    
    public  String  getConfirmPin(){
        return  confirmPin;
    }
    
    
}
