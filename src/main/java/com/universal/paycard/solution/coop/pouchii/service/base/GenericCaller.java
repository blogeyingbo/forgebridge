
package  com.universal.paycard.solution.coop.pouchii.service.base;
 

import com.universal.forge.forgebridge.pojo.Authourization;
import com.universal.forge.forgebridge.utils.AnsiColourCodes;
import com.universal.paycard.solution.coop.pouchii.merchant.out.responses.MerchantIntAuthResponse;

 
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.LocalDateTime;
import java.util.logging.Level;
import org.apache.commons.lang.StringUtils;
import org.json.JSONObject; 



/**
 *
 * @author BOLAJI-OGEYINGBO
 */
public  class  GenericCaller   extends     AuthourizationInterface   implements  AnsiColourCodes  {
  
     private  static    AuthToken     auth  =  null;
    
    private static final java.util.logging.Logger  logger = java.util.logging.Logger.getLogger(GenericCaller.class.getName());
  //  private static final Logger logger = LoggerFactory.getLogger(GenericCaller.class);
   
     
    public GenericCaller(){ 
    }
    
    
    
    public   GenericCaller(AuthToken     inAuth){
      auth  =  inAuth; 
    }
    
      
   public  static  synchronized int    callAuthenticate(final boolean IS_LIVE,  final String  inURL, final  JSONObject    testData){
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
                           // .timeout(Duration.ofSeconds(8)) 
                            .header("User-Agent", "FORGE")
                            .header("Content-type", "application/json")
                            .build();
                 response = client.send(request, HttpResponse.BodyHandlers.ofString());                 
                 System.out.println("HTTP Response code := "+response.statusCode());
               //  System.out.println("Response BODY:   "+response.body().toString());
                 if ((response.statusCode() == 200) &&  (response.body() != null)) {
                     String  reqResp = response.body().toString();
                     
                     if(!StringUtils.isEmpty(reqResp) && reqResp.startsWith("{") && reqResp.endsWith("}")){
                              
                             reqRespJson =  new JSONObject(reqResp); 
                             responseCode  =  reqRespJson.getInt("responseCode");
                             String   responseMessage  =  reqRespJson.getString("responseMessage");
                              System.out.println("Login:   -->  "+responseCode);
                              System.out.println("Login:   -->  "+responseMessage);
                             if(responseCode == 200){
                               JSONObject  data =    reqRespJson.getJSONObject("data");
                               JSONObject  authourization =    data.getJSONObject("authorization");
                             //  token  =  BEARER_TOKEN =  authourization.getString("token");
                            //    REFRESH_TOKEN =  authourization.getString("refreshToken");
                                auth.setBearerToken(authourization.getString("token"));
                                auth.setRefreshToken(authourization.getString("refreshToken"));
                             } else{
                                 System.out.println(reqRespJson.getString("responseMessage"));
                               MerchantIntAuthResponse  merchantIntAuthResponse  =  MerchantIntAuthResponse.readFromJSON(reqResp);
                               System.out.println(merchantIntAuthResponse.getData().getAuthorization().getToken());
                             } 
                     }else{
                         respJson =  new JSONObject(); 
                         respJson.put("responseCode", 401);
                         respJson.put("responseMessage", LocalDateTime.now()+": "+REQUEST_PARTNER_CODE+"Bridge:: "+reqResp);
                     }   
                 } 
                }catch(Exception e){ 
                    logger.log(Level.INFO, LocalDateTime.now()+": "+REQUEST_PARTNER_CODE+"Bridge:: Authenticate Error Occured "+e.getMessage());
                    e.printStackTrace();
                }
     return     responseCode;    
   }
    
    
   
   
   public static synchronized int   getRefreshedToken(final boolean IS_LIVE,  final  String  getURL){
        int   responseCode  =  400;
        HttpClient client = null;
        HttpRequest request = null;
        HttpResponse response = null;
        JSONObject reqRespJson = null;
        JSONObject respJson = null;
        String    token =  "";
        String    refreshToken =  "";
        String  url  =  String.format("%s%s",  getBaseURL(IS_LIVE),  getURL); 
      //  System.out.println("BEARER_TOKEN:  "+BEARER_TOKEN); 
      //  System.out.println("REFRESH_TOKEN:  "+REFRESH_TOKEN); 
            try{
               client = HttpClient.newHttpClient(); 
                URI uri = new URI(url); 
                 request = HttpRequest.newBuilder(uri)                            
                            .GET()
                            // .timeout(Duration.ofSeconds(8))                         
                            .header("User-Agent", "FORGE")
                            .header("Content-type", "application/json")
                          //  .header("Refresh-Authorization-Token", REFRESH_TOKEN)
                          //  .header("Authorization",  "Bearer "+BEARER_TOKEN)
                            .header("Authorization",  "Bearer "+auth.getBearerToken())
                            .header("Refresh-Authorization-Token", auth.getRefreshToken())
                            .build();
                 response = client.send(request, HttpResponse.BodyHandlers.ofString());                 
                 System.out.println("HTTP Response code := "+response.statusCode());
                 System.out.println("Response BODY:   "+response.body().toString());//System.out.println(response.body().toString());
                String  reqResp = response.body().toString(); 
               if(!StringUtils.isEmpty(reqResp) && reqResp.startsWith("{") && reqResp.endsWith("}")){
                     if ((response.statusCode() == 200) &&  (response.body() != null)) {          
                             reqRespJson =  new JSONObject(reqResp); 
                             responseCode  =  reqRespJson.getInt("responseCode");
                             if(responseCode == 200){
                               JSONObject  data =    reqRespJson.getJSONObject("data");
                              // token =   BEARER_TOKEN  =  data.getString("token"); 
                             //  refreshToken  =  REFRESH_TOKEN =  data.getString("refreshToken");
                                auth.setBearerToken(data.getString("token"));
                                auth.setRefreshToken(data.getString("refreshToken"));
                             }                                
                     }  
                }else{
                    respJson =  new JSONObject(); 
                    respJson.put("responseCode", 401);
                    respJson.put("responseMessage", LocalDateTime.now()+": "+REQUEST_PARTNER_CODE+"Bridge:: "+reqResp);
                } 
                }catch(Exception e){ 
                    logger.log(Level.INFO, LocalDateTime.now()+": "+REQUEST_PARTNER_CODE+"Bridge:: Refresh Token Error Occured "+e.getMessage());
                    e.printStackTrace();
                }
        return     responseCode;      
   }
    
    
    
    
    
  public static JSONObject   postRequest(final boolean IS_LIVE,  final String  postURL,  final  JSONObject    testData){
        JSONObject   respJson  =  null;
        HttpClient client = null;
        HttpRequest request = null;
        HttpResponse response = null;
         String  url  =  String.format("%s%s",  getBaseURL(IS_LIVE),  postURL);
        JSONObject   data =  null;
      //  System.out.println("BEARER_TOKEN:  "+BEARER_TOKEN); 
      //  System.out.println("BEARER_TOKEN:  "+authToken.getBearerToken()); 
            try{
               client = HttpClient.newHttpClient(); 
                URI uri = new URI(url); 
                 request = HttpRequest.newBuilder(uri)
                            .POST(HttpRequest.BodyPublishers.ofString(testData.toString())) 
                           // .timeout(Duration.ofSeconds(8)) 
                            .header("User-Agent", "FORGE")
                            .header("Content-type", "application/json")
                           // .header("Authorization",  "Bearer "+BEARER_TOKEN)
                            .header("Authorization",  "Bearer "+auth.getBearerToken())
                            .build();
                 response = client.send(request, HttpResponse.BodyHandlers.ofString());                 
                 System.out.println("HTTP Response code := "+response.statusCode());
                 System.out.println("Response BODY:   "+response.body().toString());
                // if ((response.statusCode() == 200) &&  (response.body() != null)) {
                     String  reqResp = response.body().toString();
                     if(!StringUtils.isEmpty(reqResp) && reqResp.startsWith("{") && reqResp.endsWith("}")){
                              
                        respJson =  new JSONObject(reqResp); 
                        int   responseCode  =  respJson.getInt("responseCode");
                        if(responseCode == 200){
                           data =   respJson.getJSONObject("data"); 
                        } 
                                                    
                     }else{
                        respJson =  new JSONObject(); 
                        respJson.put("responseCode", 401);
                        respJson.put("responseMessage", LocalDateTime.now()+": "+REQUEST_PARTNER_CODE+"Bridge:: "+reqResp);
                    }   
                // }
                }catch(Exception e){
                    logger.log(Level.INFO, LocalDateTime.now()+": "+REQUEST_PARTNER_CODE+"Bridge:: Post Request Error Occured "+e.getMessage());
                    e.printStackTrace();
                }
        return     respJson;    
   }
             
  
  
  
   public static JSONObject   getRequest(final boolean IS_LIVE,  final  String  getURL){
        JSONObject   respJson  =  null;
        HttpClient client = null;
        HttpRequest request = null;
        HttpResponse response = null; 
        JSONObject    data = null;
        String  url  =  String.format("%s%s",  getBaseURL(IS_LIVE),  getURL); 
      //  System.out.println("BEARER_TOKEN:  "+BEARER_TOKEN); 
      //  System.out.println("BEARER_TOKEN:  "+auth.getBearerToken()); 
            try{
               client = HttpClient.newHttpClient(); 
                URI uri = new URI(url); 
                 request = HttpRequest.newBuilder(uri)
                            .GET() 
                            //.timeout(Duration.ofSeconds(8)) 
                            .header("User-Agent", REQUEST_PARTNER_CODE)
                            .header("Content-type", "application/json")
                            .header("Authorization",  "Bearer "+auth.getBearerToken())
                            .build();
                 response = client.send(request, HttpResponse.BodyHandlers.ofString());                 
                 System.out.println("HTTP Response code := "+response.statusCode());
                 System.out.println("Response BODY:   "+response.body().toString());//System.out.println(response.body().toString());
                // if ((response.statusCode() == 200) &&  (response.body() != null)) {
                     String  reqResp = response.body().toString();
                     if(!StringUtils.isEmpty(reqResp) && reqResp.startsWith("{") && reqResp.endsWith("}")){
                              
                             respJson =  new JSONObject(reqResp); 
                            int   responseCode  =  respJson.getInt("responseCode");
                            if(responseCode == 200){
                               data =    respJson.getJSONObject("data"); 
                            }                                     
                    }else{
                        respJson =  new JSONObject(); 
                        respJson.put("responseCode", 401);
                        respJson.put("responseMessage", LocalDateTime.now()+": "+REQUEST_PARTNER_CODE+"Bridge:: "+reqResp);
                    }  
               //  }
                }catch(Exception e){
                    logger.log(Level.INFO, LocalDateTime.now()+": "+REQUEST_PARTNER_CODE+"Bridge:: Get Request Error Occured "+e.getMessage());
                    e.printStackTrace();
                }
        return     respJson;      
   }
             
   


   
   
   
     
  public static JSONObject   postRequest(final String  postURL,  final  JSONObject    testData){
        JSONObject   respJson  =  null;
        HttpClient client = null;
        HttpRequest request = null;
        HttpResponse response = null;
         String  url  =  String.format("%s%s",  getBaseURL(auth.isIsLive()),  postURL);
        JSONObject   data =  null;
     //   System.out.println("BEARER_TOKEN:  "+BEARER_TOKEN); 
     //   System.out.println("BEARER_TOKEN:  "+auth.getBearerToken()); 
            try{
               client = HttpClient.newHttpClient(); 
                URI uri = new URI(url); 
                 request = HttpRequest.newBuilder(uri)
                            .POST(HttpRequest.BodyPublishers.ofString(testData.toString())) 
                           // .timeout(Duration.ofSeconds(8)) 
                            .header("User-Agent", REQUEST_PARTNER_CODE)
                            .header("Content-type", "application/json")
                           // .header("Authorization",  "Bearer "+BEARER_TOKEN)
                             .header("Authorization",  "Bearer "+auth.getBearerToken())
                            .build();
                 response = client.send(request, HttpResponse.BodyHandlers.ofString());                 
                 System.out.println("HTTP Response code := "+response.statusCode());
                 System.out.println("Response BODY:   "+response.body().toString());
                // if ((response.statusCode() == 200) &&  (response.body() != null)) {
                     String  reqResp = response.body().toString();
                     if(!StringUtils.isEmpty(reqResp) && reqResp.startsWith("{") && reqResp.endsWith("}")){
                              
                        respJson =  new JSONObject(reqResp); 
                        int   responseCode  =  respJson.getInt("responseCode");
                        if(responseCode == 200){
                           data =   respJson.getJSONObject("data"); 
                        } 
                                                    
                     }else{
                        respJson =  new JSONObject(); 
                        respJson.put("responseCode", 401);
                        respJson.put("responseMessage", LocalDateTime.now()+": "+REQUEST_PARTNER_CODE+"Bridge:: "+reqResp);
                    } 
                // }
                }catch(Exception e){
                    logger.log(Level.INFO, LocalDateTime.now()+": "+REQUEST_PARTNER_CODE+"Bridge:: Post Request Error Occured "+e.getMessage());
                    e.printStackTrace();
                }
        return     respJson;    
   }
             
  
  
  
   public static JSONObject   getRequest(final  String  getURL){
        JSONObject   respJson  =  null;
        HttpClient client = null;
        HttpRequest request = null;
        HttpResponse response = null; 
        JSONObject    data = null;
        String  url  =  String.format("%s%s",  getBaseURL(auth.isIsLive()),  getURL); 
      //  System.out.println("BEARER_TOKEN:  "+BEARER_TOKEN); 
      //  System.out.println("BEARER_TOKEN:  "+auth.getBearerToken()); 
            try{
               client = HttpClient.newHttpClient(); 
                URI uri = new URI(url); 
                 request = HttpRequest.newBuilder(uri)
                            .GET() 
                           // .timeout(Duration.ofSeconds(8)) 
                            .header("User-Agent", REQUEST_PARTNER_CODE)
                            .header("Content-type", "application/json")
                            .header("Authorization",  "Bearer "+auth.getBearerToken())
                            .build();
                 response = client.send(request, HttpResponse.BodyHandlers.ofString());                 
                 System.out.println("HTTP Response code := "+response.statusCode());
                 System.out.println("Response BODY:   "+response.body().toString());//System.out.println(response.body().toString());
                // if ((response.statusCode() == 200) &&  (response.body() != null)) {
                     String  reqResp = response.body().toString();
                     if(!StringUtils.isEmpty(reqResp) && reqResp.startsWith("{") && reqResp.endsWith("}")){
                              
                             respJson =  new JSONObject(reqResp); 
                            int   responseCode  =  respJson.getInt("responseCode");
                            if(responseCode == 200){
                               data =    respJson.getJSONObject("data"); 
                            }                                     
                     }else{
                        respJson =  new JSONObject(); 
                        respJson.put("responseCode", 401);
                        respJson.put("responseMessage", LocalDateTime.now()+": "+REQUEST_PARTNER_CODE+"Bridge:: "+reqResp);
                    } 
               //  }
                }catch(Exception e){
                    logger.log(Level.INFO, LocalDateTime.now()+": "+REQUEST_PARTNER_CODE+"Bridge:: Get Request Error Occured "+e.getMessage());
                    e.printStackTrace();
                }
        return     respJson;      
   }
             
   

  

}
