/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.universal.paycard.solution.coop.pouchii.customer.out.requests;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.constraints.Past;
import org.json.JSONObject;

/**
 *
 * @author bolaj
 */
public class TellerTrxnHistoryRequest extends RequestBase {
    
     
   
   public  long[]    walletIds  = null;
   
   public  int page = 0; 
   
   public  int lastRecord = 0;
   
   public  int pageSize = 30;
   
   public   String  transEvent;
   
   public   String  transactionMode;
   
   public   String  transactionStatus;
   
   public   String  transType;
   
   public   String  transactionAmount;
   
   @Past
   public   String  transactionStartDate;
   
   @Past
   public   String  transactionEndDate;
   
   public   String  exportFormat;
   
   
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
