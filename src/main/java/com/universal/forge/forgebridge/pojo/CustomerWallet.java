/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.universal.forge.forgebridge.pojo;

  
import  com.universal.forge.forgebridge.dai.CustomerWalletInterface; 
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.CreateMerchCustomerWallet;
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
 

//import lombok.Data; 

/**
 *
 * @author bolaj
 */
//@Data
public class CustomerWallet extends CustomerWalletInterface    {
      
    public  long   id; 
     
    public String  partnerCode;
    
    public  long  customerId; 
     
    public String  customerRef;
    
    public String  mobileNo;
     
    public String  email;
    
    public String  address;
     
    public String  customerBVN;
     
    public  BigDecimal   currentBalance =  new  BigDecimal(0.00);
    
    public String  customerNIN;
    
    public  static String  walletProvider =  "POUCHII";
    
    public String  walletName;
    
    public String  walletNUBAN;
    
    public String  walletNumber;
    
    public int  kycLevel  = 1;
    
    public String  profileName;
    
    public String  firstName;
    
    public String  lastName;
    
    public String  middleName;
    
    public String  gender;
    
    public String  dateOfBirth;
    
    public String  currency;
    
     public String  currencyCode;
     
    public String  walletOpenDate;
    
    public String  walletOpenTime;
     
    public String  lastCreditDate;
      
    public String  lastCreditTime;
    
     public String  lastDebitDate;
    
    public String  lastDebitTime;
     
                  
    public  BigDecimal  totalCreditsTillDate =  new BigDecimal(0.00);
    
    public  BigDecimal  totalDebitsTillDate =   new BigDecimal(0.00); 
    
     
    public  CustomerWallet(){
        ;
    }
    
    
    public    CustomerWallet(CreateMerchCustomerWallet  inCreateCustWallet){
       firstName =  inCreateCustWallet.getFirstName();
       lastName =  inCreateCustWallet.getLastName();
       gender =  inCreateCustWallet.getGender();
       dateOfBirth =  inCreateCustWallet.getDateOfBirth();
        currency =  inCreateCustWallet.getCurrency();
        email = inCreateCustWallet.getEmailAddress();
        mobileNo = inCreateCustWallet.getMobileNumber();
        middleName = inCreateCustWallet.getLastName();
    }
    
 
    public  static   CustomerWallet    fetchCustWalletByRef(Connection conn, String  inCustReference){
        
             Statement stmt = null; 
             ResultSet rs = null;
             CustomerWallet   outCustWallet  =  null;
       
             StringBuilder    selectQuery  =  new  StringBuilder(200);
            selectQuery.append(" SELECT  id, company_id, profile_id, partner_code,  application_code,  ");
            selectQuery.append(" processor_node_id,  processor_node_ip, customer_id, customer_ref, customer_bvn,  ");
            selectQuery.append(" wallet_number, has_contributed_today, last_deposit_day_id, current_contribution_balance, ");
            selectQuery.append("   kyc_level, is_scheduled_contribute, wallet_balance, book_balance, is_active, ");
            selectQuery.append("   is_blocked, cached_in_memory, current_accrued_balance,  "); 
            selectQuery.append(" total_debits_today,  daily_transaction_limit, current_amount_liened,  ");  
            selectQuery.append(" wallet_open_date,  wallet_open_time, last_credit_date,  last_credit_time, "); 
            selectQuery.append(" last_debit_date,  last_debit_time, total_credits_till_date, total_debits_till_date,  "); 
            selectQuery.append(" restrict_payout_to_beneficiary,  restrict_payout_to_single_account, payout_bank_code,  "); 
            selectQuery.append(" payout_account_number,  payout_account_name, customer_nin,   ");
            selectQuery.append("  deposit_wallet_provider, deposit_wallet_number,  deposit_wallet_nuban,  deposit_wallet_name,  ");
            selectQuery.append(" deposit_wallet_nuban_name, payout_account_provider_same_as_deposit  ");
            selectQuery.append("  FROM  customer_wallets_native  WHERE   customer_ref =  '%s'"); 
                
            try{
                 stmt = conn.createStatement();
                 rs = stmt.executeQuery(String.format(selectQuery.toString(), inCustReference.trim()));
                 outCustWallet = mapCustRow(rs);
            
            }catch(Exception ex){
               ex.printStackTrace();
            }finally{
                 try{
                     rs.close();  rs = null;
                     stmt.close();  stmt = null;
                     selectQuery = null;
                 }catch(Exception ers){
                     ers.printStackTrace();
                 }
             }
        return  outCustWallet;
    }
      
      
   
    public   void    fetchCustomerWallet(Connection conn, String  selectCriteria){
        
             Statement stmt = null; 
             ResultSet rs = null;
       
             StringBuilder    selectQuery  =  new  StringBuilder(200);
            selectQuery.append(" SELECT  id, company_id, profile_id, partner_code,  application_code,  ");
            selectQuery.append(" processor_node_id,  processor_node_ip, customer_id, customer_ref, customer_bvn,  ");
            selectQuery.append(" wallet_number, has_contributed_today, last_deposit_day_id, current_contribution_balance, ");
            selectQuery.append("  kyc_level,  is_scheduled_contribute, wallet_balance, book_balance, is_active, ");
            selectQuery.append("   is_blocked, cached_in_memory, current_accrued_balance,  "); 
            selectQuery.append(" total_debits_today,  daily_transaction_limit, current_amount_liened,  ");   
            selectQuery.append(" wallet_open_date,  wallet_open_time, last_credit_date,  last_credit_time, "); 
            selectQuery.append(" last_debit_date,  last_debit_time, total_credits_till_date, total_debits_till_date,  "); 
            selectQuery.append(" restrict_payout_to_beneficiary,  restrict_payout_to_single_account, payout_bank_code,  "); 
            selectQuery.append(" payout_account_number,  payout_account_name, customer_nin,   ");
            selectQuery.append("  deposit_wallet_provider, deposit_wallet_number, deposit_wallet_nuban,  deposit_wallet_name, "); 
            selectQuery.append("  deposit_wallet_nuban_name,   payout_account_provider_same_as_deposit  ");
            selectQuery.append("  FROM  customer_wallets_native  WHERE ").append(selectCriteria); 
                
            try{
                 stmt = conn.createStatement();
                 rs = stmt.executeQuery(String.format(selectQuery.toString()));
                 this.mapRow(rs, this);
            
            }catch(Exception ex){
               ex.printStackTrace();
            }finally{
                 try{
                     rs.close();  rs = null;
                     stmt.close();  stmt = null;
                     selectQuery = null;
                 }catch(Exception ers){
                     ers.printStackTrace();
                 }
             }
    }
      
       


  public   CustomerWallet    fetchCustWallet(Connection conn, String  selectCriteria){
        
             Statement stmt = null; 
             ResultSet rs = null;
       
             StringBuilder    selectQuery  =  new  StringBuilder(200);
            selectQuery.append(" SELECT  id, company_id, profile_id, partner_code,  application_code,  ");
            selectQuery.append(" processor_node_id,  processor_node_ip, customer_id, customer_ref, customer_bvn,  ");
            selectQuery.append(" wallet_number, has_contributed_today, last_deposit_day_id, current_contribution_balance, ");
            selectQuery.append(" re_index, kyc_level, is_scheduled_contribute, wallet_balance, book_balance, is_active, ");
            selectQuery.append("   is_blocked, cached_in_memory, current_accrued_balance,  "); 
            selectQuery.append(" total_debits_today,  daily_transaction_limit, current_amount_liened,  ");  
            selectQuery.append(" wallet_open_date,  wallet_open_time, last_credit_date,  last_credit_time, "); 
            selectQuery.append(" last_debit_date,  last_debit_time, total_credits_till_date, total_debits_till_date,  "); 
            selectQuery.append(" restrict_payout_to_beneficiary,  restrict_payout_to_single_account, payout_bank_code,  "); 
            selectQuery.append(" payout_account_number,  payout_account_name, customer_nin,   ");
            selectQuery.append("  deposit_wallet_provider, deposit_wallet_number,  deposit_wallet_nuban,  deposit_wallet_name,  ");
            selectQuery.append(" deposit_wallet_nuban_name, payout_account_provider_same_as_deposit  ");
            selectQuery.append("  FROM  customer_wallets_native  WHERE ").append(selectCriteria); 
                
            try{
                 stmt = conn.createStatement();
                 rs = stmt.executeQuery(String.format(selectQuery.toString()));
                 this.mapRow(rs, this);
            
            }catch(Exception ex){
               ex.printStackTrace();
            }finally{
                 try{
                     rs.close();  rs = null;
                     stmt.close();  stmt = null;
                     selectQuery = null;
                 }catch(Exception ers){
                     ers.printStackTrace();
                 }
             }
        return  this;
    }
      
      
      
      
    
    
    public  static List<CustomerWallet>     fetchCustomerWallets(Connection conn, String   searchFilter){
           
             Statement stmt = null; 
             ResultSet rs = null;
             
             List<CustomerWallet>  outCustomerWallets =  null;
       
             StringBuilder    selectQuery  =  new  StringBuilder(200);
            selectQuery.append(" SELECT  id, company_id, profile_id, partner_code,  application_code,  ");
            selectQuery.append(" processor_node_id,  processor_node_ip, customer_id, customer_ref, customer_bvn,  ");
            selectQuery.append(" wallet_number, has_contributed_today, last_deposit_day_id, current_balance, ");
            selectQuery.append("   kyc_level, is_scheduled_contribute, wallet_balance, book_balance, is_active, ");
            selectQuery.append("   is_blocked, cached_in_memory, current_accrued_balance,  "); 
            selectQuery.append(" total_debits_today,  daily_transaction_limit, current_amount_liened,  ");  
            selectQuery.append(" wallet_open_date,  wallet_open_time, last_credit_date,  last_credit_time, "); 
            selectQuery.append(" last_debit_date,  last_debit_time, total_credits_till_date, total_debits_till_date,  "); 
            selectQuery.append(" restrict_payout_to_beneficiary,  restrict_payout_to_single_account, payout_bank_code,  "); 
            selectQuery.append(" payout_account_number,  payout_account_name, customer_nin,   ");
            selectQuery.append("  deposit_wallet_provider, deposit_wallet_number, deposit_wallet_nuban,  deposit_wallet_name, ");
            selectQuery.append(" deposit_wallet_nuban_name,   payout_account_provider_same_as_deposit  ");
            selectQuery.append("  FROM  customer_wallets_native  ").append(searchFilter); 
                
             
             try{
                 stmt = conn.createStatement();
                 rs = stmt.executeQuery(String.format(selectQuery.toString()));
                 outCustomerWallets  = CustomerWalletInterface.mapRows(rs);
            
            }catch(Exception ex){
               ex.printStackTrace();
            }finally{
                 try{
                     rs.close();  rs = null;
                     stmt.close();  stmt = null;
                     selectQuery = null;
                 }catch(Exception ers){
                     ers.printStackTrace();
                 }
             }
             
       return   outCustomerWallets;           
    }
      
    
    
    
  public   synchronized  boolean  createCustomerWallet(Connection   cont){
         
        PreparedStatement ps = null;
        boolean done = false;

        StringBuilder sqlInsertQry =  new StringBuilder(200);
        
        sqlInsertQry.append(" INSERT  INTO  customer_wallets_native  (company_id,  profile_id,  partner_code,  ");
        sqlInsertQry.append(" application_code,  processor_node_id,  processor_node_IP, customer_id, ");
        sqlInsertQry.append("   customer_ref, customer_bvn,  wallet_number, is_scheduled_contribute,  ");        
        sqlInsertQry.append(" restrict_payout_to_beneficiary,  restrict_payout_to_single_account, payout_bank_code,  "); 
        sqlInsertQry.append(" payout_account_number,  payout_account_name, customer_nin,  deposit_wallet_provider,  "); 
        sqlInsertQry.append(" deposit_wallet_number, deposit_wallet_name,  deposit_wallet_nuban,    ");
        sqlInsertQry.append("  deposit_wallet_nuban_name,    payout_account_provider_same_as_deposit)  ");
        sqlInsertQry.append("  VALUES ( ?,?,?,?,?,?,?,?,?,?, ?,?,?,?,?,?,?,?,?,?, ?,?,?)  ");
         
        try {
                 ps = cont.prepareStatement(sqlInsertQry.toString());
                 ps =  this.setCreateParams(ps, this); 
                done = (ps.executeUpdate() != -1);

        } catch (Exception e) {
            e.printStackTrace();

        } finally {
                try{   
                    if(ps != null){  ps.close(); ps = null;  }  
                     sqlInsertQry = null;   
                 }catch(Exception   e){   e.printStackTrace();  }
        }
     return done;

 }
    
    
     
  
   
   
     
  
  
  
  
   
}


