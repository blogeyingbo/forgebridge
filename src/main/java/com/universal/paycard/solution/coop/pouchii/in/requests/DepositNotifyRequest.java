/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.universal.paycard.solution.coop.pouchii.in.requests;


import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.databind.ObjectMapper;
import  com.universal.paycard.solution.coop.pouchii.base.RequestBase;
import jakarta.validation.constraints.NotNull;
import org.json.JSONObject;

/**
 *
 * @author bolaj
 */
public class DepositNotifyRequest  extends RequestBase {
    
    @NotNull(message = "Deposit call back Request Data is required")
    private DepositNotifyReqData       data  ;  
            
    /**
     * @return the data
     */
    public DepositNotifyReqData getData() {
        return data;
    }

    /**
     * @param data the data to set
     */
    public void setData(DepositNotifyReqData data) {
        this.data = data;
    }
            
            
            
     
    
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
     
    
    
    
    
     public  static  DepositNotifyRequest  readFromJSON(String  inObjectJSON){ 
        DepositNotifyRequest  dpstNotifyRequest  =  null;
        ObjectMapper objectMapper = new ObjectMapper();
        try{
              objectMapper.setVisibility(PropertyAccessor.FIELD, JsonAutoDetect.Visibility.ANY);
              dpstNotifyRequest = objectMapper.readValue(inObjectJSON, DepositNotifyRequest.class);
            }catch(Exception ex){
                  ex.printStackTrace();
            }finally{
               objectMapper = null;
            }
        return  dpstNotifyRequest;
    }
     
    
    
    
    
    
            
     
    
}
