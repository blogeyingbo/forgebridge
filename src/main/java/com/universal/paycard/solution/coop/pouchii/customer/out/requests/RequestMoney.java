/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.universal.paycard.solution.coop.pouchii.customer.out.requests;

  
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.sql.Connection;
import org.json.JSONObject;

/**
 *
 * @author BOLAJI-OGEYINGBO
 */
public class RequestMoney  extends   RequestBase {
     
       
    @NotBlank(message = "Currency cannot be null or empty")
    @Size(min=3,  max=3, message="Currency must be three (3) letter code")
    private  String  currency = "-"; 
    
     @Positive(message = "Request amount must be a positive number")    
    @Digits(integer = 8, fraction = 2, message = "Request amount must consist of digit value only")
    private  BigDecimal  requestAmount = new BigDecimal(0.00); 
    
    @NotBlank(message = "Recipient wallet cannot be null or empty") @Pattern(regexp="[0-9]")
    @Size(min=4,  max=4, message="Recipient wallet must be ten (10) digits")
    private  String  recipientWallet = "-"; 
    
    @NotBlank(message = "Source wallet number cannot be null or empty") @Pattern(regexp="[0-9]")
    @Size(min=4,  max=4, message="Source wallet number must be ten (10) digits")
    private  String  sourceWalletNumber = "-"; 
    
    @NotBlank(message = "Reason cannot be null or empty")
    private  String  reason = "Request Money"; 
   
     
    
    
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
    
     
     
     
    public  static  RequestMoney  readFromJSON(String  inObjectJSON){ 
        RequestMoney  requestMoney  =  null;
        ObjectMapper objectMapper = new ObjectMapper();
        try{
              objectMapper.setVisibility(PropertyAccessor.FIELD, JsonAutoDetect.Visibility.ANY);
              requestMoney = objectMapper.readValue(inObjectJSON, RequestMoney.class);
            }catch(Exception ex){
                  ex.printStackTrace();
            }finally{
               objectMapper = null;
            }
        return  requestMoney;
    }
      
    
    
    
    public  String  getCurrency(){
        return  currency;
    }
    
    public  BigDecimal  getRequestAmount(){
        return  requestAmount;
    }
    
    public  String  getRecipientWallet(){
        return  recipientWallet;
    }
    
    public  String  getSourceWalletNumber(){
        return  sourceWalletNumber;
    }
     
    public  String  getReason(){
        return  reason;
    }
    
      
    
    
    
    
    
    public  void  setCurrency(String  inCurrency){
           currency = inCurrency;
    }
    
    public  void  setRequestAmount(BigDecimal  inRequestAmount){
           requestAmount = inRequestAmount;
    }
    
    public  void  setRecipientWallet(String  inRecipientWallet){
          recipientWallet = inRecipientWallet;
    }
    
    public  void  setSourceWalletNumber(String  inSourceWalletNumber){
           sourceWalletNumber = inSourceWalletNumber;
    }
     
    public  void  setReason(String  inReason){
           reason = inReason;
    }

    /**
     * @return the requestReference
     */
    public String getRequestReference() {
        return requestReference;
    }

    /**
     * @param requestReference the requestReference to set
     */
    public void setRequestReference(String requestReference) {
        this.requestReference = requestReference;
    }
    
    
    
    
}
