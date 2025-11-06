/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.universal.forge.forgebridge.dai;

import com.universal.forge.forgebridge.pojo.KycUpgrade; 
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author bolaj
 */
public   abstract   class KycUpgradeInterface {
    
     
     public     void     mapRow(ResultSet rs,   KycUpgrade   inKycUpgrade) {
           
        try{

            while(rs.next()){
     
                inKycUpgrade.id = rs.getLong("id");  
                inKycUpgrade.requestId = rs.getString("request_id");
                                
                inKycUpgrade.oldKycLevel = rs.getInt("old_kyc_level");        
                inKycUpgrade.newKycLevel = rs.getInt("new_kyc_level");
                inKycUpgrade.bvn = rs.getString("bvn");
                
                inKycUpgrade.documentLevel2Type = rs.getString("document_level2_type");
                inKycUpgrade.documentType = rs.getString("document_type");
                inKycUpgrade.documentNumber = rs.getString("document_number");
                inKycUpgrade.documentFileURL = rs.getString("document_file_url"); 
                
                inKycUpgrade.documentContentType = rs.getString("document_content_type"); 
                inKycUpgrade.documentIssueDate = rs.getString("document_issue_date");
                inKycUpgrade.documentExpiryDate = rs.getString("document_expiry_date");  
                
                inKycUpgrade.processorResponseCode = rs.getString("processor_response_code");
                inKycUpgrade.processorUpgradeStatus = rs.getString("processor_upgrade_status"); 
               
            }
            
        }catch(Exception ex){
            ex.printStackTrace();
        } 
    }
     
     
     
     
     
     public   static  List<KycUpgrade>     mapRows(ResultSet rs) {
           
         List<KycUpgrade>   kycUpgrades =  new ArrayList<> ();
         
        try{

            while(rs.next()){
                
                KycUpgrade   outKycUpgrade  =  new  KycUpgrade();
     
                outKycUpgrade.id = rs.getLong("id");  
                outKycUpgrade.requestId = rs.getString("request_id");
                                
                outKycUpgrade.oldKycLevel = rs.getInt("old_kyc_level");        
                outKycUpgrade.newKycLevel = rs.getInt("new_kyc_level");
                outKycUpgrade.bvn = rs.getString("bvn");
                
                outKycUpgrade.documentLevel2Type = rs.getString("document_level2_type");
                outKycUpgrade.documentType = rs.getString("document_type");
                outKycUpgrade.documentNumber = rs.getString("document_number");
                outKycUpgrade.documentFileURL = rs.getString("document_file_url"); 
                
                outKycUpgrade.documentContentType = rs.getString("document_content_type"); 
                outKycUpgrade.documentIssueDate = rs.getString("document_issue_date");
                outKycUpgrade.documentExpiryDate = rs.getString("document_expiry_date"); 
                
                outKycUpgrade.processorResponseCode = rs.getString("processor_response_code");
                outKycUpgrade.processorUpgradeStatus = rs.getString("processor_upgrade_status"); 
                
                kycUpgrades.add(outKycUpgrade);
               
            }
            
        }catch(Exception ex){
            ex.printStackTrace();
        } 
       return  kycUpgrades;
     }
    
     
      
    
   public     PreparedStatement    setCreateParams(PreparedStatement ps,  KycUpgrade   kycUpgrade) {
           
        try{
             
              ps.setString(1,   kycUpgrade.requestId);                
              ps.setInt(2,   kycUpgrade.oldKycLevel);              
              ps.setInt(3,   kycUpgrade.newKycLevel);
              ps.setString(4,   kycUpgrade.bvn);        
              ps.setString(5,   kycUpgrade.documentLevel2Type); 

              ps.setString(6,   kycUpgrade.documentType);
              ps.setString(7,   kycUpgrade.documentNumber);
              ps.setString(8,   kycUpgrade.documentFileURL); 
              
              ps.setString(9,   kycUpgrade.documentContentType);
              ps.setString(10,   kycUpgrade.documentIssueDate);
              ps.setString(11,   kycUpgrade.documentExpiryDate); 
       
        }catch(Exception ex){
            ex.printStackTrace();
        }
       return  ps;
    }
   
   
   
   
       public     PreparedStatement    setUpgradeStatusParams(PreparedStatement ps,  KycUpgrade   kycUpgrade) {
           
        try{
             
              ps.setString(1,   kycUpgrade.requestId);             
              ps.setString(2,   kycUpgrade.processorResponseCode);
              ps.setString(3,   kycUpgrade.processorUpgradeStatus); 
       
        }catch(Exception ex){
            ex.printStackTrace();
        }
       return  ps;
    }
   
       
       
       
       
   
}


