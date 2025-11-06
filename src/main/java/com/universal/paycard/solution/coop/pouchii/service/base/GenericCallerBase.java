
package  com.universal.paycard.solution.coop.pouchii.service.base;
 

import com.universal.forge.forgebridge.pojo.Authourization;
import com.universal.paycard.solution.coop.pouchii.merchant.out.responses.MerchantIntAuthResponse;

 
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import org.apache.commons.lang.StringUtils;
import org.json.JSONObject; 

/**
 *
 * @author BOLAJI-OGEYINGBO
 */
public  class  GenericCallerBase   extends     AuthourizationInterface {
    
    private   static  Authourization   auth  =  null;
   
    /***
   public   String   testAuthenticateCall(final  JSONObject    testData){
        return    callAuthenticate(false, AuthourizationTestData.LOGIN, testData);
   } 
   
   public   JSONObject   testBankGet(){
        return    getRequest(false, AuthourizationTestData.BANK_LIST);
   } 
   ***/ 
    
    
   public   GenericCallerBase(){}
   
   public   GenericCallerBase(Authourization   inAuth){
     auth  =  inAuth;
   }
    
      
   public  static synchronized  String   callAuthenticate(final boolean IS_LIVE,  final String  inURL, final  JSONObject    testData){
        JSONObject   respJson =  new JSONObject();
        HttpClient client = null;
        HttpRequest request = null;
        HttpResponse response = null; 
         String  url  =  String.format("%s%s",  getBaseURL(IS_LIVE),  inURL);
        String   token =  ""; 
        System.out.println("Calling authenticate().... . . . .  .  ."+url); 
            try{
               client = HttpClient.newHttpClient(); 
                URI uri = new URI(url); 
                 request = HttpRequest.newBuilder(uri)
                            .POST(HttpRequest.BodyPublishers.ofString(testData.toString())) 
                            .header("Content-type", "application/json")
                            .build();
                 response = client.send(request, HttpResponse.BodyHandlers.ofString());                 
                 System.out.println("HTTP Response code := "+response.statusCode());
               //  System.out.println("Response BODY:   "+response.body().toString());
                 if ((response.statusCode() == 200) &&  (response.body() != null)) {
                     String  reqResp = response.body().toString();
                     
                     if(!StringUtils.isEmpty(reqResp) && reqResp.startsWith("{") && reqResp.endsWith("}")){
                              
                        JSONObject reqRespJson =  new JSONObject(reqResp); 
                             int   responseCode  =  reqRespJson.getInt("responseCode");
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
                 } 
                }catch(Exception e){
                    e.printStackTrace();
                }
        return     token;    
   }
    
    
   
   
    public static synchronized String   getRefreshedToken(final boolean IS_LIVE,  final  String  getURL){
        JSONObject   respJson  =  new JSONObject();
        HttpClient client = null;
        HttpRequest request = null;
        HttpResponse response = null; 
        String    token =  "";
        String    refreshToken =  "";
        String  url  =  String.format("%s%s",  getBaseURL(IS_LIVE),  getURL); 
        //System.out.println("auth.getBearerToken():  "+auth.getBearerToken()); 
       // System.out.println("REFRESH_TOKEN:  "+REFRESH_TOKEN); 
            try{
               client = HttpClient.newHttpClient(); 
                URI uri = new URI(url); 
                 request = HttpRequest.newBuilder(uri)
                            .GET() 
                            .header("Content-type", "application/json")
                            .header("Refresh-Authorization-Token", auth.getBearerToken())
                            .header("Authorization",  "Bearer "+auth.getBearerToken())
                            .build();
                 response = client.send(request, HttpResponse.BodyHandlers.ofString());                 
                 System.out.println("HTTP Response code := "+response.statusCode());
                 System.out.println("Response BODY:   "+response.body().toString());//System.out.println(response.body().toString());
                 if ((response.statusCode() == 200) &&  (response.body() != null)) {
                     String  reqResp = response.body().toString();
                     if(!StringUtils.isEmpty(reqResp) && reqResp.startsWith("{") && reqResp.endsWith("}")){
                              
                              JSONObject reqRespJson =  new JSONObject(reqResp); 
                             int   responseCode  =  reqRespJson.getInt("responseCode");
                             if(responseCode == 200){
                               JSONObject  data =    reqRespJson.getJSONObject("data");
                               auth.setBearerToken(data.getString("token"));
                                auth.setRefreshToken(data.getString("refreshToken"));
                             }                                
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
        HttpResponse response = null;
         String  url  =  String.format("%s%s",  getBaseURL(IS_LIVE),  postURL);
        JSONObject   data =  new JSONObject();
        System.out.println("auth.getBearerToken():  "+auth.getBearerToken()); 
            try{
               client = HttpClient.newHttpClient(); 
                URI uri = new URI(url); 
                 request = HttpRequest.newBuilder(uri)
                            .POST(HttpRequest.BodyPublishers.ofString(testData.toString())) 
                            .header("Content-type", "application/json")
                            .header("Authorization",  "Bearer "+auth.getBearerToken())
                            .build();
                 response = client.send(request, HttpResponse.BodyHandlers.ofString());                 
                 System.out.println("HTTP Response code := "+response.statusCode());
                 System.out.println("Response BODY:   "+response.body().toString());
                 if ((response.statusCode() == 200) &&  (response.body() != null)) {
                     String  reqResp = response.body().toString();
                     if(!StringUtils.isEmpty(reqResp) && reqResp.startsWith("{") && reqResp.endsWith("}")){
                              
                        JSONObject reqRespJson =  new JSONObject(reqResp); 
                        int   responseCode  =  reqRespJson.getInt("responseCode");
                        if(responseCode == 200){
                           data =   reqRespJson.getJSONObject("data"); 
                        } 
                                                    
                     }  
                 }
                }catch(Exception e){
                    e.printStackTrace();
                }
        return     data;    
   }
             
  
  
  
   public static JSONObject   getRequest(final boolean IS_LIVE,  final  String  getURL){
        JSONObject   respJson  =  new JSONObject();
        HttpClient client = null;
        HttpRequest request = null;
        HttpResponse response = null; 
        JSONObject    data =  new JSONObject();
        String  url  =  String.format("%s%s",  getBaseURL(IS_LIVE),  getURL); 
        System.out.println("auth.getBearerToken():  "+auth.getBearerToken()); 
            try{
               client = HttpClient.newHttpClient(); 
                URI uri = new URI(url); 
                 request = HttpRequest.newBuilder(uri)
                            .GET() 
                            .header("Content-type", "application/json")
                            .header("Authorization",  "Bearer "+auth.getBearerToken())
                            .build();
                 response = client.send(request, HttpResponse.BodyHandlers.ofString());                 
                 System.out.println("HTTP Response code := "+response.statusCode());
                 System.out.println("Response BODY:   "+response.body().toString());//System.out.println(response.body().toString());
                 if ((response.statusCode() == 200) &&  (response.body() != null)) {
                     String  reqResp = response.body().toString();
                     if(!StringUtils.isEmpty(reqResp) && reqResp.startsWith("{") && reqResp.endsWith("}")){
                              
                             JSONObject reqRespJson =  new JSONObject(reqResp); 
                            int   responseCode  =  reqRespJson.getInt("responseCode");
                            if(responseCode == 200){
                               data =    reqRespJson.getJSONObject("data"); 
                            }                                     
                     }  
                 }
                }catch(Exception e){
                    e.printStackTrace();
                }
        return     data;      
   }
             
   
     
}
