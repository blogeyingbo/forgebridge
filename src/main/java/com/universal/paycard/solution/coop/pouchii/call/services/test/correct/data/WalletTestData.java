/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.universal.paycard.solution.coop.pouchii.call.services.test.correct.data;
  
import com.universal.paycard.solution.coop.pouchii.service.base.AuthourizationInterface;
import static com.universal.paycard.solution.coop.pouchii.service.base.AuthourizationInterface.REQUEST_APPLICATION_CODE;
import static com.universal.paycard.solution.coop.pouchii.service.base.AuthourizationInterface.REQUEST_CHANNEL;
import static com.universal.paycard.solution.coop.pouchii.service.base.AuthourizationInterface.REQUEST_CHANNEL_ID;
import static com.universal.paycard.solution.coop.pouchii.service.base.AuthourizationInterface.REQUEST_CHANNEL_TYPE;
import static com.universal.paycard.solution.coop.pouchii.service.base.AuthourizationInterface.REQUEST_PARTNER_CODE;
import org.json.JSONObject; 

/**
 *
 * @author BOLAJI-OGEYINGBO
 */
public class WalletTestData    extends     AuthourizationInterface {
    
    public static  final String   SEND_MONEY_TO_WALLET       = "/transactionservice/rest/api/send/money";    // POST
    
    
    public static  final String   REQUEST_MONEY    = "/request-money";     // POST
    public static  final String   RETRIEVE_NUBAN   = "/nuban/retrieve/{phoneNumber}";   // POST
    public static  final String   RETRIEVE_NUBAN_BY_SCHEME  = "/customer-wallet-accounts-scheme/{phoneNumber}/{scheme}";  //  GET
    
    public static  final String   USER_WALLETS            = "/customer_wallet-accounts";   // GET
    public static  final String   LIST_OF_REQUEST_FUNDS   = "/myinvoices";   // GET
    public static  final String   WALLET_TRXNS_HIST            = "/transactionservice/rest/api/my/transaction/history";   // GET
    public static    String   WALLET_ACCOUNT_STATEMENT   = "/account-statement/{walletID}/{fromDate}/{toDate}";   // GET
    public static    String   WALLET_ACCOUNT_STATEMENT_TEST   = "/account-statement";   // GET
    public static  final String   SPECIFIC_WALLET_TRXNS      = "/account_debit_credit/{walletID}";   // GET
    
    public static  final String   ACCOUNT_BALANCE           = "/get-account-details/";   // GET
    
    public static  final String   USER_BENEFICIARY          = "/beneficiary/{phoneNumber}";   // GET
    public static  final String   DELETE_USER_BENEFICIARY   = "/beneficiaries/{id}";   // DELETE
    
    public static  final String   BANK_LIST_URL            = "/walletservice/rest/api/wallet/bank/list";   // GET
    
    public static  final String   MY_WALLET_BALANCE_URL  =   "/walletservice/rest/api/my/wallet/balance";  // GET
    public static  final String   COMMERCIAL_BANKS          = "/banks/commercial";   // GET
    public static  final String   MICROFINANCE_BANKS        = "/banks/microfinance";   // GET
     
    public static  final String   VERIFY_ACCOUNT            = "/walletservice/rest/api/wallet/account/lookup";    // POST
    public static  final String   CREATE_WALLET_EXTERNAL    = "/wallet-external";     // POST
  
  
        
      
    public  static JSONObject  getSendMoneyToWalletData(){
        return  new JSONObject()
            .put("requestChannelId", REQUEST_CHANNEL_ID)
            .put("requestChannel", REQUEST_CHANNEL)
            .put("requestChannelType", REQUEST_CHANNEL_TYPE)
            .put("requestApplicationCode", REQUEST_APPLICATION_CODE)
            .put("requestPartnerCode", REQUEST_PARTNER_CODE)
            .put("username", "")
            .put("password", "MoneyBag123#") 
            .put("rememberMe", true);
    }
      
       
    public  static JSONObject  getSendMoneyBulkTestData(){
        JSONObject[]  recptAccnts  =  new JSONObject[2];
        recptAccnts[1]
                     .put("accountNumber", "")
                     .put("amount", 100.0)
                     .put("bankCode", "");
        recptAccnts[2]
                     .put("accountNumber", "")
                     .put("amount", 100.0)
                     .put("bankCode", "");
        return  new JSONObject()
            .put("amount", "+2348095510360")
            .put("channel", "1111")
            .put("sourceBankCode", "MoneyWise123#")
            .put("sourceAccountNumber", "MoneyWise123#")
            .put("pin", "MoneyWise123#")
            .put("transRef", "500999954162455")
            .put("narration", "Sms Test Funds")
            .put("bulkAccountNos", recptAccnts);
        
    }
      
       
    public  static JSONObject  getSendMoneyToBankData(){
        return  new JSONObject()
            .put("accountNumber", "0003727404")
            .put("amount", 108.0)
            .put("channel", "wallettobank")
            .put("sourceBankCode", "ADB")
            .put("sourceAccountNumber", "1869593834")
            .put("destBankCode", "039") 
            .put("pin", "1111")
            .put("transRef", "22311518724429")
            .put("phoneNumber", "+2349333387423")
            .put("narration", "My Pouchii - Init Test Funds")
            .put("shortComment", "My comment")
            .put("beneficiaryName", "Bolaji Ogeyingbo")
            .put("walletAccount", true)
            .put("toBeSaved", true);
    }
    
     

   public  static JSONObject  getRequestMoneyTestData(){
        return  new JSONObject()
            .put("accountNumber", "3492553479")
            .put("amount", 108.0)
            .put("channel", "wallettowallet")
            .put("destBankCode", "ABC")
            .put("sourceAccountNumber", "1869593834")
            .put("sourceBankCode", "SPECS") 
            .put("transRef", "22311518724429");
    }
   
   
   
  public  static JSONObject  getAccountVerifyTestData(){
        return  new JSONObject()
            .put("accountNumber", "0003727404")
            .put("accountType", "bank")
            .put("bankCode", "039");
    }
  
  
 
  public  static JSONObject  getExternalWalletTestData(){
        return  new JSONObject()
            .put("phoneNumber", "+2349051797971")
            .put("firstName", "Nates")
            .put("lastName", "Dasher")
            .put("password", "Bola@1234#")
            .put("pin", "5555")
            .put("dateOfBirth", "2019-02-20") 
            .put("gender", "MALE") 
            .put("state", "Lagos")
            .put("localGovt", "Eti-osa")
            .put("latitude", "6.605874") 
            .put("longitude", "3.349149") 
            .put("address", "Lagon Way, Lagos") 
            .put("scheme", "5061794d61737461")
            .put("accountName", "Paymasta Dashboard Access")
            .put("email", "bogeyingbi@gmail.com") 
            .put("photo", "Transfer") ;
           // .put("photo", "9j4AAQSkZJRgABAQAAAQABAAD") ;
    }
  
  
  
 
   
   
   
   
}
   



