/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.universal.forge.forgebridge.services;

import com.universal.forge.forgebridge.directories.TrxnServiceDirectory;
import com.universal.forge.forgebridge.pojo.TransactionJournal;
import com.universal.forge.forgebridge.utils.CustomPool;
import com.universal.forge.forgebridge.utils.RandomStringUtil; 
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.AcceptOrRejectRequestMoney;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.AirtimePurchase;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.CableTVPaymentRequest;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.DataSubscriptionRequest;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.DisbursePaymentReq;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.ElectricityPaymentRequest;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.FundTransfer;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.MyTrxnHistoryRequest;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.RequestMoney;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.RuntimeParameterReq;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.SameOwnerWalletTransferReq;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.SendMoney;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.SuperAgentTellerTrxnReq;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.TellerTrxnHistoryRequest;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.TrxnAuthourization;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.TrxnHistoryDownloadRequest;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.TrxnUserGraphReportReq;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.UserTrxnFlowReportReq;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.ValidatePaymentRequest;
import com.universal.paycard.solution.coop.pouchii.in.requests.DepositNotifyRequestData; 
import com.universal.paycard.solution.coop.pouchii.service.base.AuthToken;
import com.universal.paycard.solution.coop.pouchii.service.base.NativeGenericCaller;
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
@Service("transactionService")
public class TransactionService  extends  NativeGenericCaller  {
    
    private   static  CustomPool     dbPool  =    CustomPool.getInstance();
    private  static    AuthToken     authToken  =    AuthToken.getInstance();
    
     private static final Logger  logger = Logger.getLogger(TransactionService.class.getName());    
  //  private static final Logger logger = LoggerFactory.getLogger(TransactionService.class);
    
    
    public  JSONObject  updateWalletBalance(String  inTrxnType,  DepositNotifyRequestData  depositNotifyRequestData){
        JSONObject  resp  = new JSONObject();
        
        String  adviseReference  =  (new StringBuilder("ADVISE-FUNDWALLETNOTIFY-"))
                                       .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString();
        
        TransactionJournal   trxnJournal =  new  TransactionJournal(inTrxnType);        
        
           String  IdentityKey =  String.valueOf(RandomStringUtil.generateSecureRandomNum());
           Connection cron  = dbPool.getPoolConnection(IdentityKey);
       
            trxnJournal.createTrxnJournal(cron); 
              
           dbPool.closePoolConnection(IdentityKey); 
           
           resp.put("responseCode", 200);
           resp.put("responseMessage", "Successfull");
           resp.put("transactionReference", trxnJournal.trxnReference);
           resp.put("adviseReference", adviseReference);
           
        return  resp;
    }
    
    
    
     
    
    
    
    public  JSONObject   fundTransfer(String  inTrxnType,  FundTransfer   fundTransfer){
       
        fundTransfer.transactionReference =  (new StringBuilder("FORGE-"))
                                       .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
        if(!fundTransfer.recipientBankCode.equalsIgnoreCase("WALLET")){
            fundTransfer.requestReference =  (new StringBuilder("REQUEST-FUNDTRANSFERTOBANK-"))
                                       .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString();
        }else{
            fundTransfer.requestReference =  (new StringBuilder("REQUEST-FUNDTRANSFERTOWALLET-"))
                                       .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        }
        
        TransactionJournal   trxnJournal =  new  TransactionJournal(inTrxnType, fundTransfer);    
        
        String  IdentityKey =  String.valueOf(RandomStringUtil.generateSecureRandomNum());
        Connection cron  = dbPool.getPoolConnection(IdentityKey);
       
        trxnJournal.createTrxnJournal(cron);

         logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Fund Transfer from Pouchii with reference - "+fundTransfer.requestReference);
        JSONObject  responseJson =  postRequest(TrxnServiceDirectory.FUND_TRANSFER_URL,  fundTransfer.convertToJSON());
        
        try {
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Fund Transfer Request from Pouchii with reference - "+fundTransfer.requestReference+" responds with status = "+responseCode);

               trxnJournal.processorResponseCode =   String.valueOf(responseCode);
               trxnJournal.processorTrxnStatus =  responseJson.getString("responseMessage");
                    if(responseCode == 200){  
                         trxnJournal.trxnStatusCode = "00";  
                         trxnJournal.updateTrxnStatus(cron);
                      }  else{   trxnJournal.trxnStatusCode = "99";  }
            }catch(Exception ex){
                logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+fundTransfer.requestReference); 
                logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
            } 
              
             responseJson.put("trxnReference", trxnJournal.trxnReference);
             responseJson.put("customerReference", trxnJournal.sourceCustomerRef);
             responseJson.put("requestReference", fundTransfer.requestReference);
             
       dbPool.closePoolConnection(IdentityKey); 
           
      return  responseJson;
    }
    
    
    
    
    
     public  JSONObject   sendMoney(String  inTrxnType,  SendMoney   inSendmoney){
        
        inSendmoney.transactionReference =  (new StringBuilder("FORGE-"))
                                       .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
        if(!inSendmoney.recipientBankCode.equalsIgnoreCase("WALLET")){
            inSendmoney.requestReference =  (new StringBuilder("REQUEST-SENDMONEYTOBANK-"))
                                       .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString();
        }else{
            inSendmoney.requestReference =  (new StringBuilder("REQUEST-SENDMONEYTOWALLET-"))
                                       .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        }
        
        TransactionJournal   trxnJournal =  new  TransactionJournal(inTrxnType,  inSendmoney);   
        
        String  IdentityKey =  String.valueOf(RandomStringUtil.generateSecureRandomNum());
        Connection cron  = dbPool.getPoolConnection(IdentityKey);
       
        trxnJournal.createTrxnJournal(cron);
           
        logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Send Money from Pouchii with reference - "+inSendmoney.requestReference);
        JSONObject  responseJson =  postRequest(TrxnServiceDirectory.SEND_MONEY_URL,  inSendmoney.convertToJSON());

        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Send Money Request from Pouchii with reference - "+inSendmoney.requestReference+" responds with status = "+responseCode);
            if(responseCode == 200){  
                 trxnJournal.trxnStatusCode = "00";  
                trxnJournal.updateTrxnStatus(cron);
             }
             else{   trxnJournal.trxnStatusCode = "99";  }
            trxnJournal.processorResponseCode =   String.valueOf(responseCode);
             trxnJournal.processorTrxnStatus =  responseJson.getString("responseMessage");
        }catch(Exception ex){
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+inSendmoney.requestReference); 
            logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }    
        
       dbPool.closePoolConnection(IdentityKey); 
           
       responseJson.put("trxnReference", trxnJournal.trxnReference);
       responseJson.put("customerReference", trxnJournal.sourceCustomerRef);
       responseJson.put("requestReference", inSendmoney.requestReference);
       
      return  responseJson;
    }
     
     
    
     
     
   public  JSONObject  requestMoney(String  inTrxnType,  RequestMoney   inReqmoney){
        
      inReqmoney.setRequestReference((new StringBuilder("REQUEST-REQUESTMONEY-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString()); 
        
        TransactionJournal   trxnJournal =  new  TransactionJournal(inTrxnType, inReqmoney);   
         
        String  IdentityKey =  String.valueOf(RandomStringUtil.generateSecureRandomNum());
        Connection cron  = dbPool.getPoolConnection(IdentityKey);
       
        trxnJournal.createTrxnJournal(cron);
           
        logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting (Request Money) from Pouchii with reference - "+inReqmoney.requestReference);
        JSONObject  responseJson =  postRequest(TrxnServiceDirectory.REQUEST_MONEY_URL,  inReqmoney.convertToJSON());
        
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- (Request Money) Request from Pouchii with reference - "+inReqmoney.requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+inReqmoney.requestReference); 
            logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }     

       dbPool.closePoolConnection(IdentityKey); 
       
       responseJson.put("customerReference", trxnJournal.sourceCustomerRef);
       responseJson.put("requestReference", inReqmoney.getRequestReference());
           
      return  responseJson;
    }
     
     
   
   
   
   
    public  JSONObject  acceptOrRejectRequestMoney(String  inTrxnType,  AcceptOrRejectRequestMoney  acceptOrRejectReqMoney){
        
       acceptOrRejectReqMoney.trxnReference = (new StringBuilder("FORGE-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
        if((acceptOrRejectReqMoney.getCancelRequest() == false)
                &&  (acceptOrRejectReqMoney.getRequestMoneyStatus()  == true)){
               acceptOrRejectReqMoney.requestReference = (new StringBuilder("REQUEST-APPROVEREQUESTMONEY-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        }else{
             acceptOrRejectReqMoney.requestReference = (new StringBuilder("REQUEST-DECLINEREQUESTMONEY-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        }
        
        TransactionJournal   trxnJournal =  new  TransactionJournal(inTrxnType, acceptOrRejectReqMoney);   
         
        String  IdentityKey =  String.valueOf(RandomStringUtil.generateSecureRandomNum());
        Connection cron  = dbPool.getPoolConnection(IdentityKey);
        
        logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting (ACCEPTANCE / REJECTION of Request Money) from Pouchii with reference - "+acceptOrRejectReqMoney.requestReference);
        JSONObject  responseJson =  postRequest(TrxnServiceDirectory.ACCEPT_REJECT_REQUEST_MONEY_URL,  acceptOrRejectReqMoney.convertToJSON());

        try{
             int   responseCode  =  responseJson.getInt("responseCode");
             logger.log(Level.INFO, LocalDateTime.now()+" <---- (ACCEPTANCE / REJECTION of Request Money) Request from Pouchii with reference - "+acceptOrRejectReqMoney.requestReference+" responds with status = "+responseCode);
         
             trxnJournal.processorResponseCode =   String.valueOf(responseCode);
             trxnJournal.processorTrxnStatus =  responseJson.getString("responseMessage");
             
              if(responseCode == 200){  
                    trxnJournal.trxnStatusCode = "00";   
                    if((acceptOrRejectReqMoney.getCancelRequest() == false)
                            &&  (acceptOrRejectReqMoney.getRequestMoneyStatus()  == true)){ 
                        trxnJournal.updateTrxnStatusByRequestId(cron, "COMPLETED");
                    }else{ 
                        trxnJournal.updateTrxnStatusByRequestId(cron, "DECLINED");
                    }
             }
             else{   trxnJournal.trxnStatusCode = "99";  } 
        }catch(Exception ex){
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+acceptOrRejectReqMoney.requestReference); 
            logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }     
       dbPool.closePoolConnection(IdentityKey); 
       
      //  responseJson.put("customerReference", trxnJournal.sourceCustomerRef);
        responseJson.put("trxnReference",  acceptOrRejectReqMoney.trxnReference);
       responseJson.put("requestReference", acceptOrRejectReqMoney.requestReference);
           
      return  responseJson;
    }
     
     
     
     
   
     
   public  JSONObject  purchaseAirtime(String  inTrxnType,  AirtimePurchase   inAirtimePurchase){
        
      inAirtimePurchase.setTrxnReference((new StringBuilder("FORGE-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString()); 
      
      inAirtimePurchase.requestReference  = (new StringBuilder("REQUEST-DATASUBSCRIPTION-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString();
        
        TransactionJournal   trxnJournal =  new  TransactionJournal(inTrxnType, inAirtimePurchase);   
         
        String  IdentityKey =  String.valueOf(RandomStringUtil.generateSecureRandomNum());
        Connection cron  = dbPool.getPoolConnection(IdentityKey);
       
        trxnJournal.createTrxnJournal(cron);
           
        logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Airtime Payment from Pouchii with reference - "+inAirtimePurchase.requestReference);
        JSONObject  responseJson =  postRequest(TrxnServiceDirectory.AIRTIME_PAYMENT_URL,  inAirtimePurchase.convertToJSON());

        try{
             int   responseCode  =  responseJson.getInt("responseCode");
             logger.log(Level.INFO, LocalDateTime.now()+" <---- Airtime Payment Request from Pouchii with reference - "+inAirtimePurchase.requestReference+" responds with status = "+responseCode);
         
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
        
      inDataSubscribeReq.setTrxnReference((new StringBuilder("FORGE-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString()); 
      
      inDataSubscribeReq.requestReference  = (new StringBuilder("REQUEST-DATASUBSCRIPTION-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString();
        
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
        
      inElectricPaymentReq.setTrxnReference((new StringBuilder("FORGE-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString()); 
      
      inElectricPaymentReq.requestReference  = (new StringBuilder("REQUEST-BUYPOWER-"))
                                         .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString();
        
        TransactionJournal   trxnJournal =  new  TransactionJournal(inTrxnType, inElectricPaymentReq);   
         
        String  IdentityKey =  String.valueOf(RandomStringUtil.generateSecureRandomNum());
        Connection cron  = dbPool.getPoolConnection(IdentityKey);
       
        trxnJournal.createTrxnJournal(cron);
           
        logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Electricity Purchase from Pouchii with reference - "+inElectricPaymentReq.requestReference);
        JSONObject  responseJson =  postRequest(TrxnServiceDirectory.ELECTRICITY_PAYMENT_URL,  inElectricPaymentReq.convertToJSON());

        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Electricity Purchase Request from Pouchii with reference - "+inElectricPaymentReq.requestReference+" responds with status = "+responseCode);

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
        
      inCableTVPaymentReq.setTrxnReference((new StringBuilder("FORGE-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString()); 
      
       inCableTVPaymentReq.requestReference  = (new StringBuilder("REQUEST-CABLETVSUBSCRIBE-"))
                                           .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
        TransactionJournal   trxnJournal =  new  TransactionJournal(inTrxnType, inCableTVPaymentReq);   
         
        String  IdentityKey =  String.valueOf(RandomStringUtil.generateSecureRandomNum());
        Connection cron  = dbPool.getPoolConnection(IdentityKey);
       
        trxnJournal.createTrxnJournal(cron);
           
         logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting CableTV Payment from Pouchii with reference - "+inCableTVPaymentReq.requestReference);
        JSONObject  responseJson =  postRequest(TrxnServiceDirectory.CABLETV_SUBSCRIPTION_URL,  inCableTVPaymentReq.convertToJSON());

        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- CableTV Payment Request from Pouchii with reference - "+inCableTVPaymentReq.requestReference+" responds with status = "+responseCode);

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
   
   
   
   
   
   public  JSONObject   billsPayment(String  inTrxnType,  CableTVPaymentRequest   inCableTVPaymentReq){
        
      inCableTVPaymentReq.setTrxnReference((new StringBuilder("FORGE-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString()); 
      
      inCableTVPaymentReq.requestReference  = (new StringBuilder("REQUEST-BILLPAY-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString();
        
        TransactionJournal   trxnJournal =  new  TransactionJournal(inTrxnType, inCableTVPaymentReq);   
         
        String  IdentityKey =  String.valueOf(RandomStringUtil.generateSecureRandomNum());
        Connection cron  = dbPool.getPoolConnection(IdentityKey);
       
        trxnJournal.createTrxnJournal(cron);
           
        logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Bills Payment from Pouchii with reference - "+inCableTVPaymentReq.requestReference);
        JSONObject  responseJson =  postRequest(TrxnServiceDirectory.BILLS_PAYMENT_URL,  inCableTVPaymentReq.convertToJSON());

        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Bills Payment Request from Pouchii with reference - "+inCableTVPaymentReq.requestReference+" responds with status = "+responseCode);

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
   
   
   
   
   
   
   public  JSONObject   validatePayment(ValidatePaymentRequest   inValidatePaymentReq){
        
      inValidatePaymentReq.requestReference  = (new StringBuilder("REQUEST-VALIDATEPAY-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
         
      logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Payment Validation from Pouchii with reference - "+inValidatePaymentReq.requestReference);
        JSONObject  responseJson =  postRequest(TrxnServiceDirectory.VALIDATE_PAYMENT_INSTR_URL,  inValidatePaymentReq.convertToJSON());
 
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Payment Validation Request from Pouchii with reference - "+inValidatePaymentReq.requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+inValidatePaymentReq.requestReference); 
            logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }
       responseJson.put("requestReference", inValidatePaymentReq.requestReference); 
           
      return  responseJson;
    }
   
   
   
   
  public  JSONObject   sameOwnerWalletTransfer(String  inTrxnType,  SameOwnerWalletTransferReq   inSameOwnerWalletTransferReq){
        
       inSameOwnerWalletTransferReq.trxnReference  = (new StringBuilder("FORGE-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString();
       
       inSameOwnerWalletTransferReq.requestReference  = (new StringBuilder("REQUEST-OWNERINTERWALLETTRXN-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
        TransactionJournal   trxnJournal =  new  TransactionJournal(inTrxnType, inSameOwnerWalletTransferReq);   
         
        String  IdentityKey =  String.valueOf(RandomStringUtil.generateSecureRandomNum());
        Connection cron  = dbPool.getPoolConnection(IdentityKey);
       
        trxnJournal.createTrxnJournal(cron);
           
        logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Same Owner Wallet Transfer from Pouchii with reference - "+inSameOwnerWalletTransferReq.requestReference);
        JSONObject  responseJson =  postRequest(TrxnServiceDirectory.SAME_WALLET_OWNER_TRANSFER_URL,  inSameOwnerWalletTransferReq.convertToJSON());

        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Same Owner Wallet Transfer Request from Pouchii with reference - "+inSameOwnerWalletTransferReq.requestReference+" responds with status = "+responseCode);

             trxnJournal.processorResponseCode =   String.valueOf(responseCode);
             trxnJournal.processorTrxnStatus =  responseJson.getString("responseMessage");             
             trxnJournal.updateTrxnStatus(cron);
        }catch(Exception ex){
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+inSameOwnerWalletTransferReq.requestReference); 
            logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }
             
       dbPool.closePoolConnection(IdentityKey); 
       
      // responseJson.put("customerReference", trxnJournal.sourceCustomerRef);
       responseJson.put("trxnReference", inSameOwnerWalletTransferReq.trxnReference); 
       responseJson.put("requestReference", inSameOwnerWalletTransferReq.requestReference); 
           
      return  responseJson;
    }
            
            
   
   
   public  JSONObject   trxnVerification(String   inTrxnReference){
        
      String reqReference  = (new StringBuilder("REQUEST-TRXNVERIFY-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
         
      logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Transaction Verification from Pouchii with reference - "+reqReference);
       JSONObject  responseJson =  getRequest(TrxnServiceDirectory.TRXN_VERIFICATION_URL.replace("{trxn-ref}", inTrxnReference));
       
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
             logger.log(Level.INFO, LocalDateTime.now()+" <---- Transaction Verification Request from Pouchii with reference - "+reqReference+" responds with status = "+responseCode);
        }catch(Exception ex){
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+reqReference); 
            logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }
     //  responseJson.put("customerReference", trxnJournal.sourceCustomerRef);
       responseJson.put("requestReference", reqReference);
       responseJson.put("trxnReference", inTrxnReference);
           
      return  responseJson;
    }
   
   
   
   
   
   public  JSONObject   trxnDetails(String  inTrxnReference){
         
        String reqReference  = (new StringBuilder("REQUEST-TRXNDETAILS-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
         
         logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Transaction Details from Pouchii with reference - "+reqReference);
        JSONObject  responseJson = getRequest(TrxnServiceDirectory.TRXN_DETAILS_URL.replace("{trxn-ref}", inTrxnReference));
   
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Transaction Details Request from Pouchii with reference - "+reqReference+" responds with status = "+responseCode);
        }catch(Exception ex){
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+reqReference); 
            logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }
       responseJson.put("requestReference", reqReference);
       responseJson.put("trxnReference", inTrxnReference);
           
      return  responseJson;
    }
   
   
   
   public  JSONObject   trxnAuthourization(String  inTrxnType,  TrxnAuthourization    inTrxnAuthourization){
               
      String  trxnReference = (new StringBuilder("FORGE-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
      
      inTrxnAuthourization.requestReference  = (new StringBuilder("REQUEST-AUTHOURIZETRXN-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
      
        logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Transaction Authourization from Pouchii with reference - "+inTrxnAuthourization.requestReference);
        JSONObject  responseJson =  postRequest(TrxnServiceDirectory.TRXN_AUTHOURIZATION_URL,  inTrxnAuthourization.convertToJSON());
   
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Transaction Authourization Request from Pouchii with reference - "+inTrxnAuthourization.requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+inTrxnAuthourization.requestReference); 
            logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }
       responseJson.put("customerReference", inTrxnAuthourization.customerReference);
       responseJson.put("trxnReference", trxnReference);
       responseJson.put("requestReference", inTrxnAuthourization.requestReference);
           
      return  responseJson;
    }
   
   
   
   
   
   public  JSONObject   trxnHistory(String  inTrxnType,  MyTrxnHistoryRequest   inMyTrxnHistoryRequest){
        
      inMyTrxnHistoryRequest.requestReference  = (new StringBuilder("REQUEST-TRXNHHISTORY-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
         
      logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Transaction History from Pouchii with reference - "+inMyTrxnHistoryRequest.requestReference);
        JSONObject  responseJson =  postRequest(TrxnServiceDirectory.TRXN_HISTORY_URL,  inMyTrxnHistoryRequest.convertToJSON());
   
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Transaction History Request from Pouchii with reference - "+inMyTrxnHistoryRequest.requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+inMyTrxnHistoryRequest.requestReference); 
            logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }
       responseJson.put("customerReference", inMyTrxnHistoryRequest.customerReference);
       responseJson.put("trxnReference", inMyTrxnHistoryRequest.requestReference);
       responseJson.put("requestReference", inMyTrxnHistoryRequest.requestReference);
           
      return  responseJson;
    }
   
   
           
   public  JSONObject   trxnHistoryDownload(String  inTrxnType,  TrxnHistoryDownloadRequest   inTrxnHistoryDownloadReq){
        
        String  requestReference  = (new StringBuilder("REQUEST-DOWNLOADTRXNHISTORY-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
         
        logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Transaction History Download from Pouchii with reference - "+inTrxnHistoryDownloadReq.requestReference);
        JSONObject  responseJson =  postRequest(TrxnServiceDirectory.TRXN_HISTORY_DOWNLOAD_URL,  inTrxnHistoryDownloadReq.convertToJSON());
   
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Transaction History Download Request from Pouchii with reference - "+inTrxnHistoryDownloadReq.requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+inTrxnHistoryDownloadReq.requestReference); 
            logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }
      // responseJson.put("customerReference", inTrxnHistoryDownloadReq.customerReference);
       responseJson.put("requestReference",  requestReference);
           
      return  responseJson;
    }
   
   
   
   public  JSONObject   getTellerTrxnHistoryWithBal(String  inTellerId){
        
      String  requestReference  = (new StringBuilder("REQUEST-TELLERTRXNHISTPLUSBAL-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
       
      logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Teller Transaction History With Wallet Balance from Pouchii with reference - "+requestReference);
      JSONObject  responseJson =  getRequest(TrxnServiceDirectory.TELLER_TRXN_HISTORY_WITH_WALLET_BAL_URL.replace("{teller-id}", inTellerId));
    
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Teller Transaction History With Wallet Balance Request from Pouchii with reference - "+requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+requestReference); 
            logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }
       responseJson.put("requestReference",  requestReference);
           
      return  responseJson;
    }
   
   
   
   public  JSONObject   getTellerTrxnHistory(TellerTrxnHistoryRequest   inTellerTrxnHistoryReq,  String  inTellerId){
        
      String  requestReference  = (new StringBuilder("REQUEST-TELLERTRXNHISTORY-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
         
      logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Teller Transaction History Download from Pouchii with reference - "+inTellerTrxnHistoryReq.requestReference);
        JSONObject  responseJson =  postRequest(TrxnServiceDirectory.TELLER_TRXN_HISTORY_URL.replace("{teller-id}", inTellerId),  
                                                                                                  inTellerTrxnHistoryReq.convertToJSON());
          
        try{                                                                                           
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Teller Transaction History Download Request from Pouchii with reference - "+inTellerTrxnHistoryReq.requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+requestReference); 
            logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }
       responseJson.put("requestReference",  requestReference);
           
      return  responseJson;
    }
   
   
   
      public  JSONObject   resolveRuntimeParameters(RuntimeParameterReq   inRuntimeParameterReq){
        
      String  requestReference  = (new StringBuilder("REQUEST-RUNTIMEPARAMETERS-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
       logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Runtime Parameters Resolution from Pouchii with reference - "+requestReference);
        JSONObject  responseJson =  postRequest(TrxnServiceDirectory.RUNTIME_PARAMETER_REQ_URL,  
                                                                              inRuntimeParameterReq.convertToJSON());
        try{                             
             int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Runtime Parameters Resolution Request from Pouchii with reference - "+requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+requestReference); 
            logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }
        responseJson.put("requestReference",  requestReference);
           
      return  responseJson;
    }
      
      
      
   
      public  JSONObject   disbursePayment(String inTrxnType,  DisbursePaymentReq   inDisbursePaymentReq){
        
      inDisbursePaymentReq.requestReference  = (new StringBuilder("REQUEST-DISBURSEPAYMENT-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
      
      inDisbursePaymentReq.transactionReference  = (new StringBuilder("FORGE-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
          
        TransactionJournal   trxnJournal =  new  TransactionJournal(inTrxnType,  inDisbursePaymentReq);   
        
        String  IdentityKey =  String.valueOf(RandomStringUtil.generateSecureRandomNum());
        Connection cron  = dbPool.getPoolConnection(IdentityKey);
       
        trxnJournal.createTrxnJournal(cron);
         
        logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Payment Disbursement from Pouchii with reference - "+inDisbursePaymentReq.requestReference);
        JSONObject  responseJson =  postRequest(TrxnServiceDirectory.DISBURSE_PAYMENT_URL,  inDisbursePaymentReq.convertToJSON());

        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Payment Disbursement Request from Pouchii with reference - "+inDisbursePaymentReq.requestReference+" responds with status = "+responseCode);

             trxnJournal.processorResponseCode =   String.valueOf(responseCode);
             trxnJournal.processorTrxnStatus =  responseJson.getString("responseMessage");
             
             if(responseCode == 200){  trxnJournal.trxnStatusCode = "00";  }
             else{   trxnJournal.trxnStatusCode = "99";  }
               
             trxnJournal.updateTrxnStatus(cron); 
        }catch(Exception ex){
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+inDisbursePaymentReq.requestReference); 
            logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }    
       dbPool.closePoolConnection(IdentityKey); 
    
       responseJson.put("transactionReference",  inDisbursePaymentReq.transactionReference);
       responseJson.put("requestReference",  inDisbursePaymentReq.requestReference);
           
      return  responseJson;
    }
      
      
     
   public  JSONObject   getMyRequestMoneyNotifctns(){
        
      String  requestReference  = (new StringBuilder("REQUEST-REQUESTMONEYNOTIFICNS-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
         
       logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting (Request Money) Notifications from Pouchii with reference - "+requestReference);
        JSONObject  responseJson =  getRequest(TrxnServiceDirectory.REQUEST_MONEY_NOTIFCTN);
   
        try{
           int   responseCode  =  responseJson.getInt("responseCode");
          logger.log(Level.INFO, LocalDateTime.now()+" <---- Get (Request Money) Notifications Request from Pouchii with reference - "+requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+requestReference); 
            logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        } 
       responseJson.put("requestReference", requestReference); 
           
      return  responseJson;
    }
   
   
   
   
   public  JSONObject   getMyRequestMoneyNotifctnsByCustRef(String  inCustomerReference){
        
      String requestReference  = (new StringBuilder("REQUEST-REQUESTMONEYNOTIFICNSBYCUSTREF-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
         
        logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Money Notification Requests by Cust ref from Pouchii with reference - "+requestReference);
        JSONObject  responseJson =  getRequest(TrxnServiceDirectory.REQUEST_MONEY_NOTIFY_BY_CUST_REF_URL.replace("{customer-ref}", inCustomerReference));
        
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Get (Request Money) Notifications By Cust Ref Request from Pouchii with reference - "+requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+requestReference); 
            logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        } 
       responseJson.put("customerReference", inCustomerReference);
       responseJson.put("requestReference", requestReference);
           
      return  responseJson;
    }
   
   
   
   
   
   public  JSONObject   getLoanTrxnDetails(String  inTrxnReference){
        
      String requestReference  = (new StringBuilder("REQUEST-LOANTRXNDETAIL-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
         
       logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Loan Trxn Details from Pouchii with reference - "+requestReference);
        JSONObject  responseJson =  getRequest(String.format(TrxnServiceDirectory.LOAN_TRXN_DETAIL_URL, inTrxnReference));
   
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Loan Trxn Details Request from Pouchii with reference - "+requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+requestReference); 
            logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        } 
     //  responseJson.put("customerReference", inCustomerReference);
       responseJson.put("transactionReference", inTrxnReference);
       responseJson.put("requestReference", requestReference);
           
      return  responseJson;
    }
   
   
   
   
    public  JSONObject   getUserTrxnFlowReport(UserTrxnFlowReportReq   inUserTrxnFlowReportReq){
        
      String requestReference  = (new StringBuilder("REQUEST-USERTRXNFLOWGRAPH-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
         
       logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting User Trxn Flow Report from Pouchii with reference - "+requestReference);
        JSONObject  responseJson =  postRequest(TrxnServiceDirectory.TRXN_FLOW_REPORT_URL,  inUserTrxnFlowReportReq.convertToJSON());
   
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
           logger.log(Level.INFO, LocalDateTime.now()+" <---- User Trxn Flow Report Request from Pouchii with reference - "+requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+requestReference); 
            logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        } 
     //  responseJson.put("customerReference", inCustomerReference); 
       responseJson.put("requestReference", requestReference);
           
      return  responseJson;
    }
    
    
    
    
    public  JSONObject   getTrxnUserGraphReport(TrxnUserGraphReportReq    inTrxnUserGraphReportReq){
        
      String requestReference  = (new StringBuilder("REQUEST-TRXNUSERGRAPHREPORT-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
         
       logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Trxn User Graph Report from Pouchii with reference - "+requestReference);
        JSONObject  responseJson =  postRequest(TrxnServiceDirectory.TRXN_USER_GRAPH_REPORT_URL, inTrxnUserGraphReportReq.convertToJSON());
    
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Trxn User Graph Report Request from Pouchii with reference - "+requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+requestReference); 
            logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        } 
       responseJson.put("requestReference", requestReference);
           
      return  responseJson;
    }
    
    
    
    
    public  JSONObject   getUserTrxnFlowGraphReport(TrxnUserGraphReportReq    inTrxnUserGraphReportReq){
        
      String requestReference  = (new StringBuilder("REQUEST-TRXNUSERFLOWGRAPHREPORT-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
         
       logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting User Trxn Flow Graph Report from Pouchii with reference - "+requestReference);
        JSONObject  responseJson =  postRequest(TrxnServiceDirectory.TRXN_FLOW_GRAPH_REPORT_URL,  inTrxnUserGraphReportReq.convertToJSON());
    
        try{
           int   responseCode  =  responseJson.getInt("responseCode");
           logger.log(Level.INFO, LocalDateTime.now()+" <---- User Trxn Flow Graph Report Request from Pouchii with reference - "+requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+requestReference); 
            logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        } 
       responseJson.put("requestReference", requestReference);
           
      return  responseJson;
    }
    
    
    
    
    public  JSONObject   getSuperAgentTellerTrxnStats(SuperAgentTellerTrxnReq   inSuperAgentTellerTrxnReq){
        
      String requestReference  = (new StringBuilder("REQUEST-SUPERAGENTTELLERTRXN-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
         
       logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Super AGent Teller Trxns from Pouchii with reference - "+requestReference);
        JSONObject  responseJson =  postRequest(TrxnServiceDirectory.SUPER_AGENT_TELLER_TRXN_STATS_URL, inSuperAgentTellerTrxnReq.convertToJSON());
    
        try{
           int   responseCode  =  responseJson.getInt("responseCode");
           logger.log(Level.INFO, LocalDateTime.now()+" <---- Super AGent Teller Trxns Request from Pouchii with reference - "+requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+requestReference); 
            logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        } 
       responseJson.put("requestReference", requestReference);
           
      return  responseJson;
    }
    
   
   
   
   
   
}

