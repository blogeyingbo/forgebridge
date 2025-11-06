/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.universal.paycard.solution.coop.pouchii.customer.out.requests;
 
 
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.databind.ObjectMapper; 
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import java.sql.Connection;
import org.json.JSONObject;

/**
 *
 * @author BOLAJI-OGEYINGBO
 */
public class CreateMerchCustomerWallet    extends    RequestBase  {
    
    @NotBlank(message = "First name cannot be null or empty")
    @Size(min=3,   message="First name must be  3 characters or more ")   
    private  String  firstName = "-"; 
    
    private  String  middleName = "-"; 
    
    @NotBlank(message = "Last name cannot be null or empty")
    @Size(min=3,   message="Last name must be  3 characters or more ")  
    private  String  lastName = "-"; 
    
    @NotBlank(message = "Gender cannot be null or empty")
    @Size(min=4,  max=6, message="Gender must be three (4)  or six (6) characters long e.g Male / Female ")  
    private  String  gender = "Male"; 
    
    @NotBlank(message = "Currency cannot be null or empty")
    @Size(min=3,  max=3, message="Currency must be three (3) letter code")  
    private  String  currency = "NGN"; 
    
    public  String   customerReference;
    
    private  String  bvn = ""; 
    
    @Email
    @NotBlank(message = "Email address cannot be null or empty")
    private  String  emailAddress = "-"; 
    
    @NotBlank(message = "Mobile number cannot be null or empty")
    private  String  mobileNumber = "-"; 
    
    @NotBlank(message = "Address cannot be null or empty")
    private  String  address = "-"; 
    
    @JsonIgnore
    private  String  walletType = "CUSTOMER"; 
    
    private  String  walletName = "-"; 
    
    private  boolean  createNubanAccount = true; 
    
    @NotNull
    @Past
    private  String  dateOfBirth = "2001-01-13"; 
     
    
    public  CreateMerchCustomerWallet(String  inWalletName, JSONObject   inJsonObj){
         
        walletName  =  inWalletName;
        
      //  customerId =  inJsonObj.getLong("customerid");
        
        if(inJsonObj.getString("customerReference") != null){
          customerReference =  inJsonObj.getString("customerReference");
        }
        if(inJsonObj.getString("firstname") != null){
            firstName =  inJsonObj.getString("firstname");
        }
        if(inJsonObj.getString("middlename") != null){
           middleName =  inJsonObj.getString("middlename");
        }
        if(inJsonObj.getString("lastname") != null){
            lastName =  inJsonObj.getString("lastname");
        }
        if(inJsonObj.getString("mobileno") != null){
            mobileNumber =  inJsonObj.getString("mobileno");
        }
        if(inJsonObj.getString("email") != null){
            emailAddress =  inJsonObj.getString("email");
        }
        if(inJsonObj.getString("firstname") != null){
            firstName =  inJsonObj.getString("firstname");
        }
        if(inJsonObj.getString("firstname") != null){
            firstName =  inJsonObj.getString("firstname");
        }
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
     
     
    
     public   final  CreateMerchCustomerWallet  readFromJSONAndLog(Connection con, final String  inObjectJSON){ 
        CreateMerchCustomerWallet   createMerchCustomerWallet  =  null;
        ObjectMapper objectMapper = new ObjectMapper();
        try{
              objectMapper.setVisibility(PropertyAccessor.FIELD, JsonAutoDetect.Visibility.ANY);
              createMerchCustomerWallet = objectMapper.readValue(inObjectJSON, CreateMerchCustomerWallet.class);
               this.logRequest(con, inObjectJSON, true);
            }catch(Exception ex){
              this.logRequest(con, inObjectJSON, false);
                  ex.printStackTrace();
            }finally{
               objectMapper = null;
            }
        return  createMerchCustomerWallet;
    }
     
     
     
    
    public  static  CreateMerchCustomerWallet  readFromJSON(String  inObjectJSON){ 
        CreateMerchCustomerWallet  createMerchCustomerWallet  =  null;
        ObjectMapper objectMapper = new ObjectMapper();
        try{
              objectMapper.setVisibility(PropertyAccessor.FIELD, JsonAutoDetect.Visibility.ANY);
              createMerchCustomerWallet = objectMapper.readValue(inObjectJSON, CreateMerchCustomerWallet.class);
            }catch(Exception ex){
                  ex.printStackTrace();
            }finally{
               objectMapper = null;
            }
        return  createMerchCustomerWallet;
    }
      
     
    
    
     
    public  String  getFirstName(){
        return  firstName;
    }
    
    public  String  getMiddleName(){
       return  middleName; 
    }
    
    public  String  getLastName(){
        return  lastName;
    }
    
    public  String  getGender(){
        return  gender;
    }
    
    public  String  getCurrency(){
        return  currency;
    }
    
    public  String  getBvn(){
        return  bvn;
    }
    
    public  String  getEmailAddress(){
        return  emailAddress;
    }
    
    public  String  getMobileNumber(){
        return  mobileNumber;
    }
    
    public  String  getAddress(){
        return  address;
    } 
    
    public  String  getWalletType(){
        return  walletType;
    }
    
    public  String  getWalletName(){
        return  walletName;
    }
    
    public  boolean  getCreateNubanAccount(){
        return  createNubanAccount;
    }
    
    public  String  getDateOfBirth(){
        return  dateOfBirth;
    } 
    
    
    
    
    
    
    
    
    
    public  void  setFirstName(String  inFirstName){
           firstName = inFirstName;
    }
    
    public  void  setMiddleName(String  inMiddleName){
          middleName = inMiddleName; 
    }
    
    public  void  setLastName(String  inLastName){
           lastName = inLastName;
    }
    
    public  void  setGender(String  inGender){
           gender = inGender;
    }
    
    public  void  setCurrency(String  inCurrency){
           currency = inCurrency;
    }
    
    public  void  setBvn(String  inBvn){
           bvn = inBvn;
    }
    
    public  void  setEmailAddress(String  inEmailAddress){
           emailAddress = inEmailAddress;
    }
    
    public  void  setMobileNumber(String  inMobileNumber){
           mobileNumber = inMobileNumber;
    }
    
    public  void  setAddress(String  inAddress){
           address = inAddress;
    } 
    
    public  void  setWalletType(String  inWalletType){
           walletType = inWalletType;
    }
    
    public  void  setWalletName(String  inWalletName){
           walletName = inWalletName;
    }
    
    public  void  setCreateNubanAccount(boolean  inCreateNubanAccount){
           createNubanAccount = inCreateNubanAccount;
    }
    
    public  void  setDateOfBirth(String  inDateOfBirth){
           dateOfBirth = inDateOfBirth;
    }
    
    
    
    
}
