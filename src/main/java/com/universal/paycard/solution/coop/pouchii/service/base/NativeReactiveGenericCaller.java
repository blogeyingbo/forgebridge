package  com.universal.paycard.solution.coop.pouchii.service.base;
 

import com.universal.forge.forgebridge.pojo.Authourization;
import com.universal.paycard.solution.coop.pouchii.call.services.test.correct.data.AuthourizationTestData;
import com.universal.paycard.solution.coop.pouchii.merchant.out.requests.AuthenticateRequest;
import com.universal.paycard.solution.coop.pouchii.merchant.out.responses.MerchantIntAuthResponse;

 
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import org.apache.commons.lang.StringUtils;
import org.json.JSONObject; 
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 *
 * @author BOLAJI-OGEYINGBO
 */
public  class  NativeReactiveGenericCaller    extends     AuthourizationInterface {
    
     private   static  AuthToken   auth  =  null;
    
    
  //  private static final java.util.logging.Logger  logger = java.util.logging.Logger.getLogger(NativeReactiveGenericCaller.class.getName());
    private static final Logger logger = LoggerFactory.getLogger(NativeReactiveGenericCaller.class);
   
    
    public  NativeReactiveGenericCaller(){}
    
    
    public   NativeReactiveGenericCaller(AuthToken   inAuth){        
        auth = inAuth;
    }
    
   public   int   testAuthenticateCall(final  JSONObject    testData){
        return    callAuthenticate(false, AuthourizationTestData.LOGIN, testData);
   } 
   
   /***
   public   JSONObject   testBankGet(){
        return    getRequest(false, AuthourizationTestData.BANK_LIST);
   } 
   ***/ 
    
      
   public  static  int    callAuthenticate(final boolean IS_LIVE,  final String  inURL, final  JSONObject    testData){
        JSONObject   respJson =  new JSONObject();
        HttpClient client = null;
        HttpRequest request = null;
        HttpResponse response = null; 
        JSONObject reqRespJson =  null;
         String  url  =  String.format("%s%s",  getBaseURL(IS_LIVE),  inURL);
        String   token =  ""; 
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
                   //  String  reqResp = completableFuture.get(16, TimeUnit.SECONDS);  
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
                              // token  =  auth.getBearerToken() =  authourization.getString("token");
                              //  REFRESH_TOKEN =  authourization.getString("refreshToken");
                                auth.setBearerToken(auth.getBearerToken());
                                auth.setRefreshToken(authourization.getString("refreshToken"));
                             } else{
                               MerchantIntAuthResponse  merchantIntAuthResponse  =  MerchantIntAuthResponse.readFromJSON(reqResp);
                               System.out.println(merchantIntAuthResponse.getData().getAuthorization().getToken());
                             } 
                     }  
                  
                }catch(Exception e){
                    e.printStackTrace();
                }
     return     responseCode;    
   }
    
    
   
   
    public static  String   getRefreshedToken(final boolean IS_LIVE,  final  String  getURL){
        JSONObject   respJson  =  new JSONObject();
        HttpClient client = null;
        HttpRequest request = null;
        HttpResponse response = null; 
        String    token =  "";
        String    refreshToken =  "";
        String  url  =  String.format("%s%s",  getBaseURL(IS_LIVE),  getURL); 
      ////  System.out.println("auth.getBearerToken():  "+auth.getBearerToken()); 
      //  System.out.println("REFRESH_TOKEN:  "+REFRESH_TOKEN); 
            try{
               client = HttpClient.newHttpClient(); 
                URI uri = new URI(url); 
                 request = HttpRequest.newBuilder(uri)
                            .GET() 
                            .header("User-Agent", REQUEST_PARTNER_CODE)
                            .header("Content-type", "application/json")
                            .header("Refresh-Authorization-Token", auth.getBearerToken())
                           // .header("Authorization",  "Bearer "+auth.getBearerToken())
                            .header("Authorization",  "Bearer "+auth.getBearerToken())
                            .build();
                      CompletableFuture<String> completableFuture = client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                            .thenApply(HttpResponse::body)
                            .exceptionally(Throwable::getMessage);
                     String  reqResp = completableFuture.get(5, TimeUnit.SECONDS);  
                     if(!StringUtils.isEmpty(reqResp) && reqResp.startsWith("{") && reqResp.endsWith("}")){
                              
                              JSONObject reqRespJson =  new JSONObject(reqResp); 
                             int   responseCode  =  reqRespJson.getInt("responseCode");
                             if(responseCode == 200){
                               JSONObject  data =    reqRespJson.getJSONObject("data");
                              // token =   auth.getBearerToken()  =  data.getString("token"); 
                             //  refreshToken  =  REFRESH_TOKEN =  data.getString("refreshToken");
                                auth.setBearerToken(auth.getBearerToken());
                                auth.setRefreshToken(data.getString("refreshToken"));
                             }                                
                     }   
                }catch(Exception e){
                    e.printStackTrace();
                }
        return     token;      
   }
    
    
    
    
    
  public static JSONObject   postRequest(final boolean IS_LIVE,  final String  postURL,  final  JSONObject    testData){
        JSONObject   respJson  =  null;
        HttpClient client = null;
        HttpRequest request = null; 
         String  url  =  String.format("%s%s",  getBaseURL(IS_LIVE),  postURL);
        JSONObject   data =  null;
        System.out.println("auth.getBearerToken():  "+auth.getBearerToken()); 
        System.out.println("auth.getBearerToken():  "+auth.getBearerToken()); 
            try{
               client = HttpClient.newHttpClient(); 
                URI uri = new URI(url); 
                 request = HttpRequest.newBuilder(uri)
                            .POST(HttpRequest.BodyPublishers.ofString(testData.toString())) 
                            .header("User-Agent", REQUEST_PARTNER_CODE)
                            .header("Content-type", "application/json")
                           // .header("Authorization",  "Bearer "+auth.getBearerToken())
                             .header("Authorization",  "Bearer "+auth.getBearerToken())
                            .build();
                  CompletableFuture<String> completableFuture = client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                    .thenApply(HttpResponse::body)
                    .exceptionally(Throwable::getMessage);
                  String  reqResp = completableFuture.get(5, TimeUnit.SECONDS);  
                     if(!StringUtils.isEmpty(reqResp) && reqResp.startsWith("{") && reqResp.endsWith("}")){
                              
                        respJson =  new JSONObject(reqResp); 
                        int   responseCode  =  respJson.getInt("responseCode");
                        if(responseCode == 200){
                           data =   respJson.getJSONObject("data"); 
                        } 
                                                    
                     }else{
                         respJson =  new JSONObject(); 
                         respJson.put("rsponseCode", 401);
                         respJson.put("rsponseMessage", reqResp);
                     }  
                // }
                }catch(Exception e){
                    e.printStackTrace();
                }
        return     respJson;    
   }
             
  
  
  
   public static JSONObject   getRequest(final boolean IS_LIVE,  final  String  getURL){
        JSONObject   respJson  =  null;
        HttpClient client = null;
        HttpRequest request = null;  
        String  url  =  String.format("%s%s",  getBaseURL(IS_LIVE),  getURL); 
        System.out.println("auth.getBearerToken():  "+auth.getBearerToken()); 
        System.out.println("auth.getBearerToken():  "+auth.getBearerToken()); 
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
                  String  reqResp = completableFuture.get(5, TimeUnit.SECONDS);  
                     if(!StringUtils.isEmpty(reqResp) && reqResp.startsWith("{") && reqResp.endsWith("}")){
                              
                        respJson =  new JSONObject(reqResp); 
                        int   responseCode  =  respJson.getInt("responseCode");
                                                                 
                     }else{
                         respJson =  new JSONObject(); 
                         respJson.put("rsponseCode", 401);
                         respJson.put("rsponseMessage", reqResp);
                     }   
                }catch(Exception e){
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
            try{
               client = HttpClient.newHttpClient(); 
                URI uri = new URI(url); 
                 request = HttpRequest.newBuilder(uri)
                            .POST(HttpRequest.BodyPublishers.ofString(testData.toString())) 
                            .header("User-Agent", REQUEST_PARTNER_CODE)
                            .header("Content-type", "application/json")
                           // .header("Authorization",  "Bearer "+auth.getBearerToken())
                             .header("Authorization",  "Bearer "+auth.getBearerToken())
                            .build();
                  CompletableFuture<String> completableFuture = client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                    .thenApply(HttpResponse::body)
                    .exceptionally(Throwable::getMessage);
                  String  reqResp = completableFuture.get(5, TimeUnit.SECONDS);  
                     if(!StringUtils.isEmpty(reqResp) && reqResp.startsWith("{") && reqResp.endsWith("}")){
                              
                        respJson =  new JSONObject(reqResp); 
                        int   responseCode  =  respJson.getInt("responseCode");
                        if(responseCode == 200){
                           data =   respJson.getJSONObject("data"); 
                        } 
                                                    
                     }else{
                         respJson =  new JSONObject(); 
                         respJson.put("rsponseCode", 401);
                         respJson.put("rsponseMessage", reqResp);
                     }  
                // }
                }catch(Exception e){
                    e.printStackTrace();
                }
        return     respJson;    
   }
             
  
  
  
   public static JSONObject   getRequest(final  String  getURL){
        JSONObject   respJson  =  null;
        HttpClient client = null;
        HttpRequest request = null;  
        String  url  =  String.format("%s%s",  getBaseURL(auth.isIsLive()),  getURL); 
        System.out.println("auth.getBearerToken():  "+auth.getBearerToken()); 
        System.out.println("auth.getBearerToken():  "+auth.getBearerToken()); 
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
                  String  reqResp = completableFuture.get(5, TimeUnit.SECONDS);  
                     if(!StringUtils.isEmpty(reqResp) && reqResp.startsWith("{") && reqResp.endsWith("}")){
                              
                        respJson =  new JSONObject(reqResp); 
                        int   responseCode  =  respJson.getInt("responseCode");
                                                                 
                     }else{
                         respJson =  new JSONObject(); 
                         respJson.put("rsponseCode", 401);
                         respJson.put("rsponseMessage", reqResp);
                     }   
                }catch(Exception e){
                    e.printStackTrace();
                }
        return     respJson;      
   }
           
   
   

 public  static  void main(String[]  args){
    NativeReactiveGenericCaller   nativeReactiveGenericCaller   =  new  NativeReactiveGenericCaller();
    System.out.println(nativeReactiveGenericCaller.testAuthenticateCall((new AuthenticateRequest()).convertToJSON()));
}



     
}
