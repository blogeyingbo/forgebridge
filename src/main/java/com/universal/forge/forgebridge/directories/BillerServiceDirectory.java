/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.universal.forge.forgebridge.directories;

/**
 *
 * @author bolaj
 */
public abstract  class BillerServiceDirectory {
    
    public static  final String    POWER_PROVIDERS_URL    = "/vas/rest/api/fetch/power/providers/request";     // GET
    
    public static  final String   CABLETV_PROVIDERS_URL    = "/vas/rest/api/fetch/cabletv/providers/request";     // GET
    
    public static  final String   GOTV_BOUQUET_URL    = "/vas/rest/api/fetch/gotv/cabletv/bundle/options/request";     // GET
    
    public static  final String   DSTV_BOUQUET_URL    = "/vas/rest/api/fetch/dstv/cabletv/bundle/options/request";     // GET
    
    public static  final String   STARTIMES_BOUQUET_URL    = "/vas/rest/api/fetch/startimes/cabletv/bundle/options/request";     // GET
    
    public static  final String   BILLER_VALIDATION_URL    = "/vas/rest/api/biller/validation/request";     // GET
    
    public static  final String   BILLS_PAYMENT_URL    = "/transactionservice/rest/api/bills/payment"; 
    
    public static  final String   DATA_PROVIDERS_URL    = "/vas/rest/api/fetch/telco/data/billers";     // GET
    
    public static  final String   AIRTIME_PROVIDERS_URL    = "/vas/rest/api/fetch/telco/airtime/billers";     // GET
    
    public static  String          DATA_PLANS_URL    = "/vas/rest/api/fetch/{telco_id}/data/plans";     // GET
    
    public static  final  String   ELECTRICITY_BENEFICIARY_URL = "/vas/rest/api/fetch/my/electricity/beneficiary/list/0/30";  // POST
    
   public static  final  String   AIRTIME_BENEFICIARY_URL = "/vas/rest/api/fetch/my/airtime/beneficiary/list/0/30";  // POST
   
   public static  final  String   DATA_BENEFICIARY_URL = "/vas/rest/api/fetch/my/data/beneficiary/list/0/30";  // POST
   
   public static  final  String   GOTV_BENEFICIARY_URL = "/vas/rest/api/fetch/my/gotv/beneficiary/list/0/30";  // POST   
   
   public static  final  String   DSTV_BENEFICIARY_URL = "/vas/rest/api/fetch/my/dstv/beneficiary/list/0/30";  // POST   
   
   public static  final  String   STARTIMES_BENEFICIARY_URL = "/vas/rest/api/fetch/my/startimes/beneficiary/list/0/30";  // POST
    
    
}
