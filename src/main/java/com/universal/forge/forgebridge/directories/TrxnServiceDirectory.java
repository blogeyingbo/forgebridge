/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.universal.forge.forgebridge.directories;

/**
 *
 * @author bolaj
 */
public abstract  class TrxnServiceDirectory {
    
    public static  final String   FUND_TRANSFER_URL      = "/transactionservice/rest/api/fund/transfer";    // POST 
    
    public static  final String   SEND_MONEY_URL      = "/transactionservice/rest/api/send/money";    // POST   
    
    public static  final String   REQUEST_MONEY_URL    = "/transactionservice/rest/api/request/funds";     // POST
    
    public static  final String   ACCEPT_REJECT_REQUEST_MONEY_URL   =  "/transactionservice/rest/api/accept/or/reject/request/funds";     // POST
    
    public static  final String   AIRTIME_PAYMENT_URL   =  "/transactionservice/rest/api/airtime/topup/payment";     // POST
    
    public static  final String   DATA_SUBSCRIPTION_URL   =  "/transactionservice/rest/api/data/subscription/payment";     // POST
    
    public static  final String   CABLETV_SUBSCRIPTION_URL   =  "/transactionservice/rest/api/cabletv/subscription/payment";     // POST
    
    public static  final String   ELECTRICITY_PAYMENT_URL   =  "/transactionservice/rest/api/electricity/payment";     // POST
    
    public static  final String   BILLS_PAYMENT_URL    = "/transactionservice/rest/api/bills/payment"; 
    
    public static        String   TRXN_VERIFICATION_URL   =  "/transactionservice/rest/api/payment/trans/verification/{trxn-ref}";     // POST
    
    public static        String   TRXN_DETAILS_URL   =  "/transactionservice/rest/api/payment/trans/details/{trxn-ref}";     // POST
    
    public static  final String   TRXN_AUTHOURIZATION_URL   =  "/transactionservice/rest/api/payment/trans/authourization/verification";     // POST
    
    
    public static  final String   VALIDATE_PAYMENT_INSTR_URL   =   "/transactionservice/rest/api/payment/instruction/validation";
    
   public static  final String   SAME_WALLET_OWNER_TRANSFER_URL   =   "/transactionservice/rest/api/funds/transfer/between/my/wallets";
    
    public static  final String   TRXN_HISTORY_URL   =  "/transactionservice/rest/api/my/transaction/history";     // POST
    
    public static  final String   TRXN_HISTORY_DOWNLOAD_URL   =  "/transactionservice/rest/api/export/transaction/history";     // POST
    
    public static   String   TELLER_TRXN_HISTORY_WITH_WALLET_BAL_URL   =  "/transactionservice/rest/api/fetch/teller/{teller-id}";     // GET
    
    public static   String   TELLER_TRXN_HISTORY_URL   =  "/transactionservice/rest/api/fetch/teller/transaction/history/{teller-id}";     // POST
    
     public static   String   RUNTIME_PARAMETER_REQ_URL   =  "/transactionservice/rest/api/resolve/runtime/parameters";     // POST
     
       public static   String   DISBURSE_PAYMENT_URL   =  "/transactionservice/rest/api/payment/trans/disbursement";     // POST
    
    public static  final  String   REQUEST_MONEY_NOTIFCTN   =  "/transactionservice/rest/api/fetch/my/request-money/notifications/0/30"; // GET
    
    public static    String   REQUEST_MONEY_NOTIFY_BY_CUST_REF_URL   =  "/transactionservice/rest/api/fetch/customer/{customer-ref}/request-money/notifications/0/30";     // GET
    
    public static  final String   LOCK_FUNDS_URL   =  "/transactionservice/rest/api/payment/lock/amount/request";     // POST
    
    public static  final String   CANCEL_LOCK_FUNDS_URL   =  "/transactionservice/rest/api/payment/cancel/lock/amount/request";     // POST
    
    public static  final String   RELEASE_LOCK_FUNDS_URL   =  "/transactionservice/rest/api/payment/release/lock/amount/request";     // POST
    
    
    public static  final String   LOAN_TRXN_DETAIL_URL   =  "/transactionservice/rest/api/fetch/loan/transaction/details?transactionReference=%s";   //GET
    
    public static  final String   TRXN_FLOW_REPORT_URL   =  "/transactionservice/rest/api/transaction/flow/report";
    
    public static  final String   TRXN_USER_GRAPH_REPORT_URL   =  "/transactionservice/rest/api/transaction/user/graph/report";
              
    public static  final String   TRXN_FLOW_GRAPH_REPORT_URL   =  "/transactionservice/rest/api/flow/transaction/graph/report";
                               
    public static  final String   SUPER_AGENT_TELLER_TRXN_STATS_URL   =  "/transactionservice/rest/api/super/agent/teller/transaction/stats";


}
