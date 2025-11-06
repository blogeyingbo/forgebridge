
package  com.universal.paycard.solution.coop.pouchii.service.base;
 
 
import com.universal.forge.forgebridge.pojo.Authourization; 
import static com.universal.paycard.solution.coop.pouchii.service.base.AuthourizationInterface.getBaseURL; 
import org.json.JSONObject; 
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono; 

/**
 *
 * @author BOLAJI-OGEYINGBO
 */
public  class  ReactiveGenericCaller   extends     AuthourizationInterface {
    
    private   static  AuthToken   auth  =  null;
    
       
  //  private static final java.util.logging.Logger  logger = java.util.logging.Logger.getLogger(ReactiveGenericCaller.class.getName());
    private static final Logger logger = LoggerFactory.getLogger(ReactiveGenericCaller.class);
   
    
    public   ReactiveGenericCaller(){}
   
   
    public   ReactiveGenericCaller(AuthToken   inAuth){
     auth  =  inAuth;
    }
   
   
                                
                                
      public static  synchronized void  callAuthenticate(final String  postURL,  final  JSONObject    testData){
        
       System.out.println("Starting NON-BLOCKING POST Request call!");

        Mono<String>  postResponseMono = WebClient.create()
          .post()          
          .uri(String.format("%s%s",   getBaseURL(auth.isIsLive()),  postURL))
          .header("User-Agent", "FORGE")
          .header("Content-type", "application/json")
          .header("Authorization",  "Bearer "+auth.getBearerToken())
          .bodyValue(testData)
          .retrieve()
          .bodyToMono(String.class);
   
         JSONObject reqRespJson =  new JSONObject(postResponseMono); 
         
         int   responseCode  =  reqRespJson.getInt("responseCode");
        String   responseMessage  =  reqRespJson.getString("responseMessage");
         System.out.println("Login:   -->  "+responseCode);
         System.out.println("Login:   -->  "+responseMessage);
        if(responseCode == 200){
           JSONObject  data =    reqRespJson.getJSONObject("data");
           JSONObject  authourization =    data.getJSONObject("authorization");
           auth.setBearerToken(data.getString("token")); 
           auth.setRefreshToken(data.getString("refreshToken"));
        } else{
           System.out.println(reqRespJson.getString("responseMessage"));
        }
       //return  responseCode;
    } 
   
    
    
    
    public static  synchronized void  getRefreshedToken(final String  getURL){
        
       System.out.println("Starting NON-BLOCKING POST Request call!");

        Mono<String>  getResponseMono = WebClient.create()
          .get()          
          .uri(String.format("%s%s",   getBaseURL(auth.isIsLive()),  getURL))
          .header("User-Agent", "FORGE")
          .header("Content-type", "application/json")
          .header("Refresh-Authorization-Token", auth.getRefreshToken())
          .header("Authorization",  "Bearer "+ auth.getBearerToken()) 
          .retrieve()
          .bodyToMono(String.class);
   
         JSONObject reqRespJson =  new JSONObject(getResponseMono); 
        int   responseCode  =  reqRespJson.getInt("responseCode");
        if(responseCode == 200){
            JSONObject  data =    reqRespJson.getJSONObject("data");
              auth.setBearerToken(data.getString("token")); 
              auth.setRefreshToken(data.getString("refreshToken"));
        }else{
            System.out.println(reqRespJson.getString("responseMessage"));
        }
       //return  responseCode;
    } 
    
    
    
    
    
    
    public static   Mono<JSONObject>  postRequest(final String  postURL,  final  JSONObject    testData){
        
       System.out.println("Starting NON-BLOCKING POST Request call!");

        Mono<JSONObject>  postResponseMono = WebClient.create()
          .post()          
          .uri(String.format("%s%s",   getBaseURL(auth.isIsLive()),  postURL))
          .header("User-Agent", "FORGE")
          .header("Content-type", "application/json")
          .header("Authorization",  "Bearer "+ auth.getBearerToken()) 
          .bodyValue(testData)
          .retrieve()
          .bodyToMono(JSONObject.class);
         
        JSONObject reqRespJson =  new JSONObject(postResponseMono); 
        int   responseCode  =  reqRespJson.getInt("responseCode");
        if(responseCode != 200){
            System.out.println(reqRespJson.getString("responseMessage"));
        } 
        
        System.out.println("Exiting NON-BLOCKING POST Request call!");
       return  postResponseMono;
    }
    
    
    
    
    public static   Flux<JSONObject>  postRequestFlux(final String  postURL,  final  JSONObject    testData){
        
       System.out.println("Starting NON-BLOCKING POST Request call!");

        Flux<JSONObject>  postResponseFlux = WebClient.create()
          .post()          
          .uri(String.format("%s%s",   getBaseURL(auth.isIsLive()),  postURL))
          .header("User-Agent", "FORGE")
          .header("Content-type", "application/json")
          .header("Authorization",  "Bearer "+ auth.getBearerToken()) 
          .bodyValue(testData)
          .retrieve()
          .bodyToFlux(JSONObject.class);

      //  postResponseFlux.subscribe(product -> System.out.println(JSONObject.toString()));

        System.out.println("Exiting NON-BLOCKING POST Request call!");
        return  postResponseFlux;
    }
    
    
           
  
  
  public static   Mono<JSONObject>  getRequest(final  String  getURL){
        
       System.out.println("Starting NON-BLOCKING POST Request call!");

        Mono<JSONObject>  getResponseMono = WebClient.create()
          .get()
          .uri(String.format("%s%s",   getBaseURL(auth.isIsLive()),  getURL)) 
          .header("User-Agent", "FORGE")
          .header("Content-type", "application/json")
          .header("Authorization",  "Bearer "+ auth.getBearerToken()) 
          .retrieve()
          .bodyToMono(JSONObject.class);
 
         JSONObject reqRespJson =  new JSONObject(getResponseMono); 
        int   responseCode  =  reqRespJson.getInt("responseCode");
        if(responseCode != 200){
            System.out.println(reqRespJson.getString("responseMessage"));
        } 
        
        System.out.println("Exiting NON-BLOCKING POST Request call!");
        return  getResponseMono;
    }
  
  
  
   public static   Flux<JSONObject>  getRequestFlux(final  String  getURL){
        
       System.out.println("Starting NON-BLOCKING POST Request call!");

        Flux<JSONObject>  getResponseFlux = WebClient.create()
          .get()
          .uri(String.format("%s%s",   getBaseURL(auth.isIsLive()), getURL)) 
          .header("User-Agent", "FORGE")
          .header("Content-type", "application/json")
          .header("Authorization",  "Bearer "+ auth.getBearerToken()) 
          .retrieve()
          .bodyToFlux(JSONObject.class);

        // getResponseFlux.subscribe(product -> log.info(product.toString()));

        System.out.println("Exiting NON-BLOCKING POST Request call!");
        return  getResponseFlux;
    }
   
   
    
   
   
   
   
   
   
   
   
   
    
    
    public static   void  callAuthenticate(final boolean IS_LIVE,  final String  postURL,  final  JSONObject    testData){
        
       System.out.println("Starting NON-BLOCKING POST Request call!");

        Mono<String>  postResponseMono = WebClient.create()
          .post()          
          .uri(String.format("%s%s",  getBaseURL(IS_LIVE),  postURL))
          .header("User-Agent", "FORGE")
          .header("Content-type", "application/json")
          .header("Authorization",  "Bearer "+auth.getBearerToken())
          .bodyValue(testData)
          .retrieve()
          .bodyToMono(String.class);
   
         JSONObject reqRespJson =  new JSONObject(postResponseMono); 
         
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
           System.out.println(reqRespJson.getString("responseMessage"));
        }
       //return  responseCode;
    } 
   
    
    
    
    public static   void  getRefreshedToken(final boolean IS_LIVE,  final String  getURL){
        
       System.out.println("Starting NON-BLOCKING POST Request call!");

        Mono<String>  getResponseMono = WebClient.create()
          .get()          
          .uri(String.format("%s%s",  getBaseURL(IS_LIVE), getURL))
          .header("User-Agent", "FORGE")
          .header("Content-type", "application/json")
          .header("Refresh-Authorization-Token", auth.getBearerToken())
          .header("Authorization",  "Bearer "+auth.getBearerToken()) 
          .retrieve()
          .bodyToMono(String.class);
   
         JSONObject reqRespJson =  new JSONObject(getResponseMono); 
        int   responseCode  =  reqRespJson.getInt("responseCode");
        if(responseCode == 200){
            JSONObject  data =    reqRespJson.getJSONObject("data");
              auth.setBearerToken(data.getString("token")); 
              auth.setRefreshToken(data.getString("refreshToken"));
        }else{
            System.out.println(reqRespJson.getString("responseMessage"));
        }
       //return  responseCode;
    } 
    
    
    
    
    
    
    public static   Mono<JSONObject>  postRequest(final boolean IS_LIVE,  final String  postURL,  final  JSONObject    testData){
        
       System.out.println("Starting NON-BLOCKING POST Request call!");

        Mono<JSONObject>  postResponseMono = WebClient.create()
          .post()          
          .uri(String.format("%s%s",  getBaseURL(IS_LIVE),  postURL))
          .header("User-Agent", "FORGE")
          .header("Content-type", "application/json")
          .header("Authorization",  "Bearer "+auth.getBearerToken())
          .bodyValue(testData)
          .retrieve()
          .bodyToMono(JSONObject.class);
         
        JSONObject reqRespJson =  new JSONObject(postResponseMono); 
        int   responseCode  =  reqRespJson.getInt("responseCode");
        if(responseCode != 200){
            System.out.println(reqRespJson.getString("responseMessage"));
        } 
        
        System.out.println("Exiting NON-BLOCKING POST Request call!");
       return  postResponseMono;
    }
    
    
    
    
    public static   Flux<JSONObject>  postRequestFlux(final boolean IS_LIVE,  final String  postURL,  final  JSONObject    testData){
        
       System.out.println("Starting NON-BLOCKING POST Request call!");

        Flux<JSONObject>  postResponseFlux = WebClient.create()
          .post()          
          .uri(String.format("%s%s",  getBaseURL(IS_LIVE),  postURL))
          .header("User-Agent", "FORGE")
          .header("Content-type", "application/json")
          .header("Authorization",  "Bearer "+auth.getBearerToken())
          .bodyValue(testData)
          .retrieve()
          .bodyToFlux(JSONObject.class);

      //  postResponseFlux.subscribe(product -> System.out.println(JSONObject.toString()));

        System.out.println("Exiting NON-BLOCKING POST Request call!");
        return  postResponseFlux;
    }
    
    
           
  
  
  public static   Mono<JSONObject>  getRequest(final boolean IS_LIVE,  final  String  getURL){
        
       System.out.println("Starting NON-BLOCKING POST Request call!");

        Mono<JSONObject>  getResponseMono = WebClient.create()
          .get()
          .uri(String.format("%s%s",  getBaseURL(IS_LIVE),  getURL))
          .header("User-Agent", "FORGE")
          .header("Content-type", "application/json")
          .header("Authorization",  "Bearer "+auth.getBearerToken()) 
          .retrieve()
          .bodyToMono(JSONObject.class);
 
         JSONObject reqRespJson =  new JSONObject(getResponseMono); 
        int   responseCode  =  reqRespJson.getInt("responseCode");
        if(responseCode != 200){
            System.out.println(reqRespJson.getString("responseMessage"));
        } 
        
        System.out.println("Exiting NON-BLOCKING POST Request call!");
        return  getResponseMono;
    }
  
  
  
   public static   Flux<JSONObject>  getRequestFlux(final boolean IS_LIVE,  final  String  getURL){
        
       System.out.println("Starting NON-BLOCKING POST Request call!");

        Flux<JSONObject>  getResponseFlux = WebClient.create()
          .get()
          .uri(String.format("%s%s",  getBaseURL(IS_LIVE),  getURL)) 
          .header("User-Agent", "FORGE")
          .header("Content-type", "application/json")
          .header("Authorization",  "Bearer "+auth.getBearerToken()) 
          .retrieve()
          .bodyToFlux(JSONObject.class);

        // getResponseFlux.subscribe(product -> log.info(product.toString()));

        System.out.println("Exiting NON-BLOCKING POST Request call!");
        return  getResponseFlux;
    }
   
   
    
   
   
   
   
   
   //Example
   /****
   public Flux<Product> getProductsNonBlocking() {
    log.info("Starting NON-BLOCKING Controller!");

    Flux<Product> productFlux = WebClient.create()
      .get()
      .uri(getSlowServiceBaseUri() + SLOW_SERVICE_PRODUCTS_ENDPOINT_NAME)
      .retrieve()
      .bodyToFlux(Product.class);

    productFlux.subscribe(product -> log.info(product.toString()));

    log.info("Exiting NON-BLOCKING Controller!");
    return productFlux;
  }
  * ***/
   
   
   
     
}
