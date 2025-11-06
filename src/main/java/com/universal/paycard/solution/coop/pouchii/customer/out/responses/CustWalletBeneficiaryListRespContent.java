/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.universal.paycard.solution.coop.pouchii.customer.out.responses;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

/**
 *
 * @author BOLAJI-OGEYINGBO
 */
@JsonPropertyOrder({"id",  "accountName", "accountNumber", 
                       "bankCode",   "bankName", "accountType"})
public class CustWalletBeneficiaryListRespContent {
    
    @JsonProperty("id")
    private  long  id  =  -1;
    
    @JsonProperty("accountName")
    private  String  accountName;
    
    @JsonProperty("accountNumber")
    private  String  accountNumber;
    
    @JsonProperty("bankCode")
    private  String  bankCode;
    
    @JsonProperty("bankName")
    private  String  bankName;
    
    @JsonProperty("accountType")
    private  String  accountType;
    
    
    
    
    
    
    public   void  setId(long  inId){
        id  = inId;
    }
    
    
    public   void  setAccountName(String  inAccountName){
        accountName  =  inAccountName;
    }
    
    
    public   void  setAccountNumber(String  inAccountNumber){
        accountNumber  = inAccountNumber;
    }
    
    
    public   void  setBankCode(String  inBankCode){
        bankCode  = inBankCode;
    }
    
    
    public   void  setBankName(String  inBankName){
        bankName  = inBankName;
    }
    
    
    
    public   void  setAccountType(String  inAccountType){
        accountType  = inAccountType;
    }
    
    
    
    
    
    
    
    
    
     public   long  getId(){
        return   id;
    }
    
    
    public   String   getAccountName(){
        return   accountName;
    }
    
    
    public   String  getAccountNumber(){
        return   accountNumber;
    }
    
    
    public   String  getBankCode(){
        return   bankCode;
    }
    
    
    public   String  getBankName(){
        return   bankName;
    }
    
    
    
    public   String  getAccountType(){
        return   accountType;
    }
    
    
    
    
}
