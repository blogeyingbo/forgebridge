/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.universal.paycard.solution.coop.pouchii.merchant.out.requests;

 
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;



import  com.universal.paycard.solution.coop.pouchii.base.RequestBase;

/**
 *
 * @author BOLAJI-OGEYINGBO
 */

public class AccountNameEnquiryRequest {
    
     private  int  id = -1;
    
    
    @NotBlank(message = "Wallet number is required") 
    @Digits(integer = 10, fraction = 0, message = "Wallet number should be  10 digits")
    private String  walletNumber;
    
    @NotBlank(message = "Bank code is required")
    @Digits(integer = 3, fraction = 0, message = "Bank code should be  3 digits")
    private String  bankCode;
    
}
