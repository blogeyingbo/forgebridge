/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.universal.forge.forgebridge.dai;

import com.universal.forge.forgebridge.pojo.MerchantWallet; 
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author bolaj
 */
public  abstract   class   MerchantWalletInterface   {
    
     
    
    
    public   static   MerchantWallet     mapMerchRow(ResultSet rs) {
          
        MerchantWallet   outMerchantWallet  =  new   MerchantWallet();
         
        try{

             while(rs.next()){
                 
                outMerchantWallet.id = rs.getLong("id"); 
                outMerchantWallet.partnerCode = rs.getString("partner_code");   
                outMerchantWallet.customerId = rs.getLong("customer_id");
                outMerchantWallet.customerRef = rs.getString("customer_ref");
                
                outMerchantWallet.customerBVN = rs.getString("customer_bvn");
                outMerchantWallet.walletNumber = rs.getString("wallet_number"); 
                
                outMerchantWallet.profileName = rs.getString("profile_name"); 
                outMerchantWallet.kycLevel = rs.getInt("kyc_level");
                
                outMerchantWallet.mobileNo = rs.getString("mobile_no");
                outMerchantWallet.email = rs.getString("email");
                outMerchantWallet.address = rs.getString("address");
                
                outMerchantWallet.currentBalance = rs.getBigDecimal("current_balance"); 
                           
                outMerchantWallet.walletOpenDate = rs.getString("wallet_open_date");
                outMerchantWallet.walletOpenTime = rs.getString("wallet_open_time");
                outMerchantWallet.lastCreditDate = rs.getString("last_credit_date");
                outMerchantWallet.lastCreditTime = rs.getString("last_credit_time");
                outMerchantWallet.lastDebitDate = rs.getString("last_debit_date");
                outMerchantWallet.lastDebitTime = rs.getString("last_debit_time");
                                
                outMerchantWallet.totalCreditsTillDate = rs.getBigDecimal("total_credits_till_date");
                outMerchantWallet.totalDebitsTillDate = rs.getBigDecimal("total_debits_till_date"); 
                outMerchantWallet.customerNIN = rs.getString("customer_nin");
                
                outMerchantWallet.walletProvider = rs.getString("wallet_provider"); 
                outMerchantWallet.walletNUBAN = rs.getString("wallet_nuban"); 
                               
             }
        }catch(Exception ex){
            ex.printStackTrace();
        } 
      return  outMerchantWallet;
    }
     
     
    
     public     void     mapRow(ResultSet rs,   MerchantWallet   inMerchantWallet) {
           
        try{

             while(rs.next()){
                 
                inMerchantWallet.id = rs.getLong("id"); 
                inMerchantWallet.partnerCode = rs.getString("partner_code");   
                inMerchantWallet.customerId = rs.getLong("customer_id");
                inMerchantWallet.customerRef = rs.getString("customer_ref");
                
                inMerchantWallet.customerBVN = rs.getString("customer_bvn");
                inMerchantWallet.walletNumber = rs.getString("wallet_number"); 
                
                inMerchantWallet.profileName = rs.getString("profile_name"); 
                inMerchantWallet.kycLevel = rs.getInt("kyc_level");
                
                inMerchantWallet.mobileNo = rs.getString("mobile_no");
                inMerchantWallet.email = rs.getString("email");
                inMerchantWallet.address = rs.getString("address");
                
                inMerchantWallet.currentBalance = rs.getBigDecimal("current_balance"); 
                           
                inMerchantWallet.walletOpenDate = rs.getString("wallet_open_date");
                inMerchantWallet.walletOpenTime = rs.getString("wallet_open_time");
                inMerchantWallet.lastCreditDate = rs.getString("last_credit_date");
                inMerchantWallet.lastCreditTime = rs.getString("last_credit_time");
                inMerchantWallet.lastDebitDate = rs.getString("last_debit_date");
                inMerchantWallet.lastDebitTime = rs.getString("last_debit_time");
                                
                inMerchantWallet.totalCreditsTillDate = rs.getBigDecimal("total_credits_till_date");
                inMerchantWallet.totalDebitsTillDate = rs.getBigDecimal("total_debits_till_date"); 
                inMerchantWallet.customerNIN = rs.getString("customer_nin");
                
                inMerchantWallet.walletProvider = rs.getString("wallet_provider"); 
                inMerchantWallet.walletNUBAN = rs.getString("wallet_nuban"); 
                               
             }
        }catch(Exception ex){
            ex.printStackTrace();
        } 
    }
     
     
     
      
    
    
    
   public   static  List<MerchantWallet>     mapRows(ResultSet rs) {
          
        List<MerchantWallet>   merchantWallets =  new ArrayList<> ();
       
        try{
             while(rs.next()){
                
                MerchantWallet  merchantWallet =  new MerchantWallet();
               
                merchantWallet.id = rs.getLong("id"); 
                merchantWallet.partnerCode = rs.getString("partner_code");   
                merchantWallet.customerId = rs.getLong("customer_id");
                merchantWallet.customerRef = rs.getString("customer_ref");
                
                merchantWallet.customerBVN = rs.getString("customer_bvn");
                merchantWallet.walletNumber = rs.getString("wallet_number"); 
                
                merchantWallet.profileName = rs.getString("profile_name"); 
                merchantWallet.kycLevel = rs.getInt("kyc_level");
                
                merchantWallet.mobileNo = rs.getString("mobile_no");
                merchantWallet.email = rs.getString("email");
                merchantWallet.address = rs.getString("address");
                
                merchantWallet.currentBalance = rs.getBigDecimal("current_balance"); 
                           
                merchantWallet.walletOpenDate = rs.getString("wallet_open_date");
                merchantWallet.walletOpenTime = rs.getString("wallet_open_time");
                merchantWallet.lastCreditDate = rs.getString("last_credit_date");
                merchantWallet.lastCreditTime = rs.getString("last_credit_time");
                merchantWallet.lastDebitDate = rs.getString("last_debit_date");
                merchantWallet.lastDebitTime = rs.getString("last_debit_time");
                                
                merchantWallet.totalCreditsTillDate = rs.getBigDecimal("total_credits_till_date");
                merchantWallet.totalDebitsTillDate = rs.getBigDecimal("total_debits_till_date"); 
                merchantWallet.customerNIN = rs.getString("customer_nin");
                
                merchantWallet.walletProvider = rs.getString("wallet_provider"); 
                merchantWallet.walletNUBAN = rs.getString("wallet_nuban"); 
                                  
                merchantWallets.add(merchantWallet);
              }
        }catch(Exception ex){
            ex.printStackTrace();
        }
       return  merchantWallets;
    }
    
     
   
   
    
    
   public     PreparedStatement    setCreateParams(PreparedStatement ps,   MerchantWallet  inMerchantWallet) {
           
        try{
                
                ps.setLong(1, inMerchantWallet.customerId); 
                ps.setString(2, inMerchantWallet.partnerCode);  
                ps.setString(4, inMerchantWallet.customerRef);
                ps.setString(5, inMerchantWallet.customerBVN);  
                
                ps.setString(6, inMerchantWallet.walletNumber);
                ps.setString(7, inMerchantWallet.profileName);
                ps.setInt(8, inMerchantWallet.kycLevel);
                ps.setString(9, inMerchantWallet.mobileNo);
                ps.setString(10, inMerchantWallet.email);
                ps.setString(11, inMerchantWallet.address); 
                ps.setString(12, inMerchantWallet.customerNIN);
                
                ps.setString(13, inMerchantWallet.walletProvider);  
                ps.setString(14, inMerchantWallet.walletNUBAN);                  
            
        }catch(Exception ex){
            ex.printStackTrace();
        }
       return  ps;
    }
   
   
   
   
   
   
   public     PreparedStatement   setUpdateNUBANParams(PreparedStatement ps,  MerchantWallet  inMerchantWallet) {
           
        try{
                
                ps.setLong(1, inMerchantWallet.customerId); 
                ps.setString(2, inMerchantWallet.partnerCode); 
                ps.setString(3, inMerchantWallet.walletNumber);   
                ps.setString(4, inMerchantWallet.walletNUBAN);                  
            
        }catch(Exception ex){
            ex.printStackTrace();
        }
       return  ps;
    }
   
   
  
   
   
   
   
}




