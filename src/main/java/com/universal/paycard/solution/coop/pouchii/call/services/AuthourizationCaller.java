/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.universal.paycard.solution.coop.pouchii.call.services;
 

import com.universal.paycard.solution.coop.pouchii.call.services.test.correct.data.AuthourizationTestData;
import com.universal.paycard.solution.coop.pouchii.call.services.test.correct.data.WalletTestData;
import com.universal.paycard.solution.coop.pouchii.service.base.AuthToken;
import com.universal.paycard.solution.coop.pouchii.service.base.NativeGenericCaller;
import com.universal.paycard.solution.coop.pouchii.service.base.NativeReactiveGenericCaller;
import java.time.Duration;
import org.json.JSONObject; 

/**
 *
 * @author BOLAJI-OGEYINGBO
 */
public class AuthourizationCaller   extends NativeReactiveGenericCaller {  //  GenericCaller  {
     
     private  static  final  AuthToken     authToken  =    AuthToken.getInstance();
    
    
    public  static void main(String[] args){
        
        AuthourizationCaller  authCaller  = new  AuthourizationCaller();
         System.out.println("authToken = "+authCaller.authToken);
         
       NativeGenericCaller  nativeReactCaller  = new  NativeGenericCaller(authToken);
     
     //  NativeReactiveGenericCaller  rnCaller  = new  NativeReactiveGenericCaller(authToken.getAuth());
       System.out.println(String.format("%s%s%s%s%s",WalletTestData.VERIFY_ACCOUNT, "/", "0003727404", "/", "039"));
       // System.out.println(String.valueOf(nativeReactCaller.getRequest(String.format("%s%s%s%s%s",WalletTestData.VERIFY_ACCOUNT, "/", "0003727404", "/", "039"))));
        System.out.println(String.valueOf(nativeReactCaller.getRequest(String.format("%s%s%s%s%s",WalletTestData.VERIFY_ACCOUNT, "/", "039", "/", "0003727404"))));
        
            try{
                
                Thread.sleep(Duration.ofSeconds(8));
               // Thread.sleep(Duration.ofSeconds(12));
              // Thread.sleep(Duration.ofMinutes(4));
               
            }catch(Exception ex){
                ex.printStackTrace();
            }
            
             System.out.println("Preparing to call Bank List -------->   ");   
        System.out.println(String.valueOf(nativeReactCaller.getRequest(WalletTestData.MY_WALLET_BALANCE_URL)));
        
       //   System.out.println("Preparing to call Bank List -------->   ");   
       // System.out.println(String.valueOf(nativeReactCaller.getRequest(WalletTestData.BANK_LIST_URL )));
       
     //  System.out.println(String.valueOf(AuthourizationCaller.callAuthenticate(false,  
                                                    //       AuthourizationTestData.LOGIN,  AuthourizationTestData.getLoginTestData())));
       //  System.out.println(); 
       //  System.out.println();
     // System.out.println(String.valueOf(AuthourizationCaller.callFetchMyWalletBal()));
             
       // authCaller.callSendOTP("+2348095510360");
    }
    
       
    
    
     
     public static JSONObject   callFetchMyWalletBal(){ 
        return   getRequest(false, AuthourizationTestData.FETCH_MY_WALLET_BALANCE); 
    }
  
   
     
    public  JSONObject   callSendOTP(final String profileId){
        String  sendOtpStr  =  AuthourizationTestData.SEND_OTP;
        sendOtpStr = sendOtpStr.replace("{phoneNumber}", profileId);
        return   getRequest(false, sendOtpStr); 
   }
    
     
    
     public   JSONObject    callVerifyOTP(final  JSONObject    testData){
        return postRequest(false, AuthourizationTestData.VERIFY_OTP,   testData); 
   }
      
     
     
     
    
    public  JSONObject   callVerifyOTP_II(final String  profileId,  final String otp){
        String  verifyOtpStrII  =  AuthourizationTestData.SEND_OTP;
        verifyOtpStrII =  verifyOtpStrII.replace("{phoneNumber}", profileId);
          verifyOtpStrII =  verifyOtpStrII.replace("{OTP}", otp);
         return getRequest(false, verifyOtpStrII);
   }
     
    
     public  JSONObject   callForgotPIN(final  JSONObject    testData){
         return postRequest(false, AuthourizationTestData.FORGET_PIN,   testData);                      
   }
     
      
    public  JSONObject   callForgotPassword(final  JSONObject    testData){
        return  postRequest(false, AuthourizationTestData.FORGET_PASSWORD,  testData);
   }
      
      
      
      
      
      
}
