/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.universal.paycard.solution.coop.pouchii.merchant.out.requests;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.RequestBase;
import org.json.JSONObject;

/**
 *
 * @author bolaj
 */
public class CreateSchemeOpWalletReq   extends  RequestBase  {
    
    
    public  String schemeId;
    public  int   merchantId =  -1;
    public  int   partnerId =  -1;
    public  int   applicationId =  -1;
    
     public  String walletName;
    public  String curency =  "NGN";
    
    public  boolean  status =  true;
    
    public  String walletOperationFlow = "Any";
    public  String  walletNumber;
    
    
   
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
