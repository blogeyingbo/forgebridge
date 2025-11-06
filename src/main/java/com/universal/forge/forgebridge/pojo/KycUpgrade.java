/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.universal.forge.forgebridge.pojo;

import com.universal.forge.forgebridge.dai.KycUpgradeInterface; 
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.DynamicKYCLevel3Upgrade;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.UpgradeToKYCLevel2;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.UpgradeToKYCLevel3;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.List;

/**
 *
 * @author bolaj
 */
public class KycUpgrade  extends  KycUpgradeInterface  {
    
    public  long  id =  -1;
    public  String  requestId;
    public  int    oldKycLevel  = 1;
    public  int    newKycLevel  = 1;
    public  String  bvn;
    public  String  documentLevel2Type;
    public  String  documentType;
    public  String  documentNumber;
    public  String  documentFileURL;
    
    public  String  documentContentType;
    public  String  documentIssueDate;
    public  String  documentExpiryDate;
    
    public  String  processorResponseCode;
    public  String  processorUpgradeStatus;
    
    
    public  KycUpgrade(){
        
    }
    
    
    public  KycUpgrade(int  inNewUpgradeLevel,   DynamicKYCLevel3Upgrade  inDynamicKYCLevel3){
        requestId  =  inDynamicKYCLevel3.getRequestId();
        oldKycLevel  =  1;
        newKycLevel  =  3;
        bvn =  inDynamicKYCLevel3.getBvn();
        documentLevel2Type =  inDynamicKYCLevel3.getIdType();
        documentType =  inDynamicKYCLevel3.getKyc3DocumentType();
        documentNumber =  inDynamicKYCLevel3.getKyc3DocumentNumber();
        documentFileURL =  inDynamicKYCLevel3.getKyc3DocumentFile();
    
        documentContentType =  inDynamicKYCLevel3.getKyc3DocumentContentType();
        documentIssueDate =  inDynamicKYCLevel3.getKyc3DocumentIssuedDate();
        documentExpiryDate =  "-";
   }
    
    
    
    
     public  KycUpgrade(int  inNewUpgradeLevel,   UpgradeToKYCLevel2  inUpgradeToKYCLevel2){
        requestId  =  inUpgradeToKYCLevel2.getRequestId();
        oldKycLevel  =  1;
        newKycLevel  =  2;
        bvn =  inUpgradeToKYCLevel2.getBvn();
        documentLevel2Type =  inUpgradeToKYCLevel2.getIdType();
        documentType =  inUpgradeToKYCLevel2.getIdType();
        documentNumber =  inUpgradeToKYCLevel2.getDocumentNumber();
        documentFileURL =  inUpgradeToKYCLevel2.getDocumentFile();
    
        documentContentType =  inUpgradeToKYCLevel2.getDocumentContentType();
        documentIssueDate =  "-";
        documentExpiryDate =  "-";
   }
     
     
     
     
     
      public  KycUpgrade(int  inNewUpgradeLevel,   UpgradeToKYCLevel3  inUpgradeToKYCLevel3){
        requestId  =  inUpgradeToKYCLevel3.getRequestId();
        oldKycLevel  =  2;
        newKycLevel  =  3;
        bvn =  "-";
        documentLevel2Type =  "-";
        documentType =  inUpgradeToKYCLevel3.getKycDocumentType();
        documentNumber =  inUpgradeToKYCLevel3.getDocumentNumber();
        documentFileURL =  inUpgradeToKYCLevel3.getDocumentFile();
    
        documentContentType =  inUpgradeToKYCLevel3.getDocumentContentType();
        documentIssueDate =  inUpgradeToKYCLevel3.getIssuedDate();
        documentExpiryDate =  "-";
   }
    
    
    
    
    
   public    KycUpgrade    fetchKycUpgrade(Connection conn,  long  inId){
        
       Statement stmt = null; 
       ResultSet rs = null; 
           
       try {
           
           StringBuilder    sqlSelectQry  =  new  StringBuilder(200);
           sqlSelectQry.append("  SELECT  id,  request_id, old_kyc_level, new_kyc_level,  bvn, ");
            sqlSelectQry.append("  document_level2_type, document_type, document_number, document_file_url,  ");
            sqlSelectQry.append(" document_content_type, document_issue_date,  document_expiry_date,  ");  
            sqlSelectQry.append(" processor_response_code, processor_upgrade_status   "); 
            sqlSelectQry.append("    FROM   kyc_upgrade_requests   WHERE  id = %d ");   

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
    
      
      
  
   
  public   static  List<KycUpgrade>    fetchKycUpgrades(Connection conn){
        
       Statement stmt = null; 
       ResultSet rs = null;
       List<KycUpgrade>    kycUpgrades  =  null;
           
       try {
        
            StringBuilder    sqlSelectQry  =  new  StringBuilder(200);
            sqlSelectQry.append("  SELECT id,  request_id, old_kyc_level, new_kyc_level,  bvn, ");
            sqlSelectQry.append("  document_level2_type, document_type, document_number, document_file_url,  ");
            sqlSelectQry.append(" document_content_type, document_issue_date,  document_expiry_date,  "); 
            sqlSelectQry.append("  processor_response_code, processor_upgrade_status  FROM   kyc_upgrade_requests  ");   

            stmt = conn.createStatement();
            rs = stmt.executeQuery(sqlSelectQry.toString());
            kycUpgrades =   KycUpgradeInterface.mapRows(rs);
      
    } catch (Exception e) {
            e.printStackTrace();

        } finally {
               try{   
                    if(stmt != null){  stmt.close(); stmt = null;  }   
                   if(rs != null){  rs.close(); rs = null;  }     
                }catch(Exception   e){   e.printStackTrace();  }
        }
     return  kycUpgrades;
   }
    
    
    
    
    
  public    boolean  createKycUpgrade(Connection   cont){
         
        PreparedStatement ps = null;
        boolean done = false;

        StringBuilder    sqlSelectQry  =  new  StringBuilder(200);
        sqlSelectQry.append(" INSERT INTO   kyc_upgrade_requests  (request_id, old_kyc_level, new_kyc_level, ");
        sqlSelectQry.append(" bvn, document_level2_type, document_type, document_number, document_file_url,  ");
        sqlSelectQry.append(" document_content_type, document_issue_date,  document_expiry_date) ");      
        sqlSelectQry.append("  VALUES (?,?,?,?,?,?,?,?,?,?,?)  ");      
        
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
    
    
    
    
    
   public    boolean   updateUpgradeStatus(Connection   cont){
         
        PreparedStatement ps = null;
        boolean done = false;

        StringBuilder    sqlSelectQry  =  new  StringBuilder(200);
        sqlSelectQry.append(" UPDATE  kyc_upgrade_requests   SET, ");
        sqlSelectQry.append("   processor_response_code = ?, processor_upgrade_status = ? ");     
        sqlSelectQry.append("  WHERE  request_id =  ? ");      
        
        try {
                 ps = cont.prepareStatement(sqlSelectQry.toString());
                 ps =  this.setUpgradeStatusParams(ps, this); 
                done = (ps.executeUpdate() != -1);

        } catch (Exception e) {
            e.printStackTrace();

        } finally {
                try{   if(ps != null){  ps.close(); ps = null;  }   
                      }catch(Exception   e){   e.printStackTrace();  }
        }
     return done;

 }
   
   
   
    
    
}





