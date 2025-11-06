/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.universal.paycard.solution.coop.pouchii.call.services.test.correct.data;


   
import com.universal.paycard.solution.coop.pouchii.service.base.AuthourizationInterface;
import static com.universal.paycard.solution.coop.pouchii.service.base.AuthourizationInterface.REQUEST_APPLICATION_CODE;
import static com.universal.paycard.solution.coop.pouchii.service.base.AuthourizationInterface.REQUEST_CHANNEL;
import static com.universal.paycard.solution.coop.pouchii.service.base.AuthourizationInterface.REQUEST_CHANNEL_ID;
import static com.universal.paycard.solution.coop.pouchii.service.base.AuthourizationInterface.REQUEST_CHANNEL_TYPE;
import static com.universal.paycard.solution.coop.pouchii.service.base.AuthourizationInterface.REQUEST_PARTNER_CODE;
import org.json.JSONObject; 
/**
 *
 * @author BOLAJI-OGEYINGBO
 */
public class AuthourizationLiveData   extends     AuthourizationInterface {
     
    
  public static  final String   LOGIN       = "/rest/api/integration/authentication/credential";      // POST
  public static  final String   LOG_OUT  =   "/rest/api/authentication/logout";    // POST
  public static  final String   UPDATE_PASSWORD_REQUEST  =   "/rest/api/authentication/update/password";   // POST
  public static  final String   CHANGE_PASSWORD_REQUEST  =   "/rest/api/authentication/change/password";   // POST
  public static  final String   PASSWORD_RESET  =   "/rest/api/authentication/reset/password";   // POST
  
  public static  final String   CREATE_AUTHOURIZATION_PIN    = "/rest/api/authentication/create/transaction/pin";     // POST
  public static  final String   CHANGE_AUTHOURIZATION_PIN  = "/rest/api/authentication/change/transaction/pin";     // POST
  public static  final String   VERIFY_MY_PASSWORD  = "/rest/api/authentication/verify/my/password";     // POST
  public static  final String   FORGOT_TRANSACTION_PIN  = "/rest/api/authentication/reset/transaction/pin";     // POST
  public static  final String   SEND_RESET_PIN_REQUEST  = "/rest/api/generate/authentication/request";     // POST
  
  
  
   
  
  

  
    public  static JSONObject  getMerchantLoginTestData(){
        return  new JSONObject()
            .put("requestChannelId", REQUEST_CHANNEL_ID)
            .put("requestChannel", REQUEST_CHANNEL)
            .put("requestChannelType", REQUEST_CHANNEL_TYPE)
            .put("requestApplicationCode", REQUEST_APPLICATION_CODE)
            .put("requestApplicationModule", REQUEST_APPLICATION_MODULE)
            .put("requestPartnerCode", REQUEST_PARTNER_CODE)
            .put("username", "PUB_STSL_OZB4T506GNCRD79")
            .put("password", "uwLUp+I+252DsVWZPcAL2d6QP35Pe89HCCFThGtpbbs=") 
            .put("rememberMe", true);
    } 
    
    
    
    public  static JSONObject  getUpdatePasswordRqstTestData(){
        return  new JSONObject()
            .put("requestChannelId", REQUEST_CHANNEL_ID)
            .put("requestChannel", REQUEST_CHANNEL)
            .put("requestChannelType", REQUEST_CHANNEL_TYPE)
            .put("requestApplicationCode", REQUEST_APPLICATION_CODE)
            .put("requestApplicationModule", REQUEST_APPLICATION_MODULE)
            .put("requestPartnerCode", REQUEST_PARTNER_CODE) 
            .put("password", "MoneyBag123#") 
            .put("confirmPassword", true)
            .put("requestAuthourization", new JSONObject()
                                                   .put("verificationEvent", "")
                                                   .put("verificationReference", "")
                                                   .put("verificationCode", "")
                                                   .put("authorizationType", ""));
    }
    
    
    
     public  static JSONObject  getChangePasswordRqstTestData(){
        return  new JSONObject()
            .put("requestChannelId", REQUEST_CHANNEL_ID)
            .put("requestChannel", REQUEST_CHANNEL)
            .put("requestChannelType", REQUEST_CHANNEL_TYPE)
            .put("requestApplicationCode", REQUEST_APPLICATION_CODE)
            .put("requestApplicationModule", REQUEST_APPLICATION_MODULE)
            .put("requestPartnerCode", REQUEST_PARTNER_CODE)
            .put("oldPassword", "")
            .put("password", "MoneyBag123#") 
            .put("confirmPassword", true);
    }
     
     
     
     public  static JSONObject  getPasswordResetTestData(){
        return  new JSONObject()
            .put("requestChannelId", REQUEST_CHANNEL_ID)
            .put("requestChannel", REQUEST_CHANNEL)
            .put("requestChannelType", REQUEST_CHANNEL_TYPE)
            .put("requestApplicationCode", REQUEST_APPLICATION_CODE)
            .put("requestApplicationModule", REQUEST_APPLICATION_MODULE)
            .put("requestPartnerCode", REQUEST_PARTNER_CODE)
            .put("username", "") 
            .put("generateAndSendPassword", true);
    }
    
     
     
     public  static JSONObject  getCreateAuthourizationPinTestData(){
        return  new JSONObject()
            .put("requestChannelId", REQUEST_CHANNEL_ID)
            .put("requestChannel", REQUEST_CHANNEL)
            .put("requestChannelType", REQUEST_CHANNEL_TYPE)
            .put("requestApplicationCode", REQUEST_APPLICATION_CODE)
            .put("requestApplicationModule", REQUEST_APPLICATION_MODULE)
            .put("requestPartnerCode", REQUEST_PARTNER_CODE)
            .put("pin", "") 
            .put("confirmPin", "") ;
    }
     
     
     
     public  static JSONObject  getChangeAuthourizationPinTestData(){
        return  new JSONObject()
            .put("requestChannelId", REQUEST_CHANNEL_ID)
            .put("requestChannel", REQUEST_CHANNEL)
            .put("requestChannelType", REQUEST_CHANNEL_TYPE)
            .put("requestApplicationCode", REQUEST_APPLICATION_CODE)
            .put("requestApplicationModule", REQUEST_APPLICATION_MODULE)
            .put("requestPartnerCode", REQUEST_PARTNER_CODE)
            .put("currentPin", "") 
            .put("newPin", "") 
            .put("confirmPin", "") ;
    }
     
     
     
     public  static JSONObject  getVerifyMyPasswordTestData(){
        return  new JSONObject()
            .put("requestChannelId", REQUEST_CHANNEL_ID)
            .put("requestChannel", REQUEST_CHANNEL)
            .put("requestChannelType", REQUEST_CHANNEL_TYPE)
            .put("requestApplicationCode", REQUEST_APPLICATION_CODE)
            .put("requestApplicationModule", REQUEST_APPLICATION_MODULE)
            .put("requestPartnerCode", REQUEST_PARTNER_CODE)
            .put("password", "");
    }
     
     
     
     
     public  static JSONObject  getForgotTransactionPinTestData(){
        return  new JSONObject()
            .put("requestChannelId", REQUEST_CHANNEL_ID)
            .put("requestChannel", REQUEST_CHANNEL)
            .put("requestChannelType", REQUEST_CHANNEL_TYPE)
            .put("requestApplicationCode", REQUEST_APPLICATION_CODE)
            .put("requestApplicationModule", REQUEST_APPLICATION_MODULE)
            .put("requestPartnerCode", REQUEST_PARTNER_CODE)
            .put("securityAnswer", "") 
            .put("pin", "");
    }
     
     
     
     public  static JSONObject  getSendRequestPinResetTestData(){
        return  new JSONObject()
            .put("requestChannelId", REQUEST_CHANNEL_ID)
            .put("requestChannel", REQUEST_CHANNEL)
            .put("requestChannelType", REQUEST_CHANNEL_TYPE)
            .put("requestApplicationCode", REQUEST_APPLICATION_CODE)
            .put("requestApplicationModule", REQUEST_APPLICATION_MODULE)
            .put("requestPartnerCode", REQUEST_PARTNER_CODE)
            .put("verificationEvent", "PinReset");
    }
     
     
     
     
     
     
     
     
     
     
     
         
             
}
