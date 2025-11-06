/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.universal.paycard.solution.coop.pouchii.in.requests;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.RequestBase;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal; 
import org.json.JSONObject;

/**
 *
 * @author bolaj
 */
 
public class DepositNotifyRequestData {   //  extends  RequestBase {
    
    @NotBlank(message = "Notification event is required")
    @Size(min = 3, max = 50, message = "Notification event should be between 3 and 30 characters")
    private String  notificationEvent;
    
    @NotBlank(message = "Notification type is required")
    @Size(min = 3, max = 50, message = "Notification type should be between 3 and 30 characters")
    private String   notificationType;
    
    @NotBlank(message = "Transaction status is required")
    @Size(min = 3, max = 30, message = "First name should be between 3 and 30 characters")
    private  String  transactionStatus; 
    
    
    private  String  statusCode; 
    
    
    private  String  transactionId; 
    
    
    private  String  transactionReference; 
    
    
    private  String  processorResponseCode; 
    
    
    private  String  processorResponseReference; 
    
    
    private  BigDecimal  transactionAmount; 
    
    
    private  BigDecimal  transactionValueAmount; 
    
    
    private  BigDecimal  transactionFeeAmount; 
    
    
    private  BigDecimal  bonusPotCreditAmount;
    
    
    private  BigDecimal  bonusPotDebitAmount;
    
    
    @NotBlank(message = "Profile type is required")
    @Size(min = 3, max = 50, message = "Customer reference  should be between 3 and 30 characters")
    private  String    beneficiaryAccountName;
    
    
    @NotBlank(message = "Profile type is required")
    @Size(min = 3, max = 50, message = "Customer reference  should be between 3 and 30 characters")
    private  String    beneficiaryAccountNumber;
    
    
    @NotBlank(message = "Profile type is required")
    @Size(min = 3, max = 50, message = "Customer reference  should be between 3 and 30 characters")
    private  String    beneficiaryBankName;
    
    
    @NotBlank(message = "Profile type is required")
    @Size(min = 3, max = 50, message = "Customer reference  should be between 3 and 30 characters")
    private  String    beneficiaryBankCode;
    
    
    @NotBlank(message = "Profile type is required")
    @Size(min = 3, max = 50, message = "Customer reference  should be between 3 and 30 characters")
    private  String    sourceAccountName;
    
    
    @NotBlank(message = "Profile type is required")
    @Size(min = 3, max = 50, message = "Customer reference  should be between 3 and 30 characters")
    private  String    sourceAccountNumber;
    
    
    @NotBlank(message = "Profile type is required")
    @Size(min = 3, max = 50, message = "Customer reference  should be between 3 and 30 characters")
    private  String    sourceBankCode;
    
    
    @NotBlank(message = "Profile type is required")
    @Size(min = 3, max = 50, message = "Customer reference  should be between 3 and 30 characters")
    private  String    sourceBankName;
    
    
    private  String    narration;
    
    
    private  String    transactionStartDate;
    
    
    private  String    transactionEndDate;
    
    
    private  BigDecimal  transactionFees; 
    
    
    private  String    feeName;
    
    private  String    feeOperator;
    
    private  String    feeType;
    
    private  BigDecimal  feeAmount; 
    
    private  String    transactionMode;

    /**
     * @return the notificationEvent
     */
    public String getNotificationEvent() {
        return notificationEvent;
    }

    /**
     * @param notificationEvent the notificationEvent to set
     */
    public void setNotificationEvent(String notificationEvent) {
        this.notificationEvent = notificationEvent;
    }

    /**
     * @return the notificationType
     */
    public String getNotificationType() {
        return notificationType;
    }

    /**
     * @param notificationType the notificationType to set
     */
    public void setNotificationType(String notificationType) {
        this.notificationType = notificationType;
    }

    /**
     * @return the transactionStatus
     */
    public String getTransactionStatus() {
        return transactionStatus;
    }

    /**
     * @param transactionStatus the transactionStatus to set
     */
    public void setTransactionStatus(String transactionStatus) {
        this.transactionStatus = transactionStatus;
    }

    /**
     * @return the statusCode
     */
    public String getStatusCode() {
        return statusCode;
    }

    /**
     * @param statusCode the statusCode to set
     */
    public void setStatusCode(String statusCode) {
        this.statusCode = statusCode;
    }

    /**
     * @return the transactionId
     */
    public String getTransactionId() {
        return transactionId;
    }

    /**
     * @param transactionId the transactionId to set
     */
    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    /**
     * @return the transactionReference
     */
    public String getTransactionReference() {
        return transactionReference;
    }

    /**
     * @param transactionReference the transactionReference to set
     */
    public void setTransactionReference(String transactionReference) {
        this.transactionReference = transactionReference;
    }

    /**
     * @return the processorResponseCode
     */
    public String getProcessorResponseCode() {
        return processorResponseCode;
    }

    /**
     * @param processorResponseCode the processorResponseCode to set
     */
    public void setProcessorResponseCode(String processorResponseCode) {
        this.processorResponseCode = processorResponseCode;
    }

    /**
     * @return the processorResponseReference
     */
    public String getProcessorResponseReference() {
        return processorResponseReference;
    }

    /**
     * @param processorResponseReference the processorResponseReference to set
     */
    public void setProcessorResponseReference(String processorResponseReference) {
        this.processorResponseReference = processorResponseReference;
    }

    /**
     * @return the transactionAmount
     */
    public BigDecimal getTransactionAmount() {
        return transactionAmount;
    }

    /**
     * @param transactionAmount the transactionAmount to set
     */
    public void setTransactionAmount(BigDecimal transactionAmount) {
        this.transactionAmount = transactionAmount;
    }

    /**
     * @return the transactionValueAmount
     */
    public BigDecimal getTransactionValueAmount() {
        return transactionValueAmount;
    }

    /**
     * @param transactionValueAmount the transactionValueAmount to set
     */
    public void setTransactionValueAmount(BigDecimal transactionValueAmount) {
        this.transactionValueAmount = transactionValueAmount;
    }

    /**
     * @return the transactionFeeAmount
     */
    public BigDecimal getTransactionFeeAmount() {
        return transactionFeeAmount;
    }

    /**
     * @param transactionFeeAmount the transactionFeeAmount to set
     */
    public void setTransactionFeeAmount(BigDecimal transactionFeeAmount) {
        this.transactionFeeAmount = transactionFeeAmount;
    }

    /**
     * @return the bonusPotCreditAmount
     */
    public BigDecimal getBonusPotCreditAmount() {
        return bonusPotCreditAmount;
    }

    /**
     * @param bonusPotCreditAmount the bonusPotCreditAmount to set
     */
    public void setBonusPotCreditAmount(BigDecimal bonusPotCreditAmount) {
        this.bonusPotCreditAmount = bonusPotCreditAmount;
    }

    /**
     * @return the bonusPotDebitAmount
     */
    public BigDecimal getBonusPotDebitAmount() {
        return bonusPotDebitAmount;
    }

    /**
     * @param bonusPotDebitAmount the bonusPotDebitAmount to set
     */
    public void setBonusPotDebitAmount(BigDecimal bonusPotDebitAmount) {
        this.bonusPotDebitAmount = bonusPotDebitAmount;
    }

    /**
     * @return the beneficiaryAccountName
     */
    public String getBeneficiaryAccountName() {
        return beneficiaryAccountName;
    }

    /**
     * @param beneficiaryAccountName the beneficiaryAccountName to set
     */
    public void setBeneficiaryAccountName(String beneficiaryAccountName) {
        this.beneficiaryAccountName = beneficiaryAccountName;
    }

    /**
     * @return the beneficiaryAccountNumber
     */
    public String getBeneficiaryAccountNumber() {
        return beneficiaryAccountNumber;
    }

    /**
     * @param beneficiaryAccountNumber the beneficiaryAccountNumber to set
     */
    public void setBeneficiaryAccountNumber(String beneficiaryAccountNumber) {
        this.beneficiaryAccountNumber = beneficiaryAccountNumber;
    }

    /**
     * @return the beneficiaryBankName
     */
    public String getBeneficiaryBankName() {
        return beneficiaryBankName;
    }

    /**
     * @param beneficiaryBankName the beneficiaryBankName to set
     */
    public void setBeneficiaryBankName(String beneficiaryBankName) {
        this.beneficiaryBankName = beneficiaryBankName;
    }

    /**
     * @return the beneficiaryBankCode
     */
    public String getBeneficiaryBankCode() {
        return beneficiaryBankCode;
    }

    /**
     * @param beneficiaryBankCode the beneficiaryBankCode to set
     */
    public void setBeneficiaryBankCode(String beneficiaryBankCode) {
        this.beneficiaryBankCode = beneficiaryBankCode;
    }

    /**
     * @return the sourceAccountName
     */
    public String getSourceAccountName() {
        return sourceAccountName;
    }

    /**
     * @param sourceAccountName the sourceAccountName to set
     */
    public void setSourceAccountName(String sourceAccountName) {
        this.sourceAccountName = sourceAccountName;
    }

    /**
     * @return the sourceAccountNumber
     */
    public String getSourceAccountNumber() {
        return sourceAccountNumber;
    }

    /**
     * @param sourceAccountNumber the sourceAccountNumber to set
     */
    public void setSourceAccountNumber(String sourceAccountNumber) {
        this.sourceAccountNumber = sourceAccountNumber;
    }

    /**
     * @return the sourceBankCode
     */
    public String getSourceBankCode() {
        return sourceBankCode;
    }

    /**
     * @param sourceBankCode the sourceBankCode to set
     */
    public void setSourceBankCode(String sourceBankCode) {
        this.sourceBankCode = sourceBankCode;
    }

    /**
     * @return the sourceBankName
     */
    public String getSourceBankName() {
        return sourceBankName;
    }

    /**
     * @param sourceBankName the sourceBankName to set
     */
    public void setSourceBankName(String sourceBankName) {
        this.sourceBankName = sourceBankName;
    }

    /**
     * @return the narration
     */
    public String getNarration() {
        return narration;
    }

    /**
     * @param narration the narration to set
     */
    public void setNarration(String narration) {
        this.narration = narration;
    }

    /**
     * @return the transactionStartDate
     */
    public String getTransactionStartDate() {
        return transactionStartDate;
    }

    /**
     * @param transactionStartDate the transactionStartDate to set
     */
    public void setTransactionStartDate(String transactionStartDate) {
        this.transactionStartDate = transactionStartDate;
    }

    /**
     * @return the transactionEndDate
     */
    public String getTransactionEndDate() {
        return transactionEndDate;
    }

    /**
     * @param transactionEndDate the transactionEndDate to set
     */
    public void setTransactionEndDate(String transactionEndDate) {
        this.transactionEndDate = transactionEndDate;
    }

    /**
     * @return the transactionFees
     */
    public BigDecimal getTransactionFees() {
        return transactionFees;
    }

    /**
     * @param transactionFees the transactionFees to set
     */
    public void setTransactionFees(BigDecimal transactionFees) {
        this.transactionFees = transactionFees;
    }

    /**
     * @return the feeName
     */
    public String getFeeName() {
        return feeName;
    }

    /**
     * @param feeName the feeName to set
     */
    public void setFeeName(String feeName) {
        this.feeName = feeName;
    }

    /**
     * @return the feeOperator
     */
    public String getFeeOperator() {
        return feeOperator;
    }

    /**
     * @param feeOperator the feeOperator to set
     */
    public void setFeeOperator(String feeOperator) {
        this.feeOperator = feeOperator;
    }

    /**
     * @return the feeType
     */
    public String getFeeType() {
        return feeType;
    }

    /**
     * @param feeType the feeType to set
     */
    public void setFeeType(String feeType) {
        this.feeType = feeType;
    }

    /**
     * @return the feeAmount
     */
    public BigDecimal getFeeAmount() {
        return feeAmount;
    }

    /**
     * @param feeAmount the feeAmount to set
     */
    public void setFeeAmount(BigDecimal feeAmount) {
        this.feeAmount = feeAmount;
    }

    /**
     * @return the transactionMode
     */
    public String getTransactionMode() {
        return transactionMode;
    }

    /**
     * @param transactionMode the transactionMode to set
     */
    public void setTransactionMode(String transactionMode) {
        this.transactionMode = transactionMode;
    }
    
    
    
    
     
    
     public  final  JSONObject  convertToJSON(){
        JSONObject  returnedJson =  null;
        ObjectMapper objectMapper = new ObjectMapper();
        try{
             objectMapper.setVisibility(PropertyAccessor.FIELD, JsonAutoDetect.Visibility.ANY);
           returnedJson =  new JSONObject(objectMapper.writeValueAsString(this));
        }catch(Exception ex){
            ex.printStackTrace();
        }finally{
            objectMapper = null;
        }
      return  returnedJson;
    }
    
    
    public  final  String  convertToJSONString(){
        String  returnedJsonString =  null;
        ObjectMapper objectMapper = new ObjectMapper();
        try{
            objectMapper.setVisibility(PropertyAccessor.FIELD, JsonAutoDetect.Visibility.ANY);
            returnedJsonString  =   objectMapper.writeValueAsString(this);
        }catch(Exception ex){
            ex.printStackTrace();
        }finally{
            objectMapper = null;
        }
      return  returnedJsonString;
    }
     
    
    
    
    
     public  static  DepositNotifyRequestData  readFromJSON(String  inObjectJSON){ 
        DepositNotifyRequestData  dpstNotifyRequest  =  null;
        ObjectMapper objectMapper = new ObjectMapper();
        try{
              objectMapper.setVisibility(PropertyAccessor.FIELD, JsonAutoDetect.Visibility.ANY);
              dpstNotifyRequest = objectMapper.readValue(inObjectJSON, DepositNotifyRequestData.class);
            }catch(Exception ex){
                  ex.printStackTrace();
            }finally{
               objectMapper = null;
            }
        return  dpstNotifyRequest;
    }
     
    
    
    
    
     
     
     
    
}
