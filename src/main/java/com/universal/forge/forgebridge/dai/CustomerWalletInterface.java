/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.universal.forge.forgebridge.dai;

import com.universal.forge.forgebridge.pojo.CustomerWallet; 
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author bolaj
 */
public  abstract   class CustomerWalletInterface   {
    
     
    
    public   static  CustomerWallet     mapCustRow(ResultSet rs) {
          
         CustomerWallet   outCustomerWallet  =  new   CustomerWallet();
         
        try{

             while(rs.next()){
                 
                outCustomerWallet.id = rs.getLong("id"); 
                outCustomerWallet.partnerCode = rs.getString("partner_code");   
                outCustomerWallet.customerId = rs.getLong("customer_id");
                outCustomerWallet.customerRef = rs.getString("customer_ref");
                
                outCustomerWallet.customerBVN = rs.getString("customer_bvn");
                outCustomerWallet.walletNumber = rs.getString("wallet_number"); 
                
                outCustomerWallet.profileName = rs.getString("profile_name"); 
                outCustomerWallet.kycLevel = rs.getInt("kyc_level");
                
                outCustomerWallet.mobileNo = rs.getString("mobile_no");
                outCustomerWallet.email = rs.getString("email");
                outCustomerWallet.address = rs.getString("address");
                
                outCustomerWallet.currentBalance = rs.getBigDecimal("current_balance"); 
                           
                outCustomerWallet.walletOpenDate = rs.getString("wallet_open_date");
                outCustomerWallet.walletOpenTime = rs.getString("wallet_open_time");
                outCustomerWallet.lastCreditDate = rs.getString("last_credit_date");
                outCustomerWallet.lastCreditTime = rs.getString("last_credit_time");
                outCustomerWallet.lastDebitDate = rs.getString("last_debit_date");
                outCustomerWallet.lastDebitTime = rs.getString("last_debit_time");
                                
                outCustomerWallet.totalCreditsTillDate = rs.getBigDecimal("total_credits_till_date");
                outCustomerWallet.totalDebitsTillDate = rs.getBigDecimal("total_debits_till_date"); 
                outCustomerWallet.customerNIN = rs.getString("customer_nin");
                
                outCustomerWallet.walletProvider = rs.getString("wallet_provider"); 
                outCustomerWallet.walletNUBAN = rs.getString("wallet_nuban"); 
                               
             }
        }catch(Exception ex){
            ex.printStackTrace();
        } 
      return  outCustomerWallet;
    }
     
     
    
     public     void     mapRow(ResultSet rs,   CustomerWallet   inCustomerWallet) {
           
        try{

             while(rs.next()){
                 
                inCustomerWallet.id = rs.getLong("id"); 
                inCustomerWallet.partnerCode = rs.getString("partner_code");   
                inCustomerWallet.customerId = rs.getLong("customer_id");
                inCustomerWallet.customerRef = rs.getString("customer_ref");
                
                inCustomerWallet.customerBVN = rs.getString("customer_bvn");
                inCustomerWallet.walletNumber = rs.getString("wallet_number"); 
                
                inCustomerWallet.profileName = rs.getString("profile_name"); 
                inCustomerWallet.kycLevel = rs.getInt("kyc_level");
                
                inCustomerWallet.mobileNo = rs.getString("mobile_no");
                inCustomerWallet.email = rs.getString("email");
                inCustomerWallet.address = rs.getString("address");
                
                inCustomerWallet.currentBalance = rs.getBigDecimal("current_balance"); 
                           
                inCustomerWallet.walletOpenDate = rs.getString("wallet_open_date");
                inCustomerWallet.walletOpenTime = rs.getString("wallet_open_time");
                inCustomerWallet.lastCreditDate = rs.getString("last_credit_date");
                inCustomerWallet.lastCreditTime = rs.getString("last_credit_time");
                inCustomerWallet.lastDebitDate = rs.getString("last_debit_date");
                inCustomerWallet.lastDebitTime = rs.getString("last_debit_time");
                                
                inCustomerWallet.totalCreditsTillDate = rs.getBigDecimal("total_credits_till_date");
                inCustomerWallet.totalDebitsTillDate = rs.getBigDecimal("total_debits_till_date"); 
                inCustomerWallet.customerNIN = rs.getString("customer_nin");
                
                inCustomerWallet.walletProvider = rs.getString("wallet_provider"); 
                inCustomerWallet.walletNUBAN = rs.getString("wallet_nuban"); 
                               
             }
        }catch(Exception ex){
            ex.printStackTrace();
        } 
    }
     
     
     
      
    
    
    
   public   static  List<CustomerWallet>     mapRows(ResultSet rs) {
          
        List<CustomerWallet>   customerWallets =  new ArrayList<> ();
       
        try{
             while(rs.next()){
                
                CustomerWallet  customerWallet =  new CustomerWallet();
               
                customerWallet.id = rs.getLong("id"); 
                customerWallet.partnerCode = rs.getString("partner_code");   
                customerWallet.customerId = rs.getLong("customer_id");
                customerWallet.customerRef = rs.getString("customer_ref");
                
                customerWallet.customerBVN = rs.getString("customer_bvn");
                customerWallet.walletNumber = rs.getString("wallet_number"); 
                
                customerWallet.profileName = rs.getString("profile_name"); 
                customerWallet.kycLevel = rs.getInt("kyc_level");
                
                customerWallet.mobileNo = rs.getString("mobile_no");
                customerWallet.email = rs.getString("email");
                customerWallet.address = rs.getString("address");
                
                customerWallet.currentBalance = rs.getBigDecimal("current_balance"); 
                           
                customerWallet.walletOpenDate = rs.getString("wallet_open_date");
                customerWallet.walletOpenTime = rs.getString("wallet_open_time");
                customerWallet.lastCreditDate = rs.getString("last_credit_date");
                customerWallet.lastCreditTime = rs.getString("last_credit_time");
                customerWallet.lastDebitDate = rs.getString("last_debit_date");
                customerWallet.lastDebitTime = rs.getString("last_debit_time");
                                
                customerWallet.totalCreditsTillDate = rs.getBigDecimal("total_credits_till_date");
                customerWallet.totalDebitsTillDate = rs.getBigDecimal("total_debits_till_date"); 
                customerWallet.customerNIN = rs.getString("customer_nin");
                
                customerWallet.walletProvider = rs.getString("wallet_provider"); 
                customerWallet.walletNUBAN = rs.getString("wallet_nuban"); 
                                  
                customerWallets.add(customerWallet);
              }
        }catch(Exception ex){
            ex.printStackTrace();
        }
       return  customerWallets;
    }
    
     
    
    
   public     PreparedStatement    setCreateParams(PreparedStatement ps,  CustomerWallet  inCustomerWallet) {
           
        try{
                
                ps.setLong(1, inCustomerWallet.customerId); 
                ps.setString(2, inCustomerWallet.partnerCode);  
                ps.setString(4, inCustomerWallet.customerRef);
                ps.setString(5, inCustomerWallet.customerBVN);  
                
                ps.setString(6, inCustomerWallet.walletNumber);
                ps.setString(7, inCustomerWallet.profileName);
                ps.setInt(8, inCustomerWallet.kycLevel);
                ps.setString(9, inCustomerWallet.mobileNo);
                ps.setString(10, inCustomerWallet.email);
                ps.setString(11, inCustomerWallet.address); 
                ps.setString(12, inCustomerWallet.customerNIN);
                
                ps.setString(13, inCustomerWallet.walletProvider);  
                ps.setString(14, inCustomerWallet.walletNUBAN);                  
            
        }catch(Exception ex){
            ex.printStackTrace();
        }
       return  ps;
    }
   
   
   
   
   
   
   public     PreparedStatement   setUpdateNUBANParams(PreparedStatement ps,  CustomerWallet  inCustomerWallet) {
           
        try{
                
                ps.setLong(1, inCustomerWallet.customerId); 
                ps.setString(2, inCustomerWallet.partnerCode); 
                ps.setString(3, inCustomerWallet.walletNumber);   
                ps.setString(4, inCustomerWallet.walletNUBAN);                  
            
        }catch(Exception ex){
            ex.printStackTrace();
        }
       return  ps;
    }
   
   
  
   
   
   
   
}




