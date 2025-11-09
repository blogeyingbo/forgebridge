/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.universal.forge.forgebridge.services;

import com.universal.forge.forgebridge.directories.BillerServiceDirectory;
import com.universal.forge.forgebridge.directories.TrxnServiceDirectory;
import com.universal.forge.forgebridge.pojo.TransactionJournal;
import com.universal.forge.forgebridge.utils.CustomPool;
import com.universal.forge.forgebridge.utils.RandomStringUtil; 
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.AirtimePurchase;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.BeneficiaryListRequest;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.BillerValidationRequest;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.CableTVPaymentRequest; 
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.DataSubscriptionRequest;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.ElectricityPaymentRequest; 
import com.universal.paycard.solution.coop.pouchii.service.base.AuthToken;
import com.universal.paycard.solution.coop.pouchii.service.base.NativeGenericCaller;
import static com.universal.paycard.solution.coop.pouchii.service.base.GenericCaller.postRequest; 
import java.sql.Connection;
import java.time.LocalDateTime;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.json.JSONObject; 
import org.springframework.stereotype.Service;

/**
 *
 * @author bolaj
 */
@Service("billerService")
public class BillerService  extends  NativeGenericCaller  {
    
    private    CustomPool     dbPool  =    CustomPool.getInstance();
    private  static    AuthToken     authToken  =    AuthToken.getInstance();
    
     private static final Logger  logger = Logger.getLogger(BillerService.class.getName());    
  //  private static final Logger logger = LoggerFactory.getLogger(BillerService.class);
    
    
    public  JSONObject   getAirtimeProviders(){
        
       String  requestReference = (new StringBuilder("REQUEST-AIRTIMEPROVIDERS-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
       
        logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting  Airtime Providers from Pouchii with reference - "+requestReference); 
        JSONObject  responseJson = getRequest(BillerServiceDirectory.AIRTIME_PROVIDERS_URL);
        
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Airtime Providers Request from Pouchii with reference - "+requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+requestReference); 
            logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        } 
 
       responseJson.put("requestReference", requestReference); 
           
      return  responseJson;
    }
    
   
  
    
    public  JSONObject   getDataProviders(){
        
       String  requestReference = (new StringBuilder("REQUEST-DATAPROVIDERS-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
       logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Data Providers from Pouchii with reference - "+requestReference); 
        JSONObject  responseJson = getRequest(BillerServiceDirectory.DATA_PROVIDERS_URL);
        
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Data Providers Request from Pouchii with reference - "+requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+requestReference); 
            logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        } 
 
       responseJson.put("requestReference", requestReference); 
           
      return  responseJson;
    }
    
    
    
    public  JSONObject   getDataPlans(){
        
       String  requestReference = (new StringBuilder("REQUEST-DATAPLANS-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
       logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Data Plans from Pouchii with reference - "+requestReference); 
        JSONObject  responseJson = getRequest(BillerServiceDirectory.DATA_PLANS_URL);
        
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Data Plan Request from Pouchii with reference - "+requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+requestReference); 
            logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        } 
       responseJson.put("requestReference", requestReference); 
           
      return  responseJson;
    }
    
    
    
    
   public  JSONObject  purchaseAirtime(String  inTrxnType,  AirtimePurchase   inAirtimePurchase){
        
       inAirtimePurchase.requestReference = (new StringBuilder("REQUEST-BUYAIRTIME-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
       
      inAirtimePurchase.setTrxnReference((new StringBuilder("FORGE-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString()); 
        
        TransactionJournal   trxnJournal =  new  TransactionJournal(inTrxnType, inAirtimePurchase);   
         
        String  IdentityKey =  String.valueOf(RandomStringUtil.generateSecureRandomNum());
        Connection cron  = dbPool.getPoolConnection(IdentityKey);
       
        trxnJournal.createTrxnJournal(cron);
           
        logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Airtime Purchase from Pouchii with reference - "+inAirtimePurchase.requestReference); 
        JSONObject  responseJson =  postRequest(TrxnServiceDirectory.AIRTIME_PAYMENT_URL,  inAirtimePurchase.convertToJSON());
       
        try{  
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Airtime Purchase Request from Pouchii with reference - "+inAirtimePurchase.requestReference+" responds with status = "+responseCode);

             trxnJournal.processorResponseCode =   String.valueOf(responseCode);
             trxnJournal.processorTrxnStatus =  responseJson.getString("responseMessage");
             
             trxnJournal.updateTrxnStatus(cron);
        }catch(Exception ex){
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+inAirtimePurchase.requestReference); 
            logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }         
             
       dbPool.closePoolConnection(IdentityKey); 
       
       responseJson.put("customerReference", trxnJournal.sourceCustomerRef);
       responseJson.put("trxnReference", inAirtimePurchase.getTrxnReference());
       responseJson.put("requestReference", inAirtimePurchase.requestReference); 
           
      return  responseJson;
    }
   
   
   
   
   public  JSONObject   subscribeData(String  inTrxnType,  DataSubscriptionRequest   inDataSubscribeReq){
        
       inDataSubscribeReq.requestReference = (new StringBuilder("REQUEST-SUBSCRIBECABLETV-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
       
      inDataSubscribeReq.setTrxnReference((new StringBuilder("FORGE-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString()); 
        
        TransactionJournal   trxnJournal =  new  TransactionJournal(inTrxnType, inDataSubscribeReq);   
         
        String  IdentityKey =  String.valueOf(RandomStringUtil.generateSecureRandomNum());
        Connection cron  = dbPool.getPoolConnection(IdentityKey);
       
        trxnJournal.createTrxnJournal(cron);
           
        logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Data Subscription from Pouchii with reference - "+inDataSubscribeReq.requestReference); 
        JSONObject  responseJson =  postRequest(TrxnServiceDirectory.DATA_SUBSCRIPTION_URL,  inDataSubscribeReq.convertToJSON());

        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Data Subscription Request from Pouchii with reference - "+inDataSubscribeReq.requestReference+" responds with status = "+responseCode);

             trxnJournal.processorResponseCode =   String.valueOf(responseCode);
             trxnJournal.processorTrxnStatus =  responseJson.getString("responseMessage");
             
             trxnJournal.updateTrxnStatus(cron); 
        }catch(Exception ex){
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+inDataSubscribeReq.requestReference); 
            logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        } 
             
       dbPool.closePoolConnection(IdentityKey); 
       
       responseJson.put("customerReference", trxnJournal.sourceCustomerRef);
       responseJson.put("trxnReference", inDataSubscribeReq.getTrxnReference()); 
       responseJson.put("requestReference", inDataSubscribeReq.requestReference); 
           
      return  responseJson;
    }
   
   
   
   
   
   public  JSONObject   purchaseElectricity(String  inTrxnType,  ElectricityPaymentRequest   inElectricPaymentReq){
        
      inElectricPaymentReq.requestReference = (new StringBuilder("REQUEST-SUBSCRIBECABLETV-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
      
      inElectricPaymentReq.setTrxnReference((new StringBuilder("FORGE-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString()); 
        
        TransactionJournal   trxnJournal =  new  TransactionJournal(inTrxnType, inElectricPaymentReq);   
         
        String  IdentityKey =  String.valueOf(RandomStringUtil.generateSecureRandomNum());
        Connection cron  = dbPool.getPoolConnection(IdentityKey);
       
        trxnJournal.createTrxnJournal(cron);
         
        logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Electricity Purchase from Pouchii with reference - "+inElectricPaymentReq.requestReference); 
        JSONObject  responseJson =  postRequest(TrxnServiceDirectory.ELECTRICITY_PAYMENT_URL,  inElectricPaymentReq.convertToJSON());
        
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Electricity Payment Request from Pouchii with reference - "+inElectricPaymentReq.requestReference+" responds with status = "+responseCode);

             trxnJournal.processorResponseCode =   String.valueOf(responseCode);
             trxnJournal.processorTrxnStatus =  responseJson.getString("responseMessage");
             
             trxnJournal.updateTrxnStatus(cron); 
        }catch(Exception ex){
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+inElectricPaymentReq.requestReference); 
            logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        } 
             
       dbPool.closePoolConnection(IdentityKey); 
       
       responseJson.put("customerReference", trxnJournal.sourceCustomerRef); 
       responseJson.put("trxnReference", inElectricPaymentReq.getTrxnReference());
       responseJson.put("requestReference", inElectricPaymentReq.requestReference); 
           
      return  responseJson;
    }
   
   
   
   
   
   public  JSONObject   subscribeCableTV(String  inTrxnType,  CableTVPaymentRequest   inCableTVPaymentReq){
       
       inCableTVPaymentReq.requestReference = (new StringBuilder("REQUEST-SUBSCRIBECABLETV-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
      inCableTVPaymentReq.setTrxnReference((new StringBuilder("FORGE-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString()); 
      
        
        TransactionJournal   trxnJournal =  new  TransactionJournal(inTrxnType, inCableTVPaymentReq);   
         
        String  IdentityKey =  String.valueOf(RandomStringUtil.generateSecureRandomNum());
        Connection cron  = dbPool.getPoolConnection(IdentityKey);
       
        trxnJournal.createTrxnJournal(cron);
           
        logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting CableTV Subscription from Pouchii with reference - "+inCableTVPaymentReq.requestReference); 
        JSONObject  responseJson =  postRequest(TrxnServiceDirectory.CABLETV_SUBSCRIPTION_URL,  inCableTVPaymentReq.convertToJSON());

        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- CableTV Subscription Request from Pouchii with reference - "+inCableTVPaymentReq.requestReference+" responds with status = "+responseCode);

             trxnJournal.processorResponseCode =   String.valueOf(responseCode);
             trxnJournal.processorTrxnStatus =  responseJson.getString("responseMessage");             
             trxnJournal.updateTrxnStatus(cron); 
        }catch(Exception ex){
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+inCableTVPaymentReq.requestReference); 
            logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        } 
             
       dbPool.closePoolConnection(IdentityKey); 
       
       responseJson.put("customerReference", trxnJournal.sourceCustomerRef);
       responseJson.put("trxnReference", inCableTVPaymentReq.getTrxnReference());
       responseJson.put("requestReference", inCableTVPaymentReq.requestReference); 
           
      return  responseJson;
    }
   
   
   
   
   
   
   public  JSONObject   validateBiller(BillerValidationRequest   inBillerValidatnReq){
        
       inBillerValidatnReq.requestReference = (new StringBuilder("REQUEST-VALIDATEBILLER-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
        logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Biller Validation from Pouchii with reference - "+inBillerValidatnReq.requestReference); 
        JSONObject  responseJson =  postRequest(BillerServiceDirectory.BILLER_VALIDATION_URL,  inBillerValidatnReq.convertToJSON());
        
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Biller Validation Request from Pouchii with reference - "+inBillerValidatnReq.requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+inBillerValidatnReq.requestReference); 
            logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        } 

       responseJson.put("requestReference", inBillerValidatnReq.requestReference); 
           
      return  responseJson;
    }
   
   
   
   public  JSONObject   getGoTvBouquet(){
        
       String  requestReference = (new StringBuilder("REQUEST-GOTVBOUQUET-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
       logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting GoTv Bouquet from Pouchii with reference - "+requestReference); 
        JSONObject  responseJson = getRequest(BillerServiceDirectory.GOTV_BOUQUET_URL);
        
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- GoTV Bouquet Request from Pouchii with reference - "+requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+requestReference); 
            logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        } 
       responseJson.put("requestReference", requestReference); 
           
      return  responseJson;
    }
   
   
   public  JSONObject   getDsTvBouquet(){
        
       String  requestReference = (new StringBuilder("REQUEST-DSTVBOUQUET-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
       logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting DSTV Bouquet from Pouchii with reference - "+requestReference); 
        JSONObject  responseJson = getRequest(BillerServiceDirectory.DSTV_BOUQUET_URL);
   
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
           logger.log(Level.INFO, LocalDateTime.now()+" <---- DSTV Bouquet Request from Pouchii with reference - "+requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+requestReference); 
            logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        } 
       responseJson.put("requestReference", requestReference); 
           
      return  responseJson;
    }
   
   
   
   public  JSONObject   getStartimesBouquet(){
        
       String  requestReference = (new StringBuilder("REQUEST-STARTIMESBOUQUET-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
       logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Startimes Bouquet from Pouchii with reference - "+requestReference);
        JSONObject  responseJson = getRequest(BillerServiceDirectory.STARTIMES_BOUQUET_URL); 
        
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Startimes Bouquet Request from Pouchii with reference - "+requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
           logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+requestReference); 
           logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }
       responseJson.put("requestReference", requestReference); 
           
      return  responseJson;
    }
   
   
   public  JSONObject   getElectricityBillers(){
        
       String  requestReference = (new StringBuilder("REQUEST-ELECTRICITYBILLERS-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
       logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Power Providers from Pouchii with reference - "+requestReference); 
        JSONObject  responseJson = getRequest(BillerServiceDirectory.POWER_PROVIDERS_URL);
        
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Electricity Providers (DISCOS) Request from Pouchii with reference - "+requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
           logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+requestReference); 
           logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }
       responseJson.put("requestReference", requestReference); 
           
      return  responseJson;
    }
   
   
   
   
   
   public  JSONObject   getCableTVBillers(){
        
      String  requestReference = (new StringBuilder("REQUEST-CABLETVBILLERS-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
        logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting CableTV Providers from Pouchii with reference - "+requestReference); 
        JSONObject  responseJson =  getRequest(BillerServiceDirectory.CABLETV_PROVIDERS_URL);
 
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- CableTv Billers Request from Pouchii with reference - "+requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
           logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+requestReference); 
           logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }
       responseJson.put("requestReference",  requestReference); 
           
      return  responseJson;
    }
   
   
   
    public  JSONObject   getAirtimeBeneficiaries(BeneficiaryListRequest   inBeneficiaryListReq){
        
        String  requestReference = (new StringBuilder("REQUEST-AIRTIMEBENEF-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
       logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Airtime Beneficiaries from Pouchii with reference - "+requestReference); 
        JSONObject  responseJson =  postRequest(BillerServiceDirectory.AIRTIME_BENEFICIARY_URL, inBeneficiaryListReq.convertToJSON());
        
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Airtime Beneficiaries Request from Pouchii with reference - "+requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
           logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+requestReference); 
           logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }
       responseJson.put("requestReference",  requestReference); 
           
      return  responseJson;
    }
    
    
     
    public  JSONObject   getDataBeneficiaries(BeneficiaryListRequest   inBeneficiaryListReq){
        
         String  requestReference = (new StringBuilder("REQUEST-DATABENEF-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
        logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Data Beneficiaries from Pouchii with reference - "+requestReference); 
        JSONObject  responseJson =  postRequest(BillerServiceDirectory.DATA_BENEFICIARY_URL, inBeneficiaryListReq.convertToJSON());
 
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Data Beneficiaries Request from Pouchii with reference - "+requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
           logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+requestReference); 
           logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }
         responseJson.put("requestReference",  requestReference); 
           
      return  responseJson;
    }
    
    
    public  JSONObject   getPowerBeneficiaries(BeneficiaryListRequest   inBeneficiaryListReq){
        
      String  requestReference = (new StringBuilder("REQUEST-ELECTRICITYBENEF-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        

         logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Electricity Beneficiaries from Pouchii with reference - "+requestReference); 
        JSONObject  responseJson =  postRequest(BillerServiceDirectory.ELECTRICITY_BENEFICIARY_URL, inBeneficiaryListReq.convertToJSON());
 
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Electricity Beneficiaries Request from Pouchii with reference - "+requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
           logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+requestReference); 
           logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }
       responseJson.put("requestReference",  requestReference); 
           
      return  responseJson;
    }
    
    
    
    public  JSONObject   getGoTvBeneficiaries(BeneficiaryListRequest   inBeneficiaryListReq){
        
      String  requestReference = (new StringBuilder("REQUEST-GOTVBENEF-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
      logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting GOTV Beneficiaries from Pouchii with reference - "+requestReference); 
        JSONObject  responseJson =  postRequest(BillerServiceDirectory.GOTV_BENEFICIARY_URL, inBeneficiaryListReq.convertToJSON());
 
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- GoTv Beneficiaries Request from Pouchii with reference - "+requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
           logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+requestReference); 
           logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }
       responseJson.put("requestReference",  requestReference); 
           
      return  responseJson;
    }
    
    
    
    public  JSONObject   getDsTvBeneficiaries(BeneficiaryListRequest   inBeneficiaryListReq){
        
      String  requestReference = (new StringBuilder("REQUEST-DSTVBENEF-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
      logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting DsTv Beneficiaries from Pouchii with reference - "+requestReference); 
        JSONObject  responseJson =  postRequest(BillerServiceDirectory.DSTV_BENEFICIARY_URL, inBeneficiaryListReq.convertToJSON());
        
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- DsTv Beneficiaries Request from Pouchii with reference - "+requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
           logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+requestReference); 
           logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }
       responseJson.put("requestReference",  requestReference); 
           
      return  responseJson;
    }
    
    
    
    public  JSONObject   getStartimesBeneficiaries(BeneficiaryListRequest   inBeneficiaryListReq){
        
      String  requestReference = (new StringBuilder("REQUEST-STARTIMESBENEF-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
      logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Startimes Beneficiaries from Pouchii with reference - "+requestReference); 
        JSONObject  responseJson =  postRequest(BillerServiceDirectory.STARTIMES_BENEFICIARY_URL, inBeneficiaryListReq.convertToJSON());
        
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Startimes Beneficiaries Request from Pouchii with reference - "+requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
           logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+requestReference); 
           logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }
       responseJson.put("requestReference",  requestReference); 
           
      return  responseJson;
    }
    
    
    
    
    
    
    
    
    
}
