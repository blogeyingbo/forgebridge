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
import org.json.JSONObject;

/**
 *
 * @author bolaj
 */
public class SendMoney   extends   RequestBase {
    
     @Positive(message = "Trxn amount must be a positive number")    
    @Digits(integer = 8, fraction = 2, message = "Trxn amount must consist of digit value only")
    public  BigDecimal  trxnAmount = new BigDecimal(0.00);
     
     @JsonIgnore
     public  String  transactionReference = "";
    
    public  String  customerReference = "";
    
    public  String  narration = "-";
    
    
    
    @NotBlank(message = "Currency cannot be null or empty")
    @Size(min=3,  max=3, message="Currency must be three (3) letter code")
    public  String  currency = "NGN";
    
    @NotBlank(message = "Source account cannot be null or empty") @Pattern(regexp="[0-9]")
    @Size(min=4,  max=4, message="Source account must be ten (10) digits")
    public  String  sourceAccount = "-";
    
    @NotBlank(message = "Source account type cannot be null or empty")
    public  final String  sourceAccountType = "Wallet";
    
    public  boolean  saveBeneficiary = true;
     
    @NotBlank(message = "Recipient account cannot be null or empty") @Pattern(regexp="[0-9]")
    @Size(min=4,  max=4, message="Beneficiary account must be ten (10) digits")
    public  String  recipientAccount = "-";
    
    @NotBlank(message = "Recipient account name cannot be null or empty")
    public  String  recipientAccountName = "-";
    
    @NotBlank(message = "Recipient bank code cannot be null or empty")  
    public  String  recipientBankCode = "-";  // Bankcode or Wallet
    
    @NotBlank(message = "Recipient account type cannot be null or empty")
    public final String  recipientAccountType = "Bank";  
  
    @NotBlank(message = "Transaction PIN cannot be null or empty") @Pattern(regexp="[0-9]")
    @Size(min=4,  max=4, message="Transaction PIN must be four (4) digits")
    public  String  trxnPin = "1234";   
    
    
    public  boolean  chargeMyBonusWallet = false;  
    public  BigDecimal  amountChargedFromBonusWallet = new BigDecimal(0.00);  
    
    
    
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
    
    
    
    public  static  SendMoneyToWallet  readFromJSON(String  inObjectJSON){ 
        SendMoneyToWallet  sendMoneyToWallet  =  null;
        ObjectMapper objectMapper = new ObjectMapper();
        try{
              objectMapper.setVisibility(PropertyAccessor.FIELD, JsonAutoDetect.Visibility.ANY);
              sendMoneyToWallet = objectMapper.readValue(inObjectJSON, SendMoneyToWallet.class);
            }catch(Exception ex){
                  ex.printStackTrace();
            }finally{
               objectMapper = null;
            }
        return  sendMoneyToWallet;
    }
      
    
    
}
