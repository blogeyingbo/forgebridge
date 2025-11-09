package com.universal.paycard.solution.coop.pouchii.service.base;
 
 

import com.universal.forge.forgebridge.utils.AnsiColourCodes;
import com.universal.paycard.solution.coop.pouchii.merchant.out.responses.MerchantIntAuthResponse;  

 
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.LocalDateTime;
import java.util.concurrent.CompletableFuture;
import java.util.logging.Level;
import org.apache.commons.lang.StringUtils;
import org.json.JSONObject; 

/**
 *
 * @author BOLAJI-OGEYINGBO
 */
public  class  NativeGenericCaller    extends    AuthourizationInterface  implements  AnsiColourCodes {
     
    private  static    AuthToken     auth  =  null;
    
    
    private static final java.util.logging.Logger  logger = java.util.logging.Logger.getLogger(NativeGenericCaller.class.getName());
   // private static final Logger logger = LoggerFactory.getLogger(NativeGenericCaller.class);
   
  
    
  public   NativeGenericCaller(){
    if(auth == null){
        auth = AuthToken.getInstance();
    }
  }
  
   
   public  NativeGenericCaller(AuthToken     inAuth){
      auth  =  inAuth; 
      if(auth == null){
        auth = AuthToken.getInstance();
    }
   }
    
      
   public  static synchronized int    callAuthenticate(final boolean IS_LIVE,  final String  inURL, final  JSONObject    testData){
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
                     }else{
                         respJson =  new JSONObject(); 
                         respJson.put("responseCode", 401);
                         respJson.put("responseMessage",  LocalDateTime.now()+": "+REQUEST_PARTNER_CODE+"Bridge:: "+reqResp);
                     }    
                }catch(Exception e){ 
                     logger.log(Level.INFO,  ANSI_RED+LocalDateTime.now()+": "+REQUEST_PARTNER_CODE+"Bridge:: Authenticate Error Occured "+e.getMessage()+ANSI_RESET);
                     e.printStackTrace();
                }
     return     responseCode;    
   }
    
    
   
   
    public static  synchronized int   getRefreshedToken(final boolean IS_LIVE,  final  String  getURL){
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
                            .header("Refresh-Authorization-Token", auth.getBearerToken()) 
                            .header("Authorization",  "Bearer "+auth.getBearerToken())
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
                     }else{
                         respJson =  new JSONObject(); 
                         respJson.put("responseCode", 401);
                         respJson.put("responseMessage", ANSI_RED+LocalDateTime.now()+": "+REQUEST_PARTNER_CODE+"Bridge:: "+reqResp);
                     }     
                }catch(Exception e){ 
                    logger.log(Level.INFO, ANSI_RED+LocalDateTime.now()+": "+REQUEST_PARTNER_CODE+"Bridge:: Refresh Token Error Occured "+e.getMessage()+ANSI_RESET);
                    e.printStackTrace();
                }
        return     responseCode;      
   }
    
    
    
    
    
  public static JSONObject   postRequest(final boolean IS_LIVE,  final String  postURL,  final  JSONObject    testData){
        JSONObject   respJson  =  null;
        HttpClient client = null;
        HttpRequest request = null; 
         String  url  =  String.format("%s%s",  getBaseURL(IS_LIVE),  postURL);
        JSONObject   data =  null;
      ////  System.out.println("auth.getBearerToken():  "+auth.getBearerToken()); 
     //   System.out.println("auth.getBearerToken():  "+auth.getBearerToken()); 
            try{
               client = HttpClient.newHttpClient(); 
                URI uri = new URI(url); 
                 request = HttpRequest.newBuilder(uri)
                            .POST(HttpRequest.BodyPublishers.ofString(testData.toString())) 
                            .header("User-Agent", REQUEST_PARTNER_CODE)
                            .header("Content-type", "application/json") 
                            .header("Authorization",  "Bearer "+auth.getBearerToken())
                            .build();
                  CompletableFuture<String> completableFuture = client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                    .thenApply(HttpResponse::body)
                    .exceptionally(Throwable::getMessage);
                 // String  reqResp = completableFuture.get(5, TimeUnit.SECONDS);  
                  String  reqResp = completableFuture.get();
                     if(!StringUtils.isEmpty(reqResp) && reqResp.startsWith("{") && reqResp.endsWith("}")){
                              
                        respJson =  new JSONObject(reqResp); 
                        int   responseCode  =  respJson.getInt("responseCode");
                        if(responseCode == 200){
                           data =   respJson.getJSONObject("data"); 
                        } 
                                                    
                     }else{
                         respJson =  new JSONObject(); 
                         respJson.put("responseCode", 401);
                         respJson.put("responseMessage", ANSI_RED+LocalDateTime.now()+": "+REQUEST_PARTNER_CODE+"Bridge:: "+reqResp);
                     }  
                // }
                }catch(Exception e){
                    logger.log(Level.INFO, ANSI_RED+LocalDateTime.now()+": "+REQUEST_PARTNER_CODE+"Bridge:: Post Request Error Occured "+e.getMessage()+ANSI_RESET);
                    e.printStackTrace();
                }
        return     respJson;    
   }
             
  
  
  
   public static JSONObject   getRequest(final boolean IS_LIVE,  final  String  getURL){
        JSONObject   respJson  =  null;
        HttpClient client = null;
        HttpRequest request = null;  
        String  url  =  String.format("%s%s",  getBaseURL(IS_LIVE),  getURL); 
      //  System.out.println("auth.getBearerToken():  "+auth.getBearerToken()); 
      //  System.out.println("auth.getBearerToken():  "+auth.getBearerToken()); 
            try{
               client = HttpClient.newHttpClient(); 
                URI uri = new URI(url); 
                 request = HttpRequest.newBuilder(uri)
                            .GET() 
                            .header("User-Agent", REQUEST_PARTNER_CODE)
                            .header("Content-type", "application/json")
                            .header("Authorization",  "Bearer "+auth.getBearerToken())
                            .build();
                   CompletableFuture<String> completableFuture = client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                    .thenApply(HttpResponse::body)
                    .exceptionally(Throwable::getMessage);
                //  String  reqResp = completableFuture.get(5, TimeUnit.SECONDS);  
                  String  reqResp = completableFuture.get();
                     if(!StringUtils.isEmpty(reqResp) && reqResp.startsWith("{") && reqResp.endsWith("}")){
                              
                         respJson =  new JSONObject(reqResp);                                                                
                     }else{
                         respJson =  new JSONObject(); 
                         respJson.put("responseCode", 401);
                         respJson.put("responseMessage", ANSI_RED+LocalDateTime.now()+": "+REQUEST_PARTNER_CODE+"Bridge:: "+reqResp);
                     }  
               //  }
                }catch(Exception e){
                    logger.log(Level.INFO, ANSI_RED+LocalDateTime.now()+": "+REQUEST_PARTNER_CODE+"Bridge:: Get Request Error Occured "+e.getMessage()+ANSI_RESET);
                    e.printStackTrace();
                }
        return     respJson;      
   }
             
   
   
   
   
     
    
  public static JSONObject   postRequest(final String  postURL,  final  JSONObject    testData){
        JSONObject   respJson  =  null;
        HttpClient client = null;
        HttpRequest request = null; 
         String  url  =  String.format("%s%s",  getBaseURL(auth.isIsLive()),  postURL);
        JSONObject   data =  null;
      ////  System.out.println("auth.getBearerToken():  "+auth.getBearerToken()); 
     //   System.out.println("auth.getBearerToken():  "+auth.getBearerToken()); 
            try{
               client = HttpClient.newHttpClient(); 
                URI uri = new URI(url); 
                 request = HttpRequest.newBuilder(uri)
                            .POST(HttpRequest.BodyPublishers.ofString(testData.toString())) 
                            .header("User-Agent", REQUEST_PARTNER_CODE)
                            .header("Content-type", "application/json") 
                            .header("Authorization",  "Bearer "+auth.getBearerToken())
                            .build();
                  CompletableFuture<String> completableFuture = client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                    .thenApply(HttpResponse::body)
                    .exceptionally(Throwable::getMessage);
                 // String  reqResp = completableFuture.get(5, TimeUnit.SECONDS);  
                  String  reqResp = completableFuture.get();
                     if(!StringUtils.isEmpty(reqResp) && reqResp.startsWith("{") && reqResp.endsWith("}")){
                              
                        respJson =  new JSONObject(reqResp); 
                        int   responseCode  =  respJson.getInt("responseCode");
                        if(responseCode == 200){
                           data =   respJson.getJSONObject("data"); 
                        } 
                                                    
                     }else{
                         respJson =  new JSONObject(); 
                         respJson.put("responseCode", 401);
                         respJson.put("responseMessage", ANSI_RED+LocalDateTime.now()+": "+REQUEST_PARTNER_CODE+"Bridge:: "+reqResp);
                     }  
                // }
                }catch(Exception e){
                    logger.log(Level.INFO, ANSI_RED+LocalDateTime.now()+": "+REQUEST_PARTNER_CODE+"Bridge:: Post Request Error Occured "+e.getMessage()+ANSI_RESET);
                    e.printStackTrace();
                }
        return     respJson;    
   }
             
  
  
  
   public static JSONObject   getRequest(final  String  getURL){
        JSONObject   respJson  =  null;
        HttpClient client = null;
        HttpRequest request = null;  
        String  url  =  String.format("%s%s",  getBaseURL(auth.isIsLive()),  getURL); 
      //  System.out.println("auth.getBearerToken():  "+auth.getBearerToken()); 
      //  System.out.println("auth.getBearerToken():  "+auth.getBearerToken()); 
            try{
               client = HttpClient.newHttpClient(); 
                URI uri = new URI(url); 
                 request = HttpRequest.newBuilder(uri)
                            .GET() 
                            .header("User-Agent", REQUEST_PARTNER_CODE)
                            .header("Content-type", "application/json")
                            .header("Authorization",  "Bearer "+auth.getBearerToken())
                            .build();
                   CompletableFuture<String> completableFuture = client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                    .thenApply(HttpResponse::body)
                    .exceptionally(Throwable::getMessage);
                //  String  reqResp = completableFuture.get(5, TimeUnit.SECONDS);  
                  String  reqResp = completableFuture.get();
                     if(!StringUtils.isEmpty(reqResp) && reqResp.startsWith("{") && reqResp.endsWith("}")){
                              
                         respJson =  new JSONObject(reqResp);                                                                
                     }else{
                         respJson =  new JSONObject(); 
                         respJson.put("responseCode", 401);
                         respJson.put("responseMessage", ANSI_RED+LocalDateTime.now()+": "+REQUEST_PARTNER_CODE+"Bridge:: "+reqResp);
                     }  
               //  }
                }catch(Exception e){
                    logger.log(Level.INFO, ANSI_RED+LocalDateTime.now()+": "+REQUEST_PARTNER_CODE+"Bridge:: Get Request Error Occured "+e.getMessage()+ANSI_RESET);
                    e.printStackTrace();
                }
        return     respJson;      
   }
             
   
   
   /**
   public   static  JSONObject  getRequest(){
       
     
       CompletableFuture<String> completableFuture = httpClient.sendAsync(httpRequest, HttpResponse.BodyHandlers.ofString())
            .thenApply(HttpResponse::body)
            .exceptionally(Throwable::getMessage);
          String response = completableFuture.get(5, TimeUnit.SECONDS);
   }
   ***/


 public  static  void main(String[]  args){
   ;
}



     
}
