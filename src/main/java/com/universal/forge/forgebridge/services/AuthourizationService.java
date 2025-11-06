/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.universal.forge.forgebridge.services;

import com.universal.forge.forgebridge.directories.AuthourizationDirectory;
import com.universal.forge.forgebridge.pojo.Authourization;
import com.universal.forge.forgebridge.pojo.TransactionJournal;
import com.universal.forge.forgebridge.utils.CustomPool;
import com.universal.forge.forgebridge.utils.RandomStringUtil;
import com.universal.paycard.solution.coop.pouchii.service.base.AuthToken;
import com.universal.forge.forgebridge.dai.AuthourizationInterface;
import com.universal.paycard.solution.coop.pouchii.service.base.NativeGenericCaller;
import static com.universal.paycard.solution.coop.pouchii.service.base.GenericCaller.postRequest;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.AuthourizationRequest;
import java.sql.Connection;
import java.util.logging.Logger;
import org.json.JSONObject;
import org.springframework.stereotype.Service;

/**
 *
 * @author bolaj
 */
@Service("authourizationService") 
public class AuthourizationService  extends  NativeGenericCaller   {
    
    private    CustomPool     dbPool  =    CustomPool.getInstance();
   // private  static    AuthToken     authToken  =    AuthToken.getInstance();
    
     private static final Logger  logger = Logger.getLogger(AuthourizationService.class.getName());    
  //  private static final Logger logger = LoggerFactory.getLogger(AuthourizationService.class);
    
  
    
    
    
    /****
    public  boolean  doAuthourize(String  inTrxnType,  boolean  isLIVE){
        
        boolean  isSuccess  = false;
        String  IdentityKey =  String.valueOf(RandomStringUtil.generateSecureRandomNum());
        Connection cron  = dbPool.getPoolConnection(IdentityKey);
          
        Authourization   auth  =  Authourization.fetchAuthourization(cron, !AuthourizationInterface.LIVE);
        
        dbPool.closePoolConnection(IdentityKey); 
       
        AuthourizationRequest   authReq =  new  AuthourizationRequest();
        authReq.setUsername(auth.getUsername());
        authReq.setPassword(auth.getPassword());
        authReq.setRememberMe(true); 
        
        int respCode =  callAuthenticate(false,  AuthourizationDirectory.AUTH_URL,  authReq.convertToJSON());
 
        dbPool.closePoolConnection(IdentityKey); 
       
       if(respCode == 201) {
            isSuccess  = true;
        }
           
      return  isSuccess;
    }
    
    * ****/
    
    
}
