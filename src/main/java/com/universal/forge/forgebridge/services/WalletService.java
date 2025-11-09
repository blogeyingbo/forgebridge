/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.universal.forge.forgebridge.services;

import ch.qos.logback.core.util.StringUtil;
import com.universal.forge.forgebridge.directories.WalletServiceDirectory;
import com.universal.forge.forgebridge.pojo.CustomerWallet;
import com.universal.forge.forgebridge.pojo.KycUpgrade;  
import com.universal.forge.forgebridge.pojo.MerchantWallet;
import com.universal.forge.forgebridge.utils.CustomPool;
import com.universal.forge.forgebridge.utils.PGDataSource;
import com.universal.forge.forgebridge.utils.RandomStringUtil;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.BalanceEnquiryByCustReference;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.BalanceEnquiryRequest;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.CreateMerchCustomerWallet;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.DeleteWalletBeneficiary;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.DynamicKYCLevel3Upgrade;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.GenerateWalletQRCode;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.GenericWalletBalanceReq;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.MerchantDisbursementReq;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.UpgradeToKYCLevel2;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.UpgradeToKYCLevel3;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.WalletStatementReq;
import com.universal.paycard.solution.coop.pouchii.merchant.out.requests.AddWalletToAppAndPartnerReq;
import com.universal.paycard.solution.coop.pouchii.merchant.out.requests.ApproveOrRejectKycUpgradeReq;
import com.universal.paycard.solution.coop.pouchii.merchant.out.requests.CreateNewMerchantWallet;
import com.universal.paycard.solution.coop.pouchii.merchant.out.requests.CreateSchemeOpWalletReq;
import com.universal.paycard.solution.coop.pouchii.merchant.out.requests.CreateSchemeProviderReq;
import com.universal.paycard.solution.coop.pouchii.merchant.out.requests.CreateSchemeRequest;
import com.universal.paycard.solution.coop.pouchii.merchant.out.requests.CreateSchemelessOpWalletReq;
import com.universal.paycard.solution.coop.pouchii.merchant.out.requests.CreateWalletRequest;
import com.universal.paycard.solution.coop.pouchii.merchant.out.requests.InitializePartnerWalletReq;
import com.universal.paycard.solution.coop.pouchii.merchant.out.requests.PartnerOperationalWalletReq;
import com.universal.paycard.solution.coop.pouchii.merchant.out.requests.FetchMerchantWalletInfoReq;
import com.universal.paycard.solution.coop.pouchii.service.base.AuthToken;
import com.universal.paycard.solution.coop.pouchii.service.base.NativeGenericCaller;
import java.sql.Connection;
import java.time.LocalDateTime;
import java.util.logging.Level;
import org.json.JSONObject;
import org.springframework.stereotype.Service;
import  java.util.logging.Logger;


//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;



/**
 *
 * @author bolaj
 */
@Service("walletService")
public class WalletService  extends  NativeGenericCaller  {
    
    private  static    CustomPool     dbPool  =    CustomPool.getInstance();   
    private  static    AuthToken     authToken  =    AuthToken.getInstance();
   // private  static    PGDataSource    pgDataSource   =  PGDataSource.getInstance("forgebridge");
    
     private static final Logger  logger = Logger.getLogger(WalletService.class.getName());    
  //  private static final Logger logger = LoggerFactory.getLogger(WalletService.class);
     
     private  static    PGDataSource    pgDataSource   =  PGDataSource.getInstance();
    
    
    
    
    public  JSONObject  createCustomerWallet(String   inCustomerRef,  String  inWalletName){
        
       String  reqReference =  (new StringBuilder("REQUEST-NEWCUSTWALLET-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
      
        logger.info("Getting customer details from FOrge User Service using customerReference");
        JSONObject  respJson =  getRequest(String.format("%s%s%s", WalletServiceDirectory.FORGE_USER_PROFILE, "/" ,inCustomerRef));
        
        CreateMerchCustomerWallet   custWallet =  new  CreateMerchCustomerWallet(inWalletName, respJson);   
        
         logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting  New Customer Wallet Creation from Pouchii with reference - "+reqReference);
        JSONObject  responseJson =  postRequest(WalletServiceDirectory.CREATE_CUST_WALLET_URL,  custWallet.convertToJSON());
         
        String  IdentityKey =  String.valueOf(RandomStringUtil.generateSecureRandomNum());
        Connection cron  = dbPool.getPoolConnection(IdentityKey); 
       
            try{
                int   responseCode  =  responseJson.getInt("responseCode");
                logger.log(Level.INFO, LocalDateTime.now()+" <---- New Customer Wallet Creation Request from Pouchii with reference - "+reqReference+" responds with status = "+responseCode);
            }catch(Exception ex){
                logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+reqReference); 
                logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
            }
        
        CustomerWallet   customerWallet =  new   CustomerWallet(custWallet);
          
        logger.info(LocalDateTime.now()+":: Persisting customer wallet details in Database");
        customerWallet.createCustomerWallet(cron);
        
         
       dbPool.closePoolConnection(IdentityKey); 
       
       responseJson.put("customerReference", inCustomerRef);
       responseJson.put("requestReference", reqReference);
           
      return  responseJson;
    }
    
    
    
    
    public  JSONObject  createMerchantWallet(CreateNewMerchantWallet    inCreateNewMerchantWallet){
        
       String  reqReference =  (new StringBuilder("REQUEST-NEWMERCHANTWALLET-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
        logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting New Merchant Wallet Creation from Pouchii with reference - "+reqReference);
        JSONObject  responseJson =  postRequest(WalletServiceDirectory.CREATE_MERCHANT_WALLET_URL,  inCreateNewMerchantWallet.convertToJSON());
         
        String  IdentityKey =  String.valueOf(RandomStringUtil.generateSecureRandomNum());
        Connection cron  = dbPool.getPoolConnection(IdentityKey);
       
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- New Merchant Wallet Creation Request from Pouchii with reference - "+reqReference+" responds with status = "+responseCode);
        }catch(Exception ex){
           logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+reqReference); 
           logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }
        MerchantWallet   merchantWallet =  new   MerchantWallet(inCreateNewMerchantWallet);
          
         merchantWallet.createMerchantWallet(cron);
         
         
       dbPool.closePoolConnection(IdentityKey); 
        
       responseJson.put("requestReference", reqReference);
           
      return  responseJson;
    }
    
    
    
    
    
    public  JSONObject  getBankList(){
        
        String  reqReference =  (new StringBuilder("REQUEST-BANKLIST-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
         
          logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting  List of Banks from Pouchii with reference - "+reqReference);
           JSONObject  responseJson =  getRequest(WalletServiceDirectory.BANK_LIST_URL);
           
           try{
               int   responseCode  =  responseJson.getInt("responseCode");
               logger.log(Level.INFO, LocalDateTime.now()+" <---- Bank List Request from Pouchii with reference - "+reqReference+" responds with status = "+responseCode);
            }catch(Exception ex){
                logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+reqReference); 
                logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
            }
 
             responseJson.put("requestReference", reqReference); 
               
      return  responseJson;
    }
    
    
    
    public  JSONObject  getWalletKycList(){
        
        String  reqReference =  (new StringBuilder("REQUEST-KYCLIST-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
         
        logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting KYC List from Pouchii with reference - "+reqReference);
           JSONObject  responseJson =  getRequest(WalletServiceDirectory.WALLET_KYC_URL);

       try{
           int   responseCode  =  responseJson.getInt("responseCode");
           logger.log(Level.INFO, LocalDateTime.now()+" <---- KYC List Request from Pouchii with reference - "+reqReference+" responds with status = "+responseCode);
        }catch(Exception ex){
           logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+reqReference); 
           logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }
            responseJson.put("requestReference", reqReference);
               
      return  responseJson;
    }
    
    
    
    
    
    public  JSONObject   getWalletBalances(BalanceEnquiryByCustReference  balByCustRef){
        
       String  reqReference =  (new StringBuilder("REQUEST-CUSTWALLETBALANCES-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
        logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting  Customer Wallet Balances from Pouchii with reference - "+reqReference);
        JSONObject  responseJson =  postRequest(WalletServiceDirectory.BALANCE_BY_CUST_REF_URL.replace("{customer-ref}",
                                                    balByCustRef.customerReference.trim()),   balByCustRef.convertToJSON());
        
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
           logger.log(Level.INFO, LocalDateTime.now()+" <---- Customer Wallet Balances Request from Pouchii with reference - "+reqReference+" responds with status = "+responseCode);
        }catch(Exception ex){
                logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+reqReference); 
                logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }
       responseJson.put("customerReference", balByCustRef.customerReference.trim());
       responseJson.put("requestReference", reqReference);
           
      return  responseJson;
    }
    
    
     
    
    
    public  JSONObject   getAccountName(String  inWAccountNo,  String   inBankCode){
        
       String  reqReference =  (new StringBuilder("REQUEST-VERIFYACCOUNTNAME-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
        logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting  Account Name Verification from Pouchii with reference - "+reqReference);
        JSONObject  responseJson =  getRequest(String.format("%s%s%s%s%s",  WalletServiceDirectory.ACCOUNT_NAME_ENQUIRY_URL,
                                                              "/",inWAccountNo,"/", inBankCode));
          
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Account Name Verification Request from Pouchii with reference - "+reqReference+" responds with status = "+responseCode);
        }catch(Exception ex){
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+reqReference); 
            logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }
       //responseJson.put("customerReference", inCustomerRef);
       responseJson.put("requestReference", reqReference);
           
      return  responseJson;
    }
    
    
    
    
     public  JSONObject   getMyWalletBeneficiaries(){
         
       String  reqReference =  (new StringBuilder("REQUEST-MYWALLETBENEFICIARY-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
       
         logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting  Merchant Wallet Beneficiaries from Pouchii with reference - "+reqReference);
        JSONObject  responseJson =  getRequest(WalletServiceDirectory.MY_WALLET_BENEFICIARY_URL);
        
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Merchant Wallet Beneficiaries Request from Pouchii with reference - "+reqReference+" responds with status = "+responseCode);
        }catch(Exception ex){
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+reqReference); 
            logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }
           
       responseJson.put("requestReference", reqReference);
           
      return  responseJson;
    }
     
     
    
    
    public  JSONObject   getWalletBeneficiaries(String   inCustomerRef){
         
       String  reqReference =  (new StringBuilder("REQUEST-WALLETBENEFICIARY-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
        logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Customer Wallet Beneficiaries from Pouchii with reference - "+reqReference);
        JSONObject  responseJson =  getRequest(  
                                           WalletServiceDirectory.WALLET_BENEFICIARY_URL.replace("{customer-ref}", inCustomerRef.trim()));
        
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Customer Wallet Beneficiaries Request from Pouchii with reference - "+reqReference+" responds with status = "+responseCode);
        }catch(Exception ex){
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+reqReference); 
            logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }
      responseJson.put("customerReference", inCustomerRef);
       responseJson.put("requestReference", reqReference);
           
      return  responseJson;
    }
    
    
    
    
    
    public  JSONObject  upgradeToKYC2(UpgradeToKYCLevel2   inUpgradeToKYCLevel2){
        
      inUpgradeToKYCLevel2.requestReference = (new StringBuilder("REQUEST-KYC2UPGRADE-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
        KycUpgrade   kycUpgrade =  new  KycUpgrade(3, inUpgradeToKYCLevel2);     
         
        String  IdentityKey =  String.valueOf(RandomStringUtil.generateSecureRandomNum());
        Connection cron  = dbPool.getPoolConnection(IdentityKey);
       
        kycUpgrade.createKycUpgrade(cron);
           
        logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting  KYC 2 Upgrade from Pouchii with reference - "+inUpgradeToKYCLevel2.requestReference);
        JSONObject  responseJson =  postRequest(WalletServiceDirectory.UPGRADE_KYCL2_URL,  inUpgradeToKYCLevel2.convertToJSON());

            try{
                int   responseCode  =  responseJson.getInt("responseCode");
              logger.log(Level.INFO, LocalDateTime.now()+" <---- KYC 2 Upgrade Request from Pouchii with reference - "+inUpgradeToKYCLevel2.customerReference+" responds with status = "+responseCode);
              kycUpgrade.processorResponseCode =   String.valueOf(responseCode);
              kycUpgrade.processorUpgradeStatus =  responseJson.getString("responseMessage");
            }catch(Exception ex){
                logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+inUpgradeToKYCLevel2.requestReference); 
                logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
            }
            
             
             kycUpgrade.updateUpgradeStatus(cron); 
             
       dbPool.closePoolConnection(IdentityKey); 
       
       responseJson.put("customerReference", inUpgradeToKYCLevel2.customerReference);
       responseJson.put("requestReference", inUpgradeToKYCLevel2.requestReference);
           
      return  responseJson;
    }
    
    
    
    
    public  JSONObject  upgradeToKYC3(UpgradeToKYCLevel3   inUpgradeToKYCLevel3){
        
      inUpgradeToKYCLevel3.requestReference = (new StringBuilder("REQUEST-KYC3UPGRADE-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
        KycUpgrade   kycUpgrade =  new  KycUpgrade(3, inUpgradeToKYCLevel3);    
         
        String  IdentityKey =  String.valueOf(RandomStringUtil.generateSecureRandomNum());
        Connection cron  = dbPool.getPoolConnection(IdentityKey);
       
        kycUpgrade.createKycUpgrade(cron);
           
        logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting  KYC 3 Upgrade from Pouchii with reference - "+inUpgradeToKYCLevel3.requestReference);
        JSONObject  responseJson =  postRequest(WalletServiceDirectory.UPGRADE_KYCL3_URL,  inUpgradeToKYCLevel3.convertToJSON());
        
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- KYC 3 Upgrade Request from Pouchii with reference - "+inUpgradeToKYCLevel3.requestReference+" responds with status = "+responseCode);
            kycUpgrade.processorResponseCode =   String.valueOf(responseCode);
              kycUpgrade.processorUpgradeStatus =  responseJson.getString("responseMessage");
        }catch(Exception ex){
               logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+inUpgradeToKYCLevel3.requestReference); 
               logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        } 
              
             kycUpgrade.updateUpgradeStatus(cron); 
             
       dbPool.closePoolConnection(IdentityKey); 
       
       responseJson.put("customerReference", inUpgradeToKYCLevel3.customerReference);
       responseJson.put("requestReference", inUpgradeToKYCLevel3.requestReference);
           
      return  responseJson;
    }
    
    
    
    public  JSONObject  dynamicKYC3Upgrade(DynamicKYCLevel3Upgrade   inDynamicKYC3Upgrade){
        
      inDynamicKYC3Upgrade.requestReference = (new StringBuilder("REQUEST-DYNAMICKYC3UPGRADE-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
        KycUpgrade   kycUpgrade =  new  KycUpgrade(3, inDynamicKYC3Upgrade);   
         
        String  IdentityKey =  String.valueOf(RandomStringUtil.generateSecureRandomNum());
        Connection cron  = dbPool.getPoolConnection(IdentityKey);
       
        kycUpgrade.createKycUpgrade(cron);
           
        logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Dynamic KYC 3 Upgrade from Pouchii with reference - "+inDynamicKYC3Upgrade.requestReference);
        JSONObject  responseJson =  postRequest(WalletServiceDirectory.DYNAMIC_KYCL3_URL,  inDynamicKYC3Upgrade.convertToJSON());
        
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Dynamic KYC 3 Upgrade Request from Pouchii with reference - "+inDynamicKYC3Upgrade.requestReference+" responds with status = "+responseCode);
            kycUpgrade.processorResponseCode =   String.valueOf(responseCode);
            kycUpgrade.processorUpgradeStatus =  responseJson.getString("responseMessage");
        }catch(Exception ex){
               logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+inDynamicKYC3Upgrade.requestReference); 
               logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        } 
              
             
             kycUpgrade.updateUpgradeStatus(cron);   
             
       dbPool.closePoolConnection(IdentityKey); 
       
       responseJson.put("customerReference", inDynamicKYC3Upgrade.customerReference);
       responseJson.put("requestReference", inDynamicKYC3Upgrade.requestReference);
           
      return  responseJson;
    }
    
    
    
    
    
    public  JSONObject  getWalletBalance(BalanceEnquiryRequest    inBalanceEnquiryRequest){
        
      String requestReference = (new StringBuilder("REQUEST-WALLETBALANCE-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
         
      logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Wallet Balance from Pouchii with reference - "+requestReference);
        JSONObject  responseJson =  postRequest(WalletServiceDirectory.CUSTOMERS_WALLET_URL,  inBalanceEnquiryRequest.convertToJSON());
 
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
           logger.log(Level.INFO, LocalDateTime.now()+" <---- Wallet Balance Request from Pouchii with reference - "+requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
               logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+requestReference); 
               logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        } 
     //  responseJson.put("customerReference", inBalanceEnquiryRequest.customerReference);
       responseJson.put("requestReference",  requestReference);
           
      return  responseJson;
    }
    
    
    
    
    public  JSONObject    generateWalletQRCode(GenerateWalletQRCode   inGenerateWalletQRCode){
        
      inGenerateWalletQRCode.requestReference = (new StringBuilder("REQUEST-GENERATEWALLETQRCODE-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
         
      logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Wallet QR Code Generation from Pouchii with reference - "+inGenerateWalletQRCode.requestReference);
        JSONObject  responseJson =  postRequest(WalletServiceDirectory.GENERATEWALLET_QRCODE_URL,  inGenerateWalletQRCode.convertToJSON());
        
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Generate QR Code Request from Pouchii with reference - "+inGenerateWalletQRCode.requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
               logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+inGenerateWalletQRCode.requestReference); 
               logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        } 
       responseJson.put("customerReference", inGenerateWalletQRCode.customerReference);
       responseJson.put("requestReference", inGenerateWalletQRCode.requestReference);
           
      return  responseJson;
    }
    
    
    
    
    
    
    public  JSONObject   getWalletQRCOde(String   inWalletNumber){
         
       String  reqReference =  (new StringBuilder("REQUEST-WALLETQRCODE-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
       logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Wallet QR Code from Pouchii with reference - "+reqReference);
        JSONObject  responseJson =  getRequest( WalletServiceDirectory.VIEW_WALLET_QRCODE_URL.replace("{wallet-number}", inWalletNumber.trim()));
          
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Get Wallet QR Code Request from Pouchii with reference - "+reqReference+" responds with status = "+responseCode);
        }catch(Exception ex){
               logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+reqReference); 
               logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        } 
      responseJson.put("walletNumber", inWalletNumber);
       responseJson.put("requestReference", reqReference);
           
      return  responseJson;
    }
    
    
    
    /***
     public  JSONObject    fetchWalletByIdAndRef(hf   inGenerateWalletQRCode){
        
      inGenerateWalletQRCode.requestReference = (new StringBuilder("REQUEST-WALLETFETCHBYID-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
          
        JSONObject  responseJson =  postRequest(WalletServiceDirectory.FETCH_WALLET_BY_ID_AND_REF_URL,  inGenerateWalletQRCode.convertToJSON());
 
       responseJson.put("customerReference", inGenerateWalletQRCode.customerReference);
       responseJson.put("requestReference", inGenerateWalletQRCode.requestReference);
           
      return  responseJson;
    }
    ***/ 
     
     
     
     
    public  JSONObject    deleteBeneficiary(DeleteWalletBeneficiary   inDeleteWalletBeneficiary){
        
      inDeleteWalletBeneficiary.requestReference = (new StringBuilder("REQUEST-BENEFICIARYDELETE-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
         
      logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Delete Wallet Beneficiary from Pouchii with reference - "+inDeleteWalletBeneficiary.requestReference);
        JSONObject  responseJson =  postRequest(WalletServiceDirectory.DELETE_BENEFICIARY_URL,  inDeleteWalletBeneficiary.convertToJSON());
        
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Delete Wallet Beneficiary Request from Pouchii with reference - "+inDeleteWalletBeneficiary.requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
               logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+inDeleteWalletBeneficiary.requestReference); 
               logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        } 
     //  responseJson.put("customerReference", inDeleteWalletBeneficiary.ge);
       responseJson.put("requestReference", inDeleteWalletBeneficiary.requestReference);
           
      return  responseJson;
    }
      
    
      
       
    public  JSONObject    fetchMerchantDisbursement(MerchantDisbursementReq   inMerchantDisbursementReq){
        
      inMerchantDisbursementReq.requestReference = (new StringBuilder("REQUEST-GETMERCHANTDISBURSEMENT-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
         
        logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Merchant Disbursement Fetch from Pouchii with reference - "+inMerchantDisbursementReq.requestReference); 
        JSONObject  responseJson =  postRequest(WalletServiceDirectory.MERCHANT_DISBURSEMENT_FETCH_URL,  inMerchantDisbursementReq.convertToJSON());
       
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Merchant Disbursement Fetch Request from Pouchii with reference - "+inMerchantDisbursementReq.requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
               logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+inMerchantDisbursementReq.requestReference); 
               logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        } 
     //  responseJson.put("customerReference", inMerchantDisbursementReq.customerReference);
       responseJson.put("requestReference", inMerchantDisbursementReq.requestReference);
           
      return  responseJson;
    }
      
      
      
       
    public  JSONObject    fetchMyWalletBalances(GenericWalletBalanceReq   inGenericWalletBalanceReq){
        
      inGenericWalletBalanceReq.requestReference = (new StringBuilder("REQUEST-WALLETBALANCESFETCH-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
      logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Merchant Wallet Balances from Pouchii with reference - "+inGenericWalletBalanceReq.requestReference); 
        JSONObject  responseJson =  postRequest(WalletServiceDirectory.FETCH_GENERIC_WALLET_BAL_URL,  inGenericWalletBalanceReq.convertToJSON());
 
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Merchant Wallet Balances Request from Pouchii with reference - "+inGenericWalletBalanceReq.requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
               logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+inGenericWalletBalanceReq.requestReference); 
               logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        } 
     //  responseJson.put("customerReference", inMerchantDisbursementReq.customerReference);
       responseJson.put("requestReference", inGenericWalletBalanceReq.requestReference);
           
      return  responseJson;
    }
     
     
     
     
    public  JSONObject    getWalletStatement(WalletStatementReq   inWalletStatementReq){
        
      inWalletStatementReq.requestReference = (new StringBuilder("REQUEST-WALLETSTATEMENT-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
         
       logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Wallet Statement from Pouchii with reference - "+inWalletStatementReq.requestReference);    
        JSONObject  responseJson =  postRequest(WalletServiceDirectory.FETCH_WALLET_STATEMENT_URL,  inWalletStatementReq.convertToJSON());
     
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Wallet Statement Request from Pouchii with reference - "+inWalletStatementReq.requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
               logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+inWalletStatementReq.requestReference); 
               logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        } 
     //  responseJson.put("customerReference", inMerchantDisbursementReq.customerReference);
       responseJson.put("requestReference", inWalletStatementReq.requestReference);
           
      return  responseJson;
    }
    
    
    
    public  JSONObject    walletEnquiryByMobileNo(String inMobileNo){
        
        JSONObject  responseJson =   new JSONObject();
        String requestReference = (new StringBuilder("REQUEST-WALLETBYMOBILENO-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
         
           if(!StringUtil.isNullOrEmpty(inMobileNo)){
               logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Wallet Enquiry By Mobile No from Pouchii with reference - "+requestReference);  
               responseJson =  getRequest(WalletServiceDirectory.WALLET_ENQUIRY_BY_MOBILE_NO_URL.replace("{mobile-no}", inMobileNo));
               
               try{
                  int   responseCode  =  responseJson.getInt("responseCode");
                  logger.log(Level.INFO, LocalDateTime.now()+" <---- Wallet Enquiry By Mobile No Request from Pouchii with reference - "+requestReference+" responds with status = "+responseCode);
                }catch(Exception ex){
                   logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+requestReference); 
                   logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
                } 
           }else{
               logger.log(Level.INFO, LocalDateTime.now()+" ***** Mobile Number cannot be empty nor null :: - "+requestReference);  
           } 
         
     //  responseJson.put("customerReference", inMerchantDisbursementReq.customerReference);
       responseJson.put("requestReference",  requestReference);
           
      return  responseJson;
    }
    
    
    
    
     
    public  JSONObject    createSchemeProvider(CreateSchemeProviderReq   inCreateSchemeProviderReq){
        
      inCreateSchemeProviderReq.requestReference = (new StringBuilder("REQUEST-CREATESCHEMEPROVIDER-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
       logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Scheme Provider Creation from Pouchii with reference - "+inCreateSchemeProviderReq.requestReference); 
        JSONObject  responseJson =  postRequest(WalletServiceDirectory.CREATE_SCHEME_PROVIDER_URL,  inCreateSchemeProviderReq.convertToJSON());
 
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Create Scheme Provider Request from Pouchii with reference - "+inCreateSchemeProviderReq.requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
           logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+inCreateSchemeProviderReq.requestReference); 
           logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }
     //  responseJson.put("customerReference", inMerchantDisbursementReq.customerReference);
       responseJson.put("requestReference", inCreateSchemeProviderReq.requestReference);
           
      return  responseJson;
    }
      
      
      
     public  JSONObject    updateSchemeProvider(CreateSchemeProviderReq   inCreateSchemeProviderReq){
        
      inCreateSchemeProviderReq.requestReference = (new StringBuilder("REQUEST-UPDATESCHEMEPROVIDER-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
       logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Scheme Provider Update from Pouchii with reference - "+inCreateSchemeProviderReq.requestReference); 
        JSONObject  responseJson =  postRequest(WalletServiceDirectory.UPDATE_SCHEME_PROVIDER_URL,  inCreateSchemeProviderReq.convertToJSON());
 
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Update Scheme Provider Request from Pouchii with reference - "+inCreateSchemeProviderReq.requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
               logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+inCreateSchemeProviderReq.requestReference); 
               logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        } 
     //  responseJson.put("customerReference", inMerchantDisbursementReq.customerReference);
       responseJson.put("requestReference", inCreateSchemeProviderReq.requestReference);
           
      return  responseJson;
    }
        
      
      
    
     public  JSONObject    fetchAllSchemeProvider(){
        
      String requestReference = (new StringBuilder("REQUEST-ALLSCHEMEPROVIDERFETCH-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
       logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting All Scheme Provider Fetch from Pouchii with reference - "+requestReference); 
       JSONObject  responseJson =  getRequest(WalletServiceDirectory.FETCH_ALL_SCHEME_PROVIDER_URL);
  
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Fetch All Scheme Provider Request from Pouchii with reference - "+requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
               logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+requestReference); 
               logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }    
       responseJson.put("requestReference", requestReference);
           
      return  responseJson;
    }
        
     
     
     
     
    public  JSONObject    fetchAllActiveSchemeProvider(){
        
      String requestReference = (new StringBuilder("REQUEST-ALLACTIVESCHEMEPROVIDERFETCH-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
      logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting All Active Scheme Provider Fetch from Pouchii with reference - "+requestReference); 
     JSONObject  responseJson =  getRequest(WalletServiceDirectory.FETCH_ALL_ACTIVE_SCHEME_PROVIDER_URL);
  
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Fetch All Active Scheme Provider Request from Pouchii with reference - "+requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
           logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+requestReference); 
           logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }
       responseJson.put("requestReference", requestReference);
           
      return  responseJson;
    }
        
      
      
      
      
      
     public  JSONObject    createSchemeRequest(CreateSchemeRequest   inCreateSchemeRequest){
        
      inCreateSchemeRequest.requestReference = (new StringBuilder("REQUEST-UPDATESCHEMEPROVIDER-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
       logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Scheme Creation from Pouchii with reference - "+inCreateSchemeRequest.requestReference); 
       JSONObject  responseJson =  postRequest(WalletServiceDirectory.CREATE_SCHEME_URL,  inCreateSchemeRequest.convertToJSON());
  
        try{
           int   responseCode  =  responseJson.getInt("responseCode");
           logger.log(Level.INFO, LocalDateTime.now()+" <---- Create Scheme Request from Pouchii with reference - "+inCreateSchemeRequest.requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
           logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+inCreateSchemeRequest.requestReference); 
           logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }
       responseJson.put("requestReference", inCreateSchemeRequest.requestReference);
           
      return  responseJson;
    }
     
     
     
     
     public  JSONObject    updateSchemeRequest(CreateSchemeRequest   inCreateSchemeRequest){
        
      inCreateSchemeRequest.requestReference = (new StringBuilder("REQUEST-UPDATESCHEMEPROVIDER-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
      logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Scheme Update from Pouchii with reference - "+inCreateSchemeRequest.requestReference); 
     JSONObject  responseJson =  postRequest(WalletServiceDirectory.UPDATE_SCHEME_URL,  inCreateSchemeRequest.convertToJSON());
  
     try{
        int   responseCode  =  responseJson.getInt("responseCode");
        logger.log(Level.INFO, LocalDateTime.now()+" <---- Update Scheme Request from Pouchii with reference - "+inCreateSchemeRequest.requestReference+" responds with status = "+responseCode);
     }catch(Exception ex){
           logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+inCreateSchemeRequest.requestReference); 
           logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }   
       responseJson.put("requestReference", inCreateSchemeRequest.requestReference);
           
      return  responseJson;
    }
     
     
     
     
     
     public  JSONObject    fetchAllSchemeInfo(){
        
      String requestReference = (new StringBuilder("REQUEST-ALLSCHEMEINFOFETCH-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
      logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting All Scheme Info from Pouchii with reference - "+requestReference); 
        JSONObject  responseJson =  getRequest(WalletServiceDirectory.FETCH_ALL_SCHEME_URL);
  
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Fetch All Scheme Info Request from Pouchii with reference - "+requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
           logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+requestReference); 
           logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }
       responseJson.put("requestReference", requestReference);
           
      return  responseJson;
    }
     
     
     
    public  JSONObject    initializePartnerWallet(InitializePartnerWalletReq   inInitializePartnerWalletReq){
        
       inInitializePartnerWalletReq.requestReference = (new StringBuilder("REQUEST-INITPARTNERWALLET-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
       logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Partner Wallet Initialization from Pouchii with reference - "+inInitializePartnerWalletReq.requestReference); 
        JSONObject  responseJson =  postRequest(WalletServiceDirectory.INITIALIZE_PARTNER_WALLET_URL,  inInitializePartnerWalletReq.convertToJSON());
  
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Initialize Partner Wallet Request from Pouchii with reference - "+inInitializePartnerWalletReq.requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
           logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+inInitializePartnerWalletReq.requestReference); 
           logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }
       responseJson.put("requestReference", inInitializePartnerWalletReq.requestReference);
           
      return  responseJson;
    }
      
      
      
    
    public  JSONObject    viewCustKycUpgradeReq(){
        
      String requestReference = (new StringBuilder("REQUEST-VIEWCUSTKYCUPGRADEREQ-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
      logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Customer KYC Upgrade View from Pouchii with reference - "+requestReference); 
        JSONObject  responseJson =  getRequest(WalletServiceDirectory.VIEW_CUSTOMER_KYC_UPGRADE_REQUEST_URL);
  
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- View Customer KYC Upgrade Request from Pouchii with reference - "+requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
           logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+requestReference); 
           logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }
       responseJson.put("requestReference", requestReference);
           
      return  responseJson;
    }
    
    
    
    
    
     public  JSONObject    createPartnerOperationalWallet(PartnerOperationalWalletReq   inPartnerOperationalWalletReq){
        
       inPartnerOperationalWalletReq.requestReference = (new StringBuilder("REQUEST-CREATEPARTNEROPERATIONALWALLET-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
       logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Partner Operational Wallet Creation from Pouchii with reference - "+inPartnerOperationalWalletReq.requestReference); 
        JSONObject  responseJson =  postRequest(WalletServiceDirectory.CREATE_PARTNER_OPERATIONAL_WALLET_URL,  inPartnerOperationalWalletReq.convertToJSON());
  
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Create Partner Operational Wallet Request from Pouchii with reference - "+inPartnerOperationalWalletReq.requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
           logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+inPartnerOperationalWalletReq.requestReference); 
           logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }
       responseJson.put("requestReference", inPartnerOperationalWalletReq.requestReference);
           
      return  responseJson;
    }
      
     
     
     
     
     public  JSONObject    updatePartnerOperationalWallet(PartnerOperationalWalletReq   inPartnerOperationalWalletReq){
        
       inPartnerOperationalWalletReq.requestReference = (new StringBuilder("REQUEST-UPDATEPARTNEROPERATIONALWALLET-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
       logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting artner Operational Wallet Update from Pouchii with reference - "+inPartnerOperationalWalletReq.requestReference); 
        JSONObject  responseJson =  postRequest(WalletServiceDirectory.UPDATE_PARTNER_OPERATIONAL_WALLET_URL,  inPartnerOperationalWalletReq.convertToJSON());
  
     try{
        int   responseCode  =  responseJson.getInt("responseCode");
        logger.log(Level.INFO, LocalDateTime.now()+" <---- Update Partner Operational Wallet Request from Pouchii with reference - "+inPartnerOperationalWalletReq.requestReference+" responds with status = "+responseCode);
     }catch(Exception ex){
           logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+inPartnerOperationalWalletReq.requestReference); 
           logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }   
       responseJson.put("requestReference", inPartnerOperationalWalletReq.requestReference);
           
      return  responseJson;
    }
     
     
     
     
    public  JSONObject    createWalletRequest(CreateWalletRequest   inCreateWalletRequest){
        
       inCreateWalletRequest.requestReference = (new StringBuilder("REQUEST-CREATEWALLET-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
       logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Wallet Creation from Pouchii with reference - "+inCreateWalletRequest.requestReference); 
        JSONObject  responseJson =  postRequest(WalletServiceDirectory.CREATE_WALLET_URL,  inCreateWalletRequest.convertToJSON());
  
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Create Wallet Request from Pouchii with reference - "+inCreateWalletRequest.requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
           logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+inCreateWalletRequest.requestReference); 
           logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }
       responseJson.put("requestReference", inCreateWalletRequest.requestReference);
           
      return  responseJson;
    }
      
      
    
            
     public  JSONObject    approveOrRejectWalletKycRequest(ApproveOrRejectKycUpgradeReq   inApproveOrRejectKycUpgradeReq){
        
       inApproveOrRejectKycUpgradeReq.requestReference = (new StringBuilder("REQUEST-APPROVEORREJECTWALLETKYC-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
       logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Wallet KYC Upgrade Approval / Rejection from Pouchii with reference - "+inApproveOrRejectKycUpgradeReq.requestReference); 
        JSONObject  responseJson =  postRequest(WalletServiceDirectory.APPROVE_OR_REJECT_KYC_REQUEST_URL,  inApproveOrRejectKycUpgradeReq.convertToJSON());
          
        try{
             int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Approve / Reject Wallet KYC Upgrade Request from Pouchii with reference - "+inApproveOrRejectKycUpgradeReq.requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
           logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+inApproveOrRejectKycUpgradeReq.requestReference); 
           logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        } 
       responseJson.put("requestReference", inApproveOrRejectKycUpgradeReq.requestReference);
           
      return  responseJson;
    }
     
     
     
     
     
     
     public  JSONObject    addWalletToAppAndPartner(AddWalletToAppAndPartnerReq   inAddWalletToAppAndPartnerReq){
        
       inAddWalletToAppAndPartnerReq.requestReference = (new StringBuilder("REQUEST-ADDWALLETTOAPPPARTNER-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
       logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting To Add Wallet To App And Partner from Pouchii with reference - "+inAddWalletToAppAndPartnerReq.requestReference); 
        JSONObject  responseJson =  postRequest(WalletServiceDirectory.ADD_WALLET_TO_APPLICATION_AND_PARTNER_URL,  inAddWalletToAppAndPartnerReq.convertToJSON());
  
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Add Wallet To App And Partner Request from Pouchii with reference - "+inAddWalletToAppAndPartnerReq.requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
           logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+inAddWalletToAppAndPartnerReq.requestReference); 
           logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }
       responseJson.put("requestReference", inAddWalletToAppAndPartnerReq.requestReference);
           
      return  responseJson;
    }
         
       
     
     
    public  JSONObject    fetchMerchantWalletInfo(FetchMerchantWalletInfoReq   inFetchMerchantWalletInfoReq){
        
       inFetchMerchantWalletInfoReq.requestReference = (new StringBuilder("REQUEST-FETCHMERCHANTWALLETINFO-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
       logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Merchant Wallet Information  from Pouchii with reference - "+inFetchMerchantWalletInfoReq.requestReference); 
        JSONObject  responseJson =  postRequest(WalletServiceDirectory.FETCH_MERCHANT_WALLET_INFO_URL,  inFetchMerchantWalletInfoReq.convertToJSON());
  
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Merchant Wallet Information Fetch Request from Pouchii with reference - "+inFetchMerchantWalletInfoReq.requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
           logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+inFetchMerchantWalletInfoReq.requestReference); 
           logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }
       responseJson.put("requestReference", inFetchMerchantWalletInfoReq.requestReference);
           
      return  responseJson;
    }
      
     
    public  JSONObject    getMerchantWallets(){
        
      String requestReference = (new StringBuilder("REQUEST-GETMERCHANTWALLET-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
      logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Merchant Wallets from Pouchii with reference - "+requestReference);
        JSONObject  responseJson =  getRequest(WalletServiceDirectory.MY_WALLET_BALANCE_URL);
  
       try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Merchant Wallets Request from Pouchii with reference - "+requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
           logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+requestReference); 
           logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }
       responseJson.put("requestReference",  requestReference);
       logger.log(Level.INFO, responseJson.toString());
           
      return  responseJson;
    }
    
     
    
    public  JSONObject    adminGetUserWallet(long   inUserWalletId){
        
      String requestReference = (new StringBuilder("REQUEST-ADMINGETUSERWALLET-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
      logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Admin User Wallet from Pouchii with reference - "+requestReference); 
        JSONObject  responseJson =  getRequest(String.format(WalletServiceDirectory.ADMIN_GET_USER_WALLET_URL, "/", inUserWalletId));
  
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
           logger.log(Level.INFO, LocalDateTime.now()+" <---- Get Admin User Wallet Request from Pouchii with reference - "+requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
           logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+requestReference); 
           logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }
       responseJson.put("requestReference",  requestReference);
           
      return  responseJson;
    }
       
       
       
       
       
       
    public  JSONObject    createSchemelessOpWallet(CreateSchemelessOpWalletReq   inCreateSchemelessOpWalletReq){
        
       inCreateSchemelessOpWalletReq.requestReference = (new StringBuilder("REQUEST-CREATESHCMELESSOPWALLET-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
       logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Schemeless Operational Wallet Creation from Pouchii with reference - "+inCreateSchemelessOpWalletReq.requestReference);
        JSONObject  responseJson =  postRequest(WalletServiceDirectory.CREATE_SCHEMELESS_OP_WALLET_URL,  inCreateSchemelessOpWalletReq.convertToJSON());
  
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Create Schemeless Operational Wallet Request from Pouchii with reference - "+inCreateSchemelessOpWalletReq.requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
           logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+inCreateSchemelessOpWalletReq.requestReference); 
           logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }
        
       responseJson.put("requestReference", inCreateSchemelessOpWalletReq.requestReference);
           
      return  responseJson;
    }
         
       
     
     
    public  JSONObject    createSchemeOpWallet(CreateSchemeOpWalletReq   inCreateSchemeOpWalletReq){
        
       inCreateSchemeOpWalletReq.requestReference = (new StringBuilder("REQUEST-CREATESCHEMEOPWALLET-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
       logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting  Scheme Operational Wallet Creation from Pouchii with reference - "+inCreateSchemeOpWalletReq.requestReference);
        JSONObject  responseJson =  postRequest(WalletServiceDirectory.CREATE_SCHEME_OP_WALLET_URL,  inCreateSchemeOpWalletReq.convertToJSON());
  
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Create Scheme Operational Wallet Request from Pouchii with reference - "+inCreateSchemeOpWalletReq.requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
           logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+inCreateSchemeOpWalletReq.requestReference); 
           logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }
        
       responseJson.put("requestReference", inCreateSchemeOpWalletReq.requestReference);
           
      return  responseJson;
    }
      
       
     
    
    public  JSONObject    fetchAgentsUnderSuperAgent(){
        
      String requestReference = (new StringBuilder("REQUEST-FETCHAGENTSUNDERSUPERAGENT-"))
                                     .append(String.valueOf(RandomStringUtil.generateSecureRandomNum())).toString(); 
        
      logger.log(Level.INFO, LocalDateTime.now()+" ----> Requesting Agents Under Super Agent Fetch from Pouchii with reference - "+requestReference);
        JSONObject  responseJson =  getRequest(WalletServiceDirectory.AGENTS_UNDER_SUPER_AGENT_FETCH_URL);
  
        try{
            int   responseCode  =  responseJson.getInt("responseCode");
            logger.log(Level.INFO, LocalDateTime.now()+" <---- Agents Under Super Agent Fetch Request from Pouchii with reference - "+requestReference+" responds with status = "+responseCode);
        }catch(Exception ex){
           logger.log(Level.INFO, LocalDateTime.now()+" <---- Response from Pouchii for reference -  "+requestReference); 
           logger.log(Level.INFO, LocalDateTime.now()+" \n"+responseJson.toString());
        }
        
       responseJson.put("requestReference",  requestReference);
           
      return  responseJson;
    }
    
    
    
    
    
    
}
