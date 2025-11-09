/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.universal.paycard.solution.coop.pouchii.service.base;

import com.universal.forge.forgebridge.directories.AuthourizationDirectory;
import com.universal.forge.forgebridge.pojo.Authourization;
import com.universal.forge.forgebridge.utils.AnsiColourCodes;
import com.universal.forge.forgebridge.utils.CustomPool;
import com.universal.forge.forgebridge.utils.RandomStringUtil;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.AuthourizationRequest; 
import com.universal.paycard.solution.coop.pouchii.merchant.out.responses.MerchantIntAuthResponse;
import static com.universal.paycard.solution.coop.pouchii.service.base.AuthourizationInterface.REQUEST_PARTNER_CODE;
import static com.universal.paycard.solution.coop.pouchii.service.base.AuthourizationInterface.getBaseURL;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.sql.Connection;
import java.time.LocalDateTime;
import java.util.concurrent.CompletableFuture;
import org.apache.commons.lang.StringUtils;
import org.json.JSONObject;

import  java.util.logging.Level;
import  java.util.logging.Logger;


//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;

/**
 *
 * @author bolaj
 */
/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */ 

/**
 *
 * @author bogeyingbo
 * 
 * Thoroughput:   819 transactions per second
 */
public class  AuthToken   implements  AnsiColourCodes  {  
    
   private  static boolean  isLive  = false;
    
   private     boolean   initialized  =   false;
   private    int   responseCode  =  401;
   
   private  static long  lastTokenRetrieveTime  =  0L;
       
   private static  final String   LOGIN       = "/identityservice/rest/api/integration/authentication/credential";    
   
   private static  Authourization   auth  = null;
   private  static  CustomPool     dbPool  =    CustomPool.getInstance();
   private  static  AuthToken   authTokin;  
   
   private  static  boolean  authourized  =  false;
   
   private static final Logger  logger = Logger.getLogger(AuthToken.class.getName());
    
  //  private static final Logger logger = LoggerFactory.getLogger(AuthToken.class);
   
   
   public  boolean  getIsLive(){
       return   isLive;
   }
   
   
   private  AuthToken(Connection  cron){ 
       doAuthourize(cron);
   }
   
   
    
   
     
     
    
    public static AuthToken getInstance()
    { 
            String  IdentityKey =  String.valueOf(RandomStringUtil.generateSecureRandomNum());
            Connection cron  = dbPool.getPoolConnection(IdentityKey);
            if(cron == null){
               logger.log(Level.SEVERE, "Database connection cannot be initialized from connection pool. Please check connection pool settting"); 
            } 
            if (authTokin == null)
            {
                synchronized (AuthToken.class)
                {
                    authTokin = new AuthToken(cron);
                } 
            }   
            dbPool.closePoolConnection(IdentityKey);
        return   authTokin;
    }
    
   


public  synchronized String  getBearerToken_LIVE(){
        if((lastTokenRetrieveTime +  1800000)<= System.currentTimeMillis()){
            lastTokenRetrieveTime  = System.currentTimeMillis();
           return  auth.getBearerToken();
        }else{
            if((lastTokenRetrieveTime +  3500000) <= System.currentTimeMillis()){
               doRefereshToken();
               lastTokenRetrieveTime  = System.currentTimeMillis();
            }else{             
                String  IdentityKey =  String.valueOf(RandomStringUtil.generateSecureRandomNum());
                Connection cron  = dbPool.getPoolConnection(IdentityKey);
                     doAuthourize(cron); 
                dbPool.closePoolConnection(IdentityKey); 
            }
        }
        return  auth.getBearerToken();
    }


    /**** 
    public  synchronized String  getBearerToken(){
        if((lastTokenRetrieveTime +  1800000)<= System.currentTimeMillis()){
         // Return if only 30 minutes have elapsed
            lastTokenRetrieveTime  = System.currentTimeMillis();
           return  AUTH_BEARER_TOKEN;
        }else{  
            // Refresh if only 30 minutes have elapsed
             doRefereshToken(); 
        }
        return  AUTH_BEARER_TOKEN;
    }
    ***/
   
    
    public  String  getRefreshToken(){
        return  auth.getRefreshToken();
    }
    
    
    public  Authourization  getAuth(){
        return  auth;
    }
     
    
  private final static  boolean  doAuthourize(Connection  cron){
        
        boolean  isSuccess  = false;
        auth  =  Authourization.fetchAuthourization(cron);
        isLive =  auth.isIsLive();
        
        if(StringUtils.isEmpty(auth.getUsername()) ||    StringUtils.isBlank(auth.getUsername())){
            logger.log(Level.SEVERE, "User credentials NOT available in database");
        } 
        
        AuthourizationRequest   authReq =  new  AuthourizationRequest();
        authReq.setUsername(auth.getUsername());
        authReq.setPassword(auth.getPassword());
        authReq.setRememberMe(true);
          
        lastTokenRetrieveTime  = System.currentTimeMillis();
         
         String  requestReference = (new StringBuilder("REQUEST-AUTHOURIZATION-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
         logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Authourization from Pouchii with reference - "+requestReference);      
        int   responseCode  =  callAuthenticate(isLive,  AuthourizationDirectory.AUTH_URL,  authReq.convertToJSON());
        
        logger.log(Level.INFO, ANSI_RED+LocalDateTime.now()+" <---- Authourization Request from Pouchii with reference - "+requestReference+" responds with status = "+responseCode+ANSI_RESET);
              
        // System.out.println("Bearer - "+auth.getBearerToken());         
        if(responseCode == 200) {
            isSuccess  = true;
            authourized  =  true;
            logger.log(Level.INFO, LocalDateTime.now()+"------ :: Authourization Successfull :: ------ ");
        }
          
      return  isSuccess;
    }
  
  
  
    private  static boolean  doRefereshToken(){
       
        boolean  isSuccess  = false;
       lastTokenRetrieveTime  = System.currentTimeMillis();
        
        if((auth.getBearerToken() == null) ||  StringUtils.isEmpty(auth.getBearerToken()) ||    StringUtils.isBlank(auth.getBearerToken())){
            logger.log(Level.INFO, LocalDateTime.now()+".------ Authenticating  ------. ");
               String  IdentityKey =  String.valueOf(RandomStringUtil.generateSecureRandomNum());
               Connection cron  = dbPool.getPoolConnection(IdentityKey);
               doAuthourize(cron); 
              dbPool.closePoolConnection(IdentityKey);
         }else{
            
            logger.log(Level.INFO, LocalDateTime.now()+"-------| Refreshing Token |------- ");
            int respCode =   getRefreshedToken(isLive,  AuthourizationDirectory.REFRESH_AUTH_TOKEN);
           logger.log(Level.INFO, LocalDateTime.now()+"------ :Refresh Token Response Code =  "+respCode);
           
            if(respCode == 200) {
                isSuccess  = true;
                logger.log(Level.INFO, LocalDateTime.now()+"------ :: Token Refreshed Successfuly :: ------ ");
            }
        }
           
      return  isSuccess;
    }
    
    
     
    
    public static  final String  BASE_URL =  "https://api.pouchii.net";  
    public  static final String  ALTERNATIVE_BASE_URL =  "https://stagingapi.pouchii.net";  
    
    
   
    private  static String   getBaseURL(boolean   IS_LIVE){
        if(IS_LIVE == true){
            return   BASE_URL;
        }else{
            return   ALTERNATIVE_BASE_URL;
        }
    }
     

    public  void  setBearerToken(String  inBearerToken){
         auth.setBearerToken(inBearerToken);
    }
   
    
    public  void  setRefreshToken(String  inRefreshToken){
       auth.setRefreshToken(inRefreshToken);
    }
    
    
    private  static JSONObject  getLoginTestData(String username, String password){
        return  new JSONObject()
            .put("requestChannelId", "FORGE")
            .put("requestChannel", "Api")
            .put("requestChannelType", "Integrator")
            .put("requestApplicationCode", "POUCHII")
            .put("requestApplicationModule", "INTEGRATOR")
            .put("requestPartnerCode", "FORGE")
            .put("username", username)
            .put("password", password)
            .put("rememberMe", true);
    }
    
    
    
    
    public  static synchronized String  getBearerToken(){
          
            logger.log(Level.INFO, LocalDateTime.now()+"------ :: Authourised :: ------> "+authourized);
            if(authourized  ==  false){
                 String  IdentityKey =  String.valueOf(RandomStringUtil.generateSecureRandomNum());
                    Connection cron  = dbPool.getPoolConnection(IdentityKey);
                    System.out.println("doAuthourize(cron)");
                         doAuthourize(cron); 
                    dbPool.closePoolConnection(IdentityKey);
               return  auth.getBearerToken();     
            }
           // Refresh every One hour.
            if((lastTokenRetrieveTime + 3600000 ) <= System.currentTimeMillis()){
                
                 String  IdentityKey =  String.valueOf(RandomStringUtil.generateSecureRandomNum());
                    Connection cron  = dbPool.getPoolConnection(IdentityKey);
                    System.out.println("doAuthourize(cron)");
                         doAuthourize(cron); 
                    dbPool.closePoolConnection(IdentityKey); 
                     
            }else{          
                
                 if((lastTokenRetrieveTime +  1600000) >  System.currentTimeMillis()){
                        lastTokenRetrieveTime  = System.currentTimeMillis();
                        System.out.println("return  auth.getBearerToken()");
                        return  auth.getBearerToken();  
                 }else{
                     System.out.println("doRefereshToken()");
                      doRefereshToken();
                      lastTokenRetrieveTime  = System.currentTimeMillis();
                 }
            }
       // }
        return  auth.getBearerToken();
    }
    
    
    
    
    public  boolean  isIsLive(){
        return   auth.isIsLive();
    }
    
    
    
    
      
   private  static synchronized int    callAuthenticate(final boolean IS_LIVE,  final String  inURL, final  JSONObject    testData){
        JSONObject   respJson =  new JSONObject();
        HttpClient client = null;
        HttpRequest request = null;
        HttpResponse response = null; 
        JSONObject reqRespJson =  null;
         String  url  =  String.format("%s%s",  getBaseURL(IS_LIVE),  inURL); 
        int   responseCode  = 401;
        System.out.println("Calling authenticate().... . . . .  .  ."+url); 
            try{
               client = HttpClient.newHttpClient(); 
                URI uri = new URI(url); 
                 request = HttpRequest.newBuilder(uri)
                            .POST(HttpRequest.BodyPublishers.ofString(testData.toString())) 
                            .header("User-Agent", REQUEST_PARTNER_CODE)
                            .header("Content-type", "application/json")
                            .build();
                     CompletableFuture<String> completableFuture = client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                            .thenApply(HttpResponse::body)
                            .exceptionally(Throwable::getMessage);
                   //  String  reqResp = completableFuture.get(5, TimeUnit.SECONDS);  
                     String  reqResp = completableFuture.get();  
                     
                     if(!StringUtils.isEmpty(reqResp) && reqResp.startsWith("{") && reqResp.endsWith("}")){
                              
                             reqRespJson =  new JSONObject(reqResp); 
                             responseCode  =  reqRespJson.getInt("responseCode");
                             String   responseMessage  =  reqRespJson.getString("responseMessage");
                              System.out.println("Login:   -->  "+responseCode);
                              System.out.println("Login:   -->  "+responseMessage);
                             if(responseCode == 200){
                               JSONObject  data =    reqRespJson.getJSONObject("data");
                               JSONObject  authourization =    data.getJSONObject("authorization"); 
                                auth.setBearerToken(authourization.getString("token"));
                                auth.setRefreshToken(authourization.getString("refreshToken"));
                             } else{
                               MerchantIntAuthResponse  merchantIntAuthResponse  =  MerchantIntAuthResponse.readFromJSON(reqResp);
                               System.out.println(merchantIntAuthResponse.getData().getAuthorization().getToken());
                             } 
                     }   
                }catch(Exception e){
                     logger.log(Level.INFO, LocalDateTime.now()+"Authenticate Error Occured "+e.getMessage());
                     e.printStackTrace();
                }
     return     responseCode;    
   }
    
    
   
   
    private static  synchronized int   getRefreshedToken(final boolean IS_LIVE,  final  String  getURL){
        JSONObject   respJson  =  new JSONObject();
        HttpClient client = null;
        HttpRequest request = null;
        HttpResponse response = null; 
        String    token =  "";
        int   responseCode  = 401;
        String  url  =  String.format("%s%s",  getBaseURL(IS_LIVE),  getURL); 
      //  System.out.println("auth.getBearerToken():  "+auth.getBearerToken()); 
      //  System.out.println("REFRESH_TOKEN:  "+REFRESH_TOKEN); 
            try{
               client = HttpClient.newHttpClient(); 
                URI uri = new URI(url); 
                 request = HttpRequest.newBuilder(uri)
                            .GET() 
                            .header("User-Agent", REQUEST_PARTNER_CODE)
                            .header("Content-type", "application/json")
                            .header("Refresh-Authorization-Token", getBearerToken()) 
                            .header("Authorization",  "Bearer "+getBearerToken())
                            .build();
                      CompletableFuture<String> completableFuture = client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                            .thenApply(HttpResponse::body)
                            .exceptionally(Throwable::getMessage);
                    // String  reqResp = completableFuture.get(5, TimeUnit.SECONDS);  
                     String  reqResp = completableFuture.get();
                     if(!StringUtils.isEmpty(reqResp) && reqResp.startsWith("{") && reqResp.endsWith("}")){
                              
                              JSONObject reqRespJson =  new JSONObject(reqResp); 
                             responseCode  =  reqRespJson.getInt("responseCode");
                             if(responseCode == 200){
                               JSONObject  data =    reqRespJson.getJSONObject("data");
                             //  token =   auth.getBearerToken()  =  data.getString("token"); 
                             //  refreshToken  =  REFRESH_TOKEN =  data.getString("refreshToken");
                                auth.setBearerToken(data.getString("token"));
                                auth.setRefreshToken(data.getString("refreshToken"));
                             }                                
                     }   
                }catch(Exception e){
                    logger.log(Level.INFO, LocalDateTime.now()+"Refresh Token Error Occured "+e.getMessage());
                    e.printStackTrace();
                }
        return     responseCode;      
   }

    /**
     * @return the responseCode
     */
    public int getResponseCode() {
        return responseCode;
    }

    /**
     * @param responseCode the responseCode to set
     */
    public void setResponseCode(int responseCode) {
        this.responseCode = responseCode;
    }
    
    
    
    
    
    
}

