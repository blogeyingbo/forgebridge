/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.universal.forge.forgebridge.dai;

 
import com.universal.forge.forgebridge.pojo.TransactionJournal; 
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author bolaj
 */
public  abstract   class TransactionJournalInterface {
    
    
    
     public     void     mapRow(ResultSet rs,   TransactionJournal   inTrxnJournal) {
           
        try{

            while(rs.next()){
                 
                inTrxnJournal.id = rs.getLong("id"); 
                inTrxnJournal.trxnType = rs.getString("trxn_type"); 
                inTrxnJournal.requestId = rs.getString("request_id");
                                
                inTrxnJournal.trxnReference = rs.getString("trxn_reference");        
                inTrxnJournal.externalTrxnReference = rs.getString("external_trxn_reference");
                inTrxnJournal.sourceCustomerRef = rs.getString("source_customer_reference");
                
                inTrxnJournal.walletProvider = rs.getString("wallet_provider");
                inTrxnJournal.debitWalletId = rs.getLong("debit_wallet_id"); 
                inTrxnJournal.debitWalletType = rs.getString("debit_wallet_type");
                inTrxnJournal.debitWalletNumber = rs.getString("debit_wallet_number");
                inTrxnJournal.debitWalletProfileName = rs.getString("debit_wallet_profile_name");
                inTrxnJournal.debitWalletConfirmed = rs.getBoolean("debit_wallet_confirmed");
                
                inTrxnJournal.creditWalletType = rs.getString("credit_wallet_type"); 
                inTrxnJournal.creditWalletNumber = rs.getString("credit_wallet_number");
                inTrxnJournal.creditWalletProfileName = rs.getString("credit_wallet_profile_name");
                inTrxnJournal.creditWalletConfirmed = rs.getBoolean("credit_wallet_confirmed");
                 
                inTrxnJournal.trxnAmount = rs.getBigDecimal("trxn_amount");
                inTrxnJournal.totalCharges = rs.getBigDecimal("total_charges");
                
                inTrxnJournal.processorResponseCode = rs.getString("processor_response_code");
                inTrxnJournal.processorTrxnStatus = rs.getString("processor_trxn_status"); 
                inTrxnJournal.beneficiaryDevice = rs.getString("beneficiary_device");  
                inTrxnJournal.beneficiaryDeviceNumber = rs.getString("beneficiary_device_number");  
                inTrxnJournal.beneficiaryDeviceToken = rs.getString("beneficiary_device_token");  
                
                inTrxnJournal.trxnPostDate = rs.getString("trxn_post_date");
                inTrxnJournal.trxnPostTime = rs.getString("trxn_post_time");
                
                inTrxnJournal.trxnStatusCode = rs.getString("trxn_status_code");      
                inTrxnJournal.systemGeneratedComment = rs.getString("system_generated_comment");
                inTrxnJournal.userNarration = rs.getString("user_narration"); 
               
            }
            
        }catch(Exception ex){
            ex.printStackTrace();
        } 
    }
     
     
     
      
   
   public   static  List<TransactionJournal>     mapRows(ResultSet rs) {
          
        List<TransactionJournal>   trxnJournals =  new ArrayList<> ();
       
        try{
              while(rs.next()){
                
                TransactionJournal  trxnJournal =  new TransactionJournal();
                
                trxnJournal.id = rs.getLong("id"); 
                trxnJournal.trxnType = rs.getString("trxn_type"); 
                trxnJournal.requestId = rs.getString("request_id"); 
                
                trxnJournal.trxnReference = rs.getString("trxn_reference");        
                trxnJournal.externalTrxnReference = rs.getString("external_trxn_reference");
                trxnJournal.sourceCustomerRef = rs.getString("source_customer_reference");
                
                trxnJournal.walletProvider = rs.getString("wallet_provider");  
                trxnJournal.debitWalletId = rs.getLong("debit_wallet_id"); 
                trxnJournal.debitWalletType = rs.getString("debit_wallet_type");
                trxnJournal.debitWalletNumber = rs.getString("debit_wallet_number");
                trxnJournal.debitWalletProfileName = rs.getString("debit_wallet_profile_name");
                trxnJournal.debitWalletConfirmed = rs.getBoolean("debit_wallet_confirmed");
                
                trxnJournal.creditWalletType = rs.getString("credit_wallet_type"); 
                trxnJournal.creditWalletNumber = rs.getString("credit_wallet_number");
                trxnJournal.creditWalletProfileName = rs.getString("credit_wallet_profile_name");
                trxnJournal.creditWalletConfirmed = rs.getBoolean("credit_wallet_confirmed");
                
                trxnJournal.trxnAmount = rs.getBigDecimal("trxn_amount");
                trxnJournal.totalCharges = rs.getBigDecimal("total_charges");
                
                trxnJournal.processorResponseCode = rs.getString("processor_response_code");
                trxnJournal.processorTrxnStatus = rs.getString("processor_trxn_status"); 
                trxnJournal.beneficiaryDevice = rs.getString("beneficiary_device");  
                trxnJournal.beneficiaryDeviceNumber = rs.getString("beneficiary_device_number");  
                trxnJournal.beneficiaryDeviceToken = rs.getString("beneficiary_device_token");  
                
                trxnJournal.trxnPostDate = rs.getString("trxn_post_date");
                trxnJournal.trxnPostTime = rs.getString("trxn_post_time");
                
                trxnJournal.trxnStatusCode = rs.getString("trxn_status_code");   
                trxnJournal.systemGeneratedComment = rs.getString("system_generated_comment");
                trxnJournal.userNarration = rs.getString("user_narration"); 
                
                trxnJournals.add(trxnJournal);
              }
        }catch(Exception ex){
            ex.printStackTrace();
        }
       return  trxnJournals;
    }
    
     
 
         
    
    
    
   public     PreparedStatement    setCreateParams(PreparedStatement ps,  TransactionJournal  trxnJournal) {
          
        
        try{
             
              ps.setString(1,   trxnJournal.trxnType);                
              ps.setString(2,   trxnJournal.partnerCode);
              
              ps.setString(3,   trxnJournal.requestId);
              ps.setString(4,   trxnJournal.trxnReference.trim());        
              ps.setString(5,   trxnJournal.externalTrxnReference.trim()); 
              
              ps.setString(6,   trxnJournal.sourceCustomerRef.trim()); 
              ps.setLong(7,   trxnJournal.debitWalletId);
              
              ps.setString(8,   trxnJournal.debitWalletType);
              ps.setString(9,   trxnJournal.debitWalletNumber);
              ps.setString(10,   trxnJournal.debitWalletProfileName);
              ps.setBoolean(11,   trxnJournal.debitWalletConfirmed);
              
              ps.setString(12,   trxnJournal.creditWalletType);
              ps.setString(13,   trxnJournal.creditWalletNumber);
              ps.setString(14,   trxnJournal.creditWalletProfileName);
              ps.setBoolean(15,   trxnJournal.creditWalletConfirmed);
               
              ps.setBigDecimal(16,  trxnJournal.trxnAmount);
              ps.setBigDecimal(17,  trxnJournal.totalCharges); 
              ps.setBigDecimal(18,  trxnJournal.totalDebitAmount);
              ps.setBigDecimal(19,  trxnJournal.totalCreditAmount); 
              
              ps.setString(20,   trxnJournal.systemGeneratedComment);
              ps.setString(21,     trxnJournal.userNarration); 
              ps.setString(22,     trxnJournal.getCountry()); 
       
        }catch(Exception ex){
            ex.printStackTrace();
        }
       return  ps;
    }
   
   
   
   
   
    
    
     protected     PreparedStatement    setCreditParams(PreparedStatement ps, TransactionJournal    inTrxnJournal) {
          
        try{ 
             
               ps.setBigDecimal(1, inTrxnJournal.totalCreditAmount); 
               ps.setBigDecimal(2, inTrxnJournal.totalCreditAmount);
                ps.setBigDecimal(3, inTrxnJournal.totalCreditAmount); 
                      
        }catch(Exception ex){
            ex.printStackTrace();
        }
       return  ps;
    }
   
     
     
    
    
   protected       PreparedStatement    setDebitParams(PreparedStatement ps,  TransactionJournal    inTrxnJournal) {
          
        try{ 
            
               ps.setLong(1, inTrxnJournal.debitWalletId);
               ps.setString(2, inTrxnJournal.debitWalletNumber);
               ps.setBigDecimal(3, inTrxnJournal.totalDebitAmount);
             //  ps.setString(4, inTrxnJournal.trxnReference); 
              // ps.setString(5, inTrxnJournal.externalTrxnReference);  
                      
        }catch(Exception ex){
            ex.printStackTrace();
        }
       return  ps;
    }
   
   
   
   
   protected   PreparedStatement    setUpdtTrxnStatusParams(PreparedStatement ps,  TransactionJournal    inTrxnJournal) {
          
        try{ 
             
               ps.setString(1, inTrxnJournal.processorResponseCode);
               ps.setString(2, inTrxnJournal.processorTrxnStatus); 
               ps.setString(3, inTrxnJournal.trxnStatusCode); 
               ps.setString(4, inTrxnJournal.trxnReference.trim());    
                      
        }catch(Exception ex){
            ex.printStackTrace();
        }
       return  ps;
    }
   
   
   
   protected   PreparedStatement    setUpdtTrxnStatusParamsByReqId(PreparedStatement ps,  TransactionJournal    inTrxnJournal) {
          
        try{ 
             
               ps.setString(1, inTrxnJournal.trxnReference);
               ps.setString(2, inTrxnJournal.processorResponseCode);
               ps.setString(3, inTrxnJournal.processorTrxnStatus); 
               ps.setString(4, inTrxnJournal.trxnStatusCode); 
               ps.setString(5, inTrxnJournal.requestId.trim());    
                      
        }catch(Exception ex){
            ex.printStackTrace();
        }
       return  ps;
    }
   
   
   
   
    protected       PreparedStatement    setUpdtTrxnWAccntParams(PreparedStatement ps,  TransactionJournal    inTrxnJournal) {
          
        try{ 
            
               ps.setLong(1, inTrxnJournal.debitWalletId);
               ps.setLong(2, inTrxnJournal.creditWalletId);
               ps.setLong(3, inTrxnJournal.id); 
               ps.setString(4, inTrxnJournal.trxnReference.trim()); 
               ps.setString(5, inTrxnJournal.externalTrxnReference.trim());  
                      
        }catch(Exception ex){
            ex.printStackTrace();
        }
       return  ps;
    }
    
    
    
    protected   PreparedStatement    setUpdtCRStatusParams(PreparedStatement ps,  TransactionJournal    inTrxnJournal) {
          
        try{ 
             
               ps.setString(1, inTrxnJournal.processorResponseCode);
               ps.setString(2, inTrxnJournal.processorTrxnStatus); 
               ps.setLong(3, inTrxnJournal.creditWalletCountRef); 
               ps.setString(4, inTrxnJournal.trxnReference.trim()); 
            //   ps.setString(4, inTrxnJournal.externalTrxnReference.trim());  
                      
        }catch(Exception ex){
            ex.printStackTrace();
        }
       return  ps;
    }
     
     
     
     
   protected       PreparedStatement    setUpdtDRStatusParams(PreparedStatement ps,  TransactionJournal    inTrxnJournal) {
          
        try{ 
             
               ps.setLong(1, inTrxnJournal.debitWalletCountRef);
               ps.setLong(2, inTrxnJournal.id); 
             //  ps.setString(3, inTrxnJournal.trxnReference.trim()); 
             //  ps.setString(4, inTrxnJournal.externalTrxnReference.trim());  
                      
        }catch(Exception ex){
            ex.printStackTrace();
        }
       return  ps;
    }
             
             
}
