/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.universal.forge.forgebridge.directories;

/**
 *
 * @author bolaj
 */
public abstract  class WalletServiceDirectory {
    
    public static  final String   FORGE_USER_PROFILE    = "";    // GET
    
    public static  final String   CREATE_CUST_WALLET_URL    = "/walletservice/rest/api/create/customer/wallet";     // POST
    
    public static  final String   CREATE_WALLET_URL    = "/walletservice/rest/api/wallet/creation";   // POST
    
    public static  final String   CREATE_MERCHANT_WALLET_URL    = "/walletservice/rest/api/create/new/wallet";   // POST
    
    public static  final String   BANK_LIST_URL             =      "/walletservice/rest/api/wallet/bank/list";     // GET
    
    public static  final String   WALLET_KYC_URL           =      "/walletservice/rest/api/wallet/kyc/list";     // GET
     
    public static        String   BALANCE_BY_CUST_REF_URL   =  "/walletservice/rest/api/customer/{customer-ref}/wallet/balance/enquiry";     // POST
    
    public static        String   ACCOUNT_NAME_ENQUIRY_URL   =  "/walletservice/rest/api/wallet/account/lookup/";     // GET
    
   public static        String   MY_WALLET_BENEFICIARY_URL     =   "/walletservice/rest/api/wallet/my/beneficiary/list/0/50";      // GET
    
    public static        String   WALLET_BENEFICIARY_URL     =   "/walletservice/rest/api/wallet/{customer-ref}/beneficiary/info/list/0/50";     // GET

    public static  final String   UPGRADE_KYCL2_URL          =   "/walletservice/rest/api/wallet/kyc2/step/upgrade/request";   // POST
    
    public static  final String   UPGRADE_KYCL3_URL          =   "/walletservice/rest/api/wallet/kyc3/step/upgrade/request";   // POST
    
    public static  final String   DYNAMIC_KYCL3_URL          =   "/walletservice/rest/api/wallet/dynamic/kyc3/upgrade/request";   // POST
    
    public static  final String   CUSTOMERS_WALLET_URL       =   "/walletservice/rest/api/customer/ref/wallet/balance/enquiry";   // POST
    
    public static  final String   GENERATEWALLET_QRCODE_URL   =   "/walletservice/rest/api/generate/wallet/qrcode";   //  POST
    
    public static  final String   VIEW_WALLET_QRCODE_URL      =    "/walletservice/rest/api/view/wallet/qrcode/{wallet-number}";   //  GET
    
    public static  final String   FETCH_WALLET_BY_ID_AND_REF_URL  =   "/walletservice/rest/api/fetch/single/wallet/info";   // POST 
    
     public static  final String  DELETE_BENEFICIARY_URL           =    "/walletservice/rest/api/wallet/delete/beneficiary";   // POST 
     
     public static  final String  MERCHANT_DISBURSEMENT_FETCH_URL  =   "/walletservice/rest/api/resolve/merchant/disbursement/param";   // POST
     
     public static  final String  FETCH_GENERIC_WALLET_BAL_URL  =  "/walletservice/rest/api/fetch/generic/wallet/balance"; // POST
     
     public static  final String  FETCH_WALLET_STATEMENT_URL  =  "/walletservice/rest/api/wallet/statement/request"; // POST
     
     public static       String  WALLET_ENQUIRY_BY_MOBILE_NO_URL  =  "/walletservice/rest/api/wallet/lookup/{mobile-no)"; // GET
     
     public static  final String  CREATE_SCHEME_PROVIDER_URL  =  "/walletservice/rest/api/scheme/provider/creation"; // POST
     
      public static  final String  UPDATE_SCHEME_PROVIDER_URL  =  "/walletservice/rest/api/scheme/provider/update"; // POST
      
     public static  final String  CREATE_SCHEME_URL  =  "/walletservice/rest/api/scheme/creation"; // POST
       
    public static  final String  UPDATE_SCHEME_URL  =  "/walletservice/rest/api/scheme/update"; // POST
      
      
     public static  final String   FETCH_ALL_SCHEME_PROVIDER_URL =  "/walletservice/rest/api/fetch/all/scheme/providers";  // GET
     
     public static  final String   FETCH_ALL_ACTIVE_SCHEME_PROVIDER_URL =  "/walletservice/rest/api/fetch/all/active/scheme/providers";  // GET
     
     public static  final String  FETCH_ALL_SCHEME_URL  =  "/walletservice/rest/api/fetch/light/scheme/info"; // GET
     
     public static  final String  INITIALIZE_PARTNER_WALLET_URL  =  "/walletservice/rest/api/initialize/partner/scheme/wallet";   // POST
     
     public static  final String  CREATE_PARTNER_OPERATIONAL_WALLET_URL  =  "/walletservice/rest/api/scheme/operational/wallet/creation";   // POST
     
     public static  final String  UPDATE_PARTNER_OPERATIONAL_WALLET_URL  =  "/walletservice/rest/api/scheme/operational/wallet/update";   // POST
     
     
     public static  final String  VIEW_CUSTOMER_KYC_UPGRADE_REQUEST_URL  =  "/walletservice/rest/api/fetch/wallet/kyc/upgrade/request/0/50";   // GET
     
     
     public static  final String  APPROVE_OR_REJECT_KYC_REQUEST_URL  =  "/walletservice/rest/api/wallet/kyc/upgrade/request/approval";   // POST
     
     public static  final String  ADD_WALLET_TO_APPLICATION_AND_PARTNER_URL  =  "/walletservice/rest/api/configurable/trans/event/mapping"; // POST
     
     public static  final String  FETCH_MERCHANT_WALLET_INFO_URL  =  "/walletservice/rest/api/fetch/merchant/wallet/info";  // POST
         
     public static  final String   MY_WALLET_BALANCE_URL  =   "/walletservice/rest/api/my/wallet/balance";  // GET
     
     public static final String  ADMIN_GET_USER_WALLET_URL  = "/walletservice/rest/api/my/wallet/balance/admin";  //  GET
     
     public static final String  CREATE_SCHEMELESS_OP_WALLET_URL  = "/walletservice/rest/api/create/schemeless/operational/wallet";  // POST
     
     public static final String   CREATE_SCHEME_OP_WALLET_URL   = "/walletservice/rest/api/scheme/operational/wallet/creation";  // POST
     
     public static final String   AGENTS_UNDER_SUPER_AGENT_FETCH_URL  = "/walletservice/rest/api/fetch/agents/under/super/agent/0/10";  //  GET
     
     public static final String   CREATE_MERCHANT_AUTH_PIN_URL  = "/identityservice/rest/api/authentication/create/transaction/pin";    //  POST
     
}
