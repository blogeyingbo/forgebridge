/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.universal.forge.forgebridge.pojo;
 

import com.universal.forge.forgebridge.dai.TransactionJournalInterface;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.AcceptOrRejectRequestMoney;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.AirtimePurchase;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.CableTVPaymentRequest;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.DataSubscriptionRequest;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.DisbursePaymentReq;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.ElectricityPaymentRequest;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.FundTransfer;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.RequestMoney;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.SendMoney;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.SameOwnerWalletTransferReq;
import com.universal.paycard.solution.coop.pouchii.in.requests.DepositNotifyRequestData;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.List; 

/**
 *
 * @author bolaj
 */
public class TransactionJournal   extends   TransactionJournalInterface  {    
    
    public   long  id  =  -1;
    public   String   trxnType  =  ""; 
    
    
    public   long     debitWalletId  =  -1;
    public   long     creditWalletId  =  -1;
    
    public   String   requestId  =  "";
    public   String   partnerCode  =  "";
    
    public   String   trxnReference  =  "";
    public   String   externalTrxnReference  =  "";
    public   String   sourceCustomerRef  =  "";
    
    public   String    walletProvider  =  "POUCHII";
    
    public   String    debitWalletType  =  "";
    public   String    debitWalletNumber  =  "";
    public   String    debitWalletProfileName  =  "";
    public  boolean   debitWalletConfirmed  =  false;
    public   String    debitBankCode = "Wallet";
    
    public   String    creditWalletType  =  "";
    public   String    creditWalletNumber  =  "";
    public   String    creditWalletProfileName  =  "";
    public  boolean   creditWalletConfirmed  =  false;
     public   String    creditBankCode;
     
    private  String    currency  =  "NGN";
    private String    currencyCode  =  "053";
    public   BigDecimal   trxnAmount  =  new BigDecimal(0.00);
    public   BigDecimal   totalCharges  =  new BigDecimal(0.00);    
    public   String        trxnPostDate  =  "";
    public   String        trxnPostTime  =  "";
    
    public   String        processorResponseCode  =  "";
    public   String        processorTrxnStatus  =  "";
    
    public    int          billerId =  -1;
    public   String        billerName  =  "";
    
    
    public   String        beneficiaryDevice  =  "";
    public   String        beneficiaryDeviceNumber  =  "";
    public   String        beneficiaryDeviceToken  =  ""; 
    
    public   String        beneficiaryName  =  "";
    public   String        beneficiaryAddress  =  "";
     
    public   String        trxnStatusCode =  "-1";
    public   boolean        debitPosted  =  false;
    public   boolean        creditPosted  =  false;      
    public   BigDecimal   totalDebitAmount  =  new BigDecimal(0.00);
    public   BigDecimal   totalCreditAmount  =  new BigDecimal(0.00); 
    
    public   long     debitWalletCountRef  =  0;
    public   long     creditWalletCountRef  =  0; 
     
    public   String   systemGeneratedComment  =  "";
    public   String   userNarration  =  "";
    
    private String   country  =  "Nigeria";
     public   String        trxnStatus;
    
    
    
    public   TransactionJournal(){ 
    }
    
    
    public   TransactionJournal(String  inTrxnType){
        trxnType  =  inTrxnType;
    }
   
    
    
    public  TransactionJournal(String  inTrxnType, DepositNotifyRequestData  depositNotifyRequestData){
        
       requestId = depositNotifyRequestData.getTransactionId();
        trxnReference = depositNotifyRequestData.getTransactionReference();
        trxnStatusCode = depositNotifyRequestData.getStatusCode();
                
        trxnAmount   =  depositNotifyRequestData.getTransactionAmount();
                
        creditWalletProfileName =  depositNotifyRequestData.getBeneficiaryAccountName();
        creditWalletNumber =  depositNotifyRequestData.getBeneficiaryAccountNumber();
        
        debitWalletProfileName  =  depositNotifyRequestData.getSourceAccountName();
        debitWalletNumber =  depositNotifyRequestData.getSourceAccountNumber();
        
        userNarration  =  depositNotifyRequestData.getNarration();
    }
    
    
    
    
   public  TransactionJournal(String  inTrxnType, SendMoney  inSendmoney){
        trxnType  =  inTrxnType;        
       requestId = inSendmoney.getRequestId();    
       trxnReference  = inSendmoney.transactionReference;
        trxnAmount   =  inSendmoney.trxnAmount;
                
        sourceCustomerRef  =  inSendmoney.customerReference;
        creditWalletProfileName =  inSendmoney.recipientAccountName;
        creditWalletNumber =  inSendmoney.recipientAccount;
        creditWalletType  =  inSendmoney.recipientAccountType;
        
      //  trxnJournal.debitWalletName  =   inSendmoney.sourceAccount;
        debitWalletNumber =  inSendmoney.sourceAccount;
        debitWalletType  =  inSendmoney.sourceAccountType;
        
        userNarration  =  inSendmoney.narration;
   }
    
   
   
   public  TransactionJournal(String  inTrxnType, SameOwnerWalletTransferReq  inSameOwnerWalletTransferReq) {
        trxnType  =  inTrxnType;        
       requestId = inSameOwnerWalletTransferReq.getRequestId();    
       trxnReference  = inSameOwnerWalletTransferReq.trxnReference;
        trxnAmount   =  inSameOwnerWalletTransferReq.transactionAmount;
                
     //   sourceCustomerRef  =  inSameOwnerWalletTransferReq.customerReference;
      //  creditWalletProfileName =  inSameOwnerWalletTransferReq.recipientAccountName;
        creditWalletNumber =  inSameOwnerWalletTransferReq.destinationAccount;
        creditWalletType  =  "WALLET";
        
      //  trxnJournal.debitWalletName  =   inSendmoney.sourceAccount;
        debitWalletNumber =  inSameOwnerWalletTransferReq.sourceAccount;
        debitWalletType  =  "WALLET"; 
        userNarration  =  inSameOwnerWalletTransferReq.narration;
   }
   
   
            
    public  TransactionJournal(String  inTrxnType, DisbursePaymentReq  inDisbursePaymentReq){
        trxnType  =  inTrxnType;        
       requestId = inDisbursePaymentReq.getRequestId();    
       trxnReference  = inDisbursePaymentReq.transactionReference;
        trxnAmount   =  inDisbursePaymentReq.disbursementAmount;
                
     //   sourceCustomerRef  =  inDisbursePaymentReq.customerReference;
        creditWalletProfileName =  inDisbursePaymentReq.beneficiaryAccountName;
        creditWalletNumber =  inDisbursePaymentReq.beneficiaryAccountNumber;
        creditBankCode   =     inDisbursePaymentReq.beneficiaryBankCode;
        creditWalletType  =  "Customer";
        
       // debitWalletProfileName  =   inDisbursePaymentReq.s
        debitWalletNumber =  inDisbursePaymentReq.sourceAccountNumber;
        debitBankCode  =  "Wallet";
        debitWalletType  =  "Merchant";
        
        userNarration  =  inDisbursePaymentReq.narration;
   }
   
   
    
    
   public  TransactionJournal(String  inTrxnType, FundTransfer  inFundTransfer){
        trxnType  =  inTrxnType;        
       requestId = inFundTransfer.getRequestId();    
       trxnReference  = inFundTransfer.transactionReference;
        trxnAmount   =  inFundTransfer.trxnAmount;
                
        sourceCustomerRef  =  inFundTransfer.customerReference;
        creditWalletProfileName =  inFundTransfer.recipientAccountName;
        creditWalletNumber =  inFundTransfer.recipientAccount;
        creditWalletType  =  inFundTransfer.recipientAccountType;
        
      //  trxnJournal.debitWalletName  =   inSendmoney.sourceAccount;
        debitWalletNumber =  inFundTransfer.sourceAccount;
        debitWalletType  =  inFundTransfer.sourceAccountType;
        
        userNarration  =  inFundTransfer.narration;
   }
   
   
   
   
   
   
    public  TransactionJournal(String  inTrxnType, RequestMoney  inReqmoney){
        trxnType  =  inTrxnType;        
        requestId = inReqmoney.getRequestReference();     
        trxnAmount   =  inReqmoney.getRequestAmount();
                
       // sourceCustomerRef  =  inReqmoney.getCustomerReference();
       //  creditWalletName =  inReqmoney.get;
         creditWalletNumber =  inReqmoney.getRecipientWallet();
      //  creditWalletType  =  inReqmoney.recipientAccountType;
        
      //  debitWalletName  =   inReqmoney.sourceAccount;
        debitWalletNumber =  inReqmoney.getSourceWalletNumber();
       //  debitWalletType  =  inReqmoney.sourceAccountType;
        trxnStatus  =  "INVOICE";
        userNarration  =  inReqmoney.getReason();
   }
   
    
    
       public  TransactionJournal(String  inTrxnType, AcceptOrRejectRequestMoney  acceptOrRejectReqMoney){
        trxnType  =  inTrxnType;        
        requestId = String.valueOf(acceptOrRejectReqMoney.getRequestMoneyId());  
        userNarration  =  acceptOrRejectReqMoney.getReason();
        
        if((acceptOrRejectReqMoney.getCancelRequest() == false)
                &&  (acceptOrRejectReqMoney.getRequestMoneyStatus()  == true)){
            trxnStatus  =  "COMPLETED";
            trxnReference = acceptOrRejectReqMoney.trxnReference;
        }else{
            trxnStatus  =  "DECLINED";
            trxnReference = "-";
        }
   }
       
       
       
   
    
    public  TransactionJournal(String  inTrxnType, AirtimePurchase  inAirtimePurchase){
       
        trxnType  =  inTrxnType;        
        debitWalletId  =  inAirtimePurchase.getWalletId();
        requestId = inAirtimePurchase.getRequestId();    
        trxnReference  = inAirtimePurchase.getTrxnReference();
        trxnAmount   =  inAirtimePurchase.getPaymentAmount();
                
         sourceCustomerRef  =  inAirtimePurchase.getCustomerReference();
         
         beneficiaryDevice  =  "mobile_phone";
        beneficiaryDeviceNumber  =  inAirtimePurchase.getCustomerId();
        
        billerId  =  inAirtimePurchase.getBillerId();
        billerName  =  inAirtimePurchase.getBillerName();
                 
        
        
   }
    
    
    
    
    public  TransactionJournal(String  inTrxnType,  DataSubscriptionRequest  inDataSubscribeReq){
        trxnType  =  inTrxnType;   
        debitWalletId  =  inDataSubscribeReq.getWalletId();
       requestId = inDataSubscribeReq.getRequestId();    
       trxnReference  = inDataSubscribeReq.getTrxnReference();
        trxnAmount   =  inDataSubscribeReq.getPaymentAmount();
                
       sourceCustomerRef  =  inDataSubscribeReq.getCustomerReference();
       
       beneficiaryDevice  =  "mobile_phone";
       beneficiaryDeviceNumber  =  inDataSubscribeReq.getCustomerId();
               
        
        billerId  =  inDataSubscribeReq.getBillerId();
        billerName  =  inDataSubscribeReq.getBillerName();
          
   }
    
     
    
    
   public  TransactionJournal(String  inTrxnType,  ElectricityPaymentRequest  inElectricPaymentReq){
        trxnType  =  inTrxnType;    
        debitWalletId  =  inElectricPaymentReq.getWalletId();
       requestId = inElectricPaymentReq.getRequestId();    
       trxnReference  = inElectricPaymentReq.getTrxnReference();
        trxnAmount   =  inElectricPaymentReq.getPaymentAmount();
                
       sourceCustomerRef  =  inElectricPaymentReq.getCustomerReference();
       
       beneficiaryDevice    =  "smart_electric_meter";
       beneficiaryDeviceNumber  =  inElectricPaymentReq.getCustomerId();
               
        beneficiaryName    =    inElectricPaymentReq.getBeneficiaryName();
        beneficiaryAddress   = inElectricPaymentReq.getBeneficiaryAddress();          
        
        billerId  =  inElectricPaymentReq.getBillerId();
        billerName  =  inElectricPaymentReq.getBillerName();
          
   }
   
   
   
   
   
   
   public  TransactionJournal(String  inTrxnType,  CableTVPaymentRequest  inCableTVPaymentReq){
        trxnType  =  inTrxnType;    
        debitWalletId  =  inCableTVPaymentReq.getWalletId();
       requestId = inCableTVPaymentReq.getRequestId();    
       trxnReference  = inCableTVPaymentReq.getTrxnReference();
        trxnAmount   =  inCableTVPaymentReq.getPaymentAmount();
                
       sourceCustomerRef  =  inCableTVPaymentReq.getCustomerReference();
       
       beneficiaryDevice  =  "smart_cabletv_device";
       beneficiaryDeviceNumber  =  inCableTVPaymentReq.getCustomerId();
       
        beneficiaryName    =    inCableTVPaymentReq.getBeneficiaryName();
        beneficiaryAddress   = inCableTVPaymentReq.getBeneficiaryAddress();
          
        billerId  =  inCableTVPaymentReq.getBillerId();
        billerName  =  inCableTVPaymentReq.getBillerName();
          
   }
    
    
    
    
                  
    public    void    fetchTransactionJournal(Connection conn,  long  inId){
        
       Statement stmt = null; 
       ResultSet rs = null; 
            
        StringBuilder    sqlSelectQry  =  new  StringBuilder(200);
        sqlSelectQry.append("  SELECT  id, trxn_type, request_id, trxn_reference, external_trxn_reference, "); 
        sqlSelectQry.append("   source_customer_reference, wallet_provider, debit_wallet_id,  debit_wallet_type,  ");
        sqlSelectQry.append("   debit_wallet_number, debit_wallet_profile_name,  debit_wallet_confirmed,   ");  
        sqlSelectQry.append("   credit_wallet_type, credit_wallet_number, credit_wallet_profile_name, ");  
        sqlSelectQry.append("  credit_wallet_confirmed, trxn_amount,  total_charges, processor_response_code, ");  
        sqlSelectQry.append("   processor_trxn_status, beneficiary_device, beneficiary_device_number, "); 
        sqlSelectQry.append("   beneficiary_device_token, trxn_post_date, trxn_post_time, ");  
        sqlSelectQry.append("    trxn_status_code,  system_generated_comment,  user_narration  ");  
        sqlSelectQry.append("    FROM   transaction_journal   WHERE  id = %d ");   
      
     try {
            stmt = conn.createStatement();
            rs = stmt.executeQuery(String.format(sqlSelectQry.toString(),  inId));
            this.mapRow(rs, this);
      
    } catch (Exception e) {
            e.printStackTrace();

        } finally {
                try{   
                    if(stmt != null){  stmt.close(); stmt = null;  }   
                   if(rs != null){  rs.close(); rs = null;  }     
                }catch(Exception   e){   e.printStackTrace();  }
        } 
   }
    
    
    
    
    
   public    TransactionJournal    fetchTrxnJournal(Connection conn,  long  inId){
        
       Statement stmt = null; 
       ResultSet rs = null; 
           
       try {
           
           StringBuilder    sqlSelectQry  =  new  StringBuilder(200);
           sqlSelectQry.append("  SELECT  id, trxn_type, request_id, trxn_reference, external_trxn_reference, "); 
            sqlSelectQry.append("   source_customer_reference, wallet_provider, debit_wallet_id, debit_wallet_type,   ");
            sqlSelectQry.append("   debit_wallet_number, debit_wallet_profile_name,  debit_wallet_confirmed,   ");  
            sqlSelectQry.append("   credit_wallet_type, credit_wallet_number, credit_wallet_profile_name, ");  
            sqlSelectQry.append("  credit_wallet_confirmed, trxn_amount,  total_charges, processor_response_code, ");  
            sqlSelectQry.append("   processor_trxn_status, beneficiary_device, beneficiary_device_number, "); 
            sqlSelectQry.append("   beneficiary_device_token, trxn_post_date, trxn_post_time, ");  
            sqlSelectQry.append("    trxn_status_code,  system_generated_comment,  user_narration  ");  
            sqlSelectQry.append("    FROM   transaction_journal   WHERE  id = %d ");   

            stmt = conn.createStatement();
            rs = stmt.executeQuery(String.format(sqlSelectQry.toString(),  inId));
            this.mapRow(rs, this);
      
    } catch (Exception e) {
            e.printStackTrace();

        } finally {
                try{   
                    if(stmt != null){  stmt.close(); stmt = null;  }   
                   if(rs != null){  rs.close(); rs = null;  }     
                }catch(Exception   e){   e.printStackTrace();  }
        } 
      return  this;
   }
    
      
      
  
    
  public   static  List<TransactionJournal>    fetchTrxnJournals(Connection conn){
        
       Statement stmt = null; 
       ResultSet rs = null;
       List<TransactionJournal>    trxnJournals  =  null;
           
       try {
        
            StringBuilder    sqlSelectQry  =  new  StringBuilder(200);
            sqlSelectQry.append("  SELECT  id, trxn_type, request_id, trxn_reference, external_trxn_reference, "); 
            sqlSelectQry.append("   source_customer_reference, wallet_provider, debit_wallet_id,  debit_wallet_type,   ");
            sqlSelectQry.append("   debit_wallet_number, debit_wallet_profile_name,  debit_wallet_confirmed,   ");  
            sqlSelectQry.append("   credit_wallet_type, credit_wallet_number, credit_wallet_profile_name, ");  
            sqlSelectQry.append("  credit_wallet_confirmed, trxn_amount,  total_charges, processor_response_code, ");  
            sqlSelectQry.append("   processor_trxn_status, beneficiary_device, beneficiary_device_number, "); 
            sqlSelectQry.append("   beneficiary_device_token, trxn_post_date, trxn_post_time, ");  
            sqlSelectQry.append("    trxn_status_code,  system_generated_comment,  user_narration  ");  
            sqlSelectQry.append("    FROM   transaction_journal  ");   

            stmt = conn.createStatement();
            rs = stmt.executeQuery(sqlSelectQry.toString());
            trxnJournals =   TransactionJournalInterface.mapRows(rs);
      
    } catch (Exception e) {
            e.printStackTrace();

        } finally {
               try{   
                    if(stmt != null){  stmt.close(); stmt = null;  }   
                   if(rs != null){  rs.close(); rs = null;  }     
                }catch(Exception   e){   e.printStackTrace();  }
        }
     return  trxnJournals;
   }
    
    
    
    
    
  public    boolean  createTrxnJournal(Connection   cont){
         
        PreparedStatement ps = null;
        boolean done = false;

        StringBuilder    sqlSelectQry  =  new  StringBuilder(200);
        sqlSelectQry.append(" INSERT INTO   transaction_history  (trxn_type,   partner_code, request_id, ");
        sqlSelectQry.append("  trxn_reference, external_trxn_reference, source_customer_reference, ");
        sqlSelectQry.append(" wallet_provider, debit_wallet_id, debit_wallet_type, debit_wallet_number,   ");
        sqlSelectQry.append(" debit_wallet_profile_name, debit_wallet_confirmed, credit_wallet_type,  credit_wallet_number,  ");
        sqlSelectQry.append("   credit_wallet_profile_name, credit_wallet_confirmed,  trxn_amount,  trxn_charges, ");
        sqlSelectQry.append("   total_debit_amount, total_credit_amount, system_generated_comment, country  ");         
        sqlSelectQry.append(" user_narration)  VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)  ");      
        
        try {
                 ps = cont.prepareStatement(sqlSelectQry.toString());
                 ps =  this.setCreateParams(ps, this); 
                done = (ps.executeUpdate() != -1);

        } catch (Exception e) {
            e.printStackTrace();

        } finally {
                try{   if(ps != null){  ps.close(); ps = null;  }   
                      }catch(Exception   e){   e.printStackTrace();  }
        }
     return done;

 }
    
    
 
   public  String   confirmCreditWalletProfile(Connection cont) {
       boolean success  = false;
       String   responseSubQuery =  "";
       StringBuilder  profileQuery  =  new StringBuilder(200);
       profileQuery.append("SELECT  id  FROM customer_profile WHERE   ");
       profileQuery.append(" (first_name  LIKE '%").append("%s").append("%'");
       profileQuery.append("  AND  last_name  LIKE '%").append("%s").append("%'"); 
       profileQuery.append(" OR (first_name  LIKE '%").append("%s").append("%'");
       profileQuery.append("  AND  last_name  LIKE '%").append("%s").append("%'");

      String[]  creditAccountNames = creditWalletProfileName.split(" ");
      if(creditAccountNames.length == 2){
          responseSubQuery  =  String.format(profileQuery.toString(), creditAccountNames[0],
                                  creditAccountNames[1], creditAccountNames[1], creditAccountNames[0]);
      }else if(creditAccountNames.length == 3){
          responseSubQuery  =  String.format(profileQuery.toString(), creditAccountNames[0],
                                  creditAccountNames[2], creditAccountNames[2], creditAccountNames[0]);
      }
      return  responseSubQuery;
   }
  
    
    
  
 public  boolean   creditCustomerWallet(Connection cont) {
          
          PreparedStatement ps = null;
          boolean done = false;
          StringBuilder    creditIncomeAccntQry  =  new  StringBuilder(200);   
                    
          creditIncomeAccntQry.append(" UPDATE   customer_wallets_native  SET   "); 
          creditIncomeAccntQry.append("   book_balance  = book_balance  + ? , ");  
          creditIncomeAccntQry.append("   current_contribution_balance  = current_contribution_balance  + ? , ");  
          creditIncomeAccntQry.append("   has_contributed_today =  true, ");  
          creditIncomeAccntQry.append("  total_credits_till_date = total_credits_till_date  +   ?, "); 
          creditIncomeAccntQry.append("  period_deposit_count = period_deposit_count  + 1, ");
         creditIncomeAccntQry.append("   last_credit_date =  CURRENT_DATE,   "); 
         creditIncomeAccntQry.append("   last_credit_time =  CURRENT_TIME  "); 
         creditIncomeAccntQry.append("      WHERE   (id  =  (%s) ) AND  (wallet_number = '%s') "); 
          creditIncomeAccntQry.append("    AND (is_active = true) AND (is_blocked = false)   ");  
          
          try{                 
                ps = cont.prepareStatement(String.format(creditIncomeAccntQry.toString(), 
                                              confirmCreditWalletProfile(cont),  creditWalletNumber.trim()));
                ps =  this.setCreditParams(ps, this); 
                done = (ps.executeUpdate() == 1);  
                
          }catch(Exception ex){
              ex.printStackTrace();
          }
         return  done;
    }
    
    
    
    
    
    
   public   boolean   debitCustomerWallet(Connection   cont) {
         
          PreparedStatement ps = null;
          boolean done = false;
          StringBuilder    debitIncomeAccntQry  =  new  StringBuilder(200);   
           
          debitIncomeAccntQry.append(" UPDATE   customer_wallets_native  SET   "); 
          debitIncomeAccntQry.append("   book_balance  = book_balance  - ? , ");     
          debitIncomeAccntQry.append("  debits_till_date = debits_till_date  - ?, "); 
         debitIncomeAccntQry.append("   last_credit_date =  CURRENT_DATE,   "); 
         debitIncomeAccntQry.append("   last_credit_time =  CURRENT_TIME,  "); 
         debitIncomeAccntQry.append("    WHERE   (id  =  %d )  "); 
          debitIncomeAccntQry.append("    AND (is_active = true) AND (is_blocked = false)   "); 
         debitIncomeAccntQry.append("    AND (account_balance >  ?)   "); 
          
          try{                           
                cont.setAutoCommit(false);
                ps = cont.prepareStatement(String.format(debitIncomeAccntQry.toString(),  creditWalletId));
                ps =  this.setDebitParams(ps, this); 
                done = (ps.executeUpdate() == 1);  
                updateDRPostStatus(cont);
                
                cont.commit();
          }catch(Exception ex){
              try{  cont.rollback(); }catch(Exception e){  e.printStackTrace(); } 
              ex.printStackTrace();
          }finally{
              try{   if(ps != null){  ps.close(); ps = null;  }  
                      cont.setAutoCommit(true);
            }catch(Exception   e){   e.printStackTrace();  }  
          }
       return  done;
    }

    /**
     * @return the debitPosted
     */
    public boolean isDebitPosted() {
        return debitPosted;
    }

    /**
     * @param debitPosted the debitPosted to set
     */
    public void setDebitPosted(boolean debitPosted) {
        this.debitPosted = debitPosted;
    }

    /**
     * @return the creditPosted
     */
    public boolean isCreditPosted() {
        return creditPosted;
    }

    /**
     * @param creditPosted the creditPosted to set
     */
    public void setCreditPosted(boolean creditPosted) {
        this.creditPosted = creditPosted;
    }
    
    
    
    
     public  boolean   updateTrxnWAccounIds(Connection cont) {
          
          PreparedStatement ps = null;
          boolean done = false;
          StringBuilder    creditIncomeAccntQry  =  new  StringBuilder(200);   
                    
          creditIncomeAccntQry.append(" UPDATE   transaction_history   SET   "); 
          creditIncomeAccntQry.append("  debit_wallet_id = ?,  credit_wallet_id = ?  ");     
          creditIncomeAccntQry.append("  WHERE  id = ?  AND  trxn_reference = ? "); 
          creditIncomeAccntQry.append("   AND external_trxn_reference= =  ? ");   
          
          try{                 
                ps = cont.prepareStatement(String.format(creditIncomeAccntQry.toString()));
                ps =  this.setUpdtTrxnWAccntParams(ps, this); 
                done = (ps.executeUpdate() == 1);        
              
          }catch(Exception ex){
              ex.printStackTrace();
          }
         return  done;
    }
    
     
     
     
    public  boolean   updateTrxnStatus(Connection cont) {
          
          PreparedStatement ps = null;
          boolean done = false;
          StringBuilder    trxnStatusUpdtQry  =  new  StringBuilder(200);   
                    
          trxnStatusUpdtQry.append(" UPDATE   transaction_journal   SET   processor_response_code = ?,   ");
          trxnStatusUpdtQry.append("   processor_trxn_status = ?,  trxn_status_code = ?, trxn_status = 'COMPLETED'   ");  
          trxnStatusUpdtQry.append("    WHERE  trxn_reference = ?   ");
          
          try{                 
                ps = cont.prepareStatement(trxnStatusUpdtQry.toString());
                ps =  this.setUpdtTrxnStatusParams(ps, this); 
                done = (ps.executeUpdate() == 1);        
              
          }catch(Exception ex){
              ex.printStackTrace();
          }
         return  done;
    }
    
    
    
    
    
    public  boolean   updateTrxnStatusByRequestId(Connection cont, String inStatusUpdate) {
          
          PreparedStatement ps = null;
          boolean done = false;
          StringBuilder    trxnStatusUpdtQry  =  new  StringBuilder(200);   
                    
          trxnStatusUpdtQry.append(" UPDATE   transaction_journal   SET  trxn_reference = ? ");
          trxnStatusUpdtQry.append("   processor_response_code = ?,   processor_trxn_status = ?,  t ");  
          trxnStatusUpdtQry.append(" trxn_status_code = ?, trxn_status = '%s'   WHERE  request_reference = ?   ");
          
          try{                 
                ps = cont.prepareStatement(String.format(trxnStatusUpdtQry.toString(), inStatusUpdate));
                ps =  this.setUpdtTrxnStatusParamsByReqId(ps, this); 
                done = (ps.executeUpdate() == 1);        
              
          }catch(Exception ex){
              ex.printStackTrace();
          }
         return  done;
    }
     
     
     
     
         
    private  boolean   updateCRPostStatus(Connection cont) {
          
          PreparedStatement ps = null;
          boolean done = false;
          StringBuilder    creditIncomeAccntQry  =  new  StringBuilder(200);   
                    
          creditIncomeAccntQry.append(" UPDATE   transaction_journal   SET   credit_posted = true,  ");
          creditIncomeAccntQry.append("  processor_response_code = ?,  processor_trxn_status = ?  ");   
          creditIncomeAccntQry.append("    trxn_post_date = CURRENT_DATE  ");     
          creditIncomeAccntQry.append("  WHERE  trxn_reference = ?   ");   
          
          try{                 
                ps = cont.prepareStatement(String.format(creditIncomeAccntQry.toString()));
                ps =  this.setUpdtCRStatusParams(ps, this); 
                done = (ps.executeUpdate() == 1);        
              
          }catch(Exception ex){
              ex.printStackTrace();
          }
         return  done;
    }
    
    
    
    
    
    
   private   boolean   updateDRPostStatus(Connection   cont) {
         
          PreparedStatement ps = null;
          boolean done = false;
          StringBuilder    updateDRPostStatusQry  =  new  StringBuilder(200);   
           
          updateDRPostStatusQry.append(" UPDATE   transaction_journal   SET  debit_posted = true,  "); 
          updateDRPostStatusQry.append("  debit_wallet_count_ref = ?,  trxn_post_date = CURRENT_DATE  ");     
          updateDRPostStatusQry.append("  WHERE  id = ?  "); 
         // updateDRPostStatusQry.append("    AND  trxn_reference = ? ");
         // updateDRPostStatusQry.append("   AND external_trxn_reference= =  ? ");    
          
          try{                         
                ps = cont.prepareStatement(String.format(updateDRPostStatusQry.toString()));
                ps =  this.setUpdtDRStatusParams(ps, this); 
                done = (ps.executeUpdate() == 1);  
                
          }catch(Exception ex){
              ex.printStackTrace();
          }
       return  done;
    }

    /**
     * @return the currency
     */
    public String getCurrency() {
        return currency;
    }

    /**
     * @return the currencyCode
     */
    public String getCurrencyCode() {
        return currencyCode;
    }

    /**
     * @return the country
     */
    public String getCountry() {
        return country;
    }

   
   

}