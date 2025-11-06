/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.universal.paycard.solution.coop.pouchii.merchant.out.requests;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.databind.ObjectMapper;
import  com.universal.paycard.solution.coop.pouchii.base.RequestBase;
import org.json.JSONObject;

/**
 *
 * @author bolaj
 */
public class CreateSchemeProviderReq   extends RequestBase   {
    
   public  String   providerName;
   public  String   providerChannel;
   public  String   institutionalCode;
   public  String   status;
    public  String   baseURL;
   public  String   baseURL2;
   public  String   baseURL3;
   public  String   baseURL4;
   
   
   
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
