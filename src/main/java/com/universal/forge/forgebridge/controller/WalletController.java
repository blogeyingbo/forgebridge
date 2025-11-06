/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.universal.forge.forgebridge.controller;

import com.universal.forge.forgebridge.services.WalletService;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.BalanceEnquiryByCustReference;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.BalanceEnquiryRequest;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.DeleteWalletBeneficiary;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.DynamicKYCLevel3Upgrade;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.GenerateWalletQRCode;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.GenericWalletBalanceReq;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.MerchantDisbursementReq;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.UpgradeToKYCLevel2;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.UpgradeToKYCLevel3;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.WalletStatementReq;
import com.universal.paycard.solution.coop.pouchii.in.requests.DepositNotifyRequestData;
import com.universal.paycard.solution.coop.pouchii.merchant.out.requests.AddWalletToAppAndPartnerReq;
import com.universal.paycard.solution.coop.pouchii.merchant.out.requests.ApproveOrRejectKycUpgradeReq;
import com.universal.paycard.solution.coop.pouchii.merchant.out.requests.CreateNewMerchantWallet;
import com.universal.paycard.solution.coop.pouchii.merchant.out.requests.CreateSchemeOpWalletReq;
import com.universal.paycard.solution.coop.pouchii.merchant.out.requests.CreateSchemeProviderReq;
import com.universal.paycard.solution.coop.pouchii.merchant.out.requests.CreateSchemeRequest;
import com.universal.paycard.solution.coop.pouchii.merchant.out.requests.CreateSchemelessOpWalletReq;
import com.universal.paycard.solution.coop.pouchii.merchant.out.requests.InitializePartnerWalletReq;
import com.universal.paycard.solution.coop.pouchii.merchant.out.requests.PartnerOperationalWalletReq;
import com.universal.paycard.solution.coop.pouchii.merchant.out.requests.FetchMerchantWalletInfoReq;
// import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author bolaj
 */
// @SecurityRequirement(name = "bearerAuth")
@RestController
@RequestMapping("/v1/walletservice")
public class WalletController {
    
    
    
  private   WalletService    walletService;
   
  
  public   WalletController(WalletService  inWalletService){
      walletService  =  inWalletService;
  }
   
   
   
  @ResponseStatus(HttpStatus.BAD_REQUEST)
 @ExceptionHandler(MethodArgumentNotValidException.class)
 public Map<String, String> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        String  responseCode  =  "09";
        StringBuilder   responseMessg  = new StringBuilder(100);
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            responseMessg.append(fieldName).append(": ");
            responseMessg.append(error.getDefaultMessage()).append(",");
            // errors.put(fieldName, errorMessage);
        });
         
        errors.put("data", null);
        errors.put("responseMessage", responseMessg.toString());
        errors.put("responseCode", responseCode);
        
        return errors;
    }
   
 
 
  
 @GetMapping(value="bank/list",  produces = "application/json")
@ResponseBody   String      getBankList(@Valid DepositNotifyRequestData  depositNotifyRequestData) { 
    JSONObject  respJSON =    walletService.getBankList();  
   return  respJSON.toString();  
  //  return ResponseEntity.ok(respResult);  
}

 

@GetMapping(value="kyc/levels", produces = "application/json")  
@ResponseBody   String         getWalletKycList(){  
   JSONObject  respJSON =    walletService.getWalletKycList();  
  return  respJSON.toString();   
}



@PostMapping(value="customer/balances", produces = "application/json") 
@ResponseBody   String       getWalletBalances(@Valid  @RequestBody  BalanceEnquiryByCustReference  balByCustRef) {  
   JSONObject  respJSON =    walletService.getWalletBalances(balByCustRef);  
   return  respJSON.toString();  
}


@GetMapping(value="account/details/{wallet-account}/{bank-code}", produces = "application/json") 
@ResponseBody   String       getAccountName(@PathVariable("wallet-account") String  inWAccountNo, 
                                                         @PathVariable("bank-code") String   inBankCode) {  
   JSONObject  respJSON =    walletService.getAccountName(inWAccountNo.trim(), inBankCode.trim());  
   return  respJSON.toString();  
}



@GetMapping(value="account/beneficiaries", produces = "application/json") 
@ResponseBody   String       getMyWalletBeneficiaries() {  
   JSONObject  respJSON =    walletService.getMyWalletBeneficiaries();  
   return  respJSON.toString();  
}




@GetMapping(value="account/beneficiaries/{customer-ref}", produces = "application/json") 
@ResponseBody   String       getWalletBeneficiaries(@PathVariable("customer-ref")  String   inCustomerRef) {  
   JSONObject  respJSON =    walletService.getWalletBeneficiaries(inCustomerRef.trim());  
   return  respJSON.toString();  
}

 
         
@PostMapping(value="kyc2/upgrade", produces = "application/json") 
@ResponseBody   String       upgradeToKYC2(@Valid  @RequestBody  UpgradeToKYCLevel2   inUpgradeToKYCLevel2) {  
   JSONObject  respJSON =    walletService.upgradeToKYC2(inUpgradeToKYCLevel2);  
   return  respJSON.toString();  
}



@PostMapping(value="kyc3/upgrade", produces = "application/json") 
@ResponseBody   String       upgradeToKYC3(@Valid  @RequestBody  UpgradeToKYCLevel3   inUpgradeToKYCLevel3) {  
   JSONObject  respJSON =    walletService.upgradeToKYC3(inUpgradeToKYCLevel3);  
   return  respJSON.toString();  
}



@PostMapping(value="kyc3/dynamic/upgrade", produces = "application/json") 
@ResponseBody   String       dynamicKYC3Upgrade(@Valid  @RequestBody  DynamicKYCLevel3Upgrade   inDynamicKYC3Upgrade) {  
   JSONObject  respJSON =    walletService.dynamicKYC3Upgrade(inDynamicKYC3Upgrade);  
   return  respJSON.toString();  
}




@PostMapping(value="balance", produces = "application/json") 
@ResponseBody   String       getWalletBalance(@Valid  @RequestBody  BalanceEnquiryRequest     inBalanceEnquiryRequest) {  
   JSONObject  respJSON =    walletService.getWalletBalance(inBalanceEnquiryRequest);  
   return  respJSON.toString();  
}



@PostMapping(value="qrcode/generate", produces = "application/json") 
@ResponseBody   String       generateWalletQRCode(@Valid  @RequestBody  GenerateWalletQRCode   inGenerateWalletQRCode) {  
   JSONObject  respJSON =    walletService.generateWalletQRCode(inGenerateWalletQRCode);  
   return  respJSON.toString();  
}



@GetMapping(value="get/qrcode/{wallet-number}", produces = "application/json") 
@ResponseBody   String       getWalletQRCOde(@PathVariable("wallet-number")  String   inWalletNum) {  
   JSONObject  respJSON =    walletService.getWalletQRCOde(inWalletNum.trim());  
   return  respJSON.toString();  
}


/***      
 @PostMapping(value="fetch/by/id/customer-ref", produces = "application/json") 
@ResponseBody   String       fetchWalletByIdAndRef(@Valid  @RequestBody  GenerateWalletQRCode   inGenerateWalletQRCode) {  
   JSONObject  respJSON =    walletService.fetchWalletByIdAndRef(inGenerateWalletQRCode);  
   return  respJSON.toString();  
}
***/

@PostMapping(value="delete/beneficiary", produces = "application/json") 
@ResponseBody   String       deleteBeneficiary(@Valid  @RequestBody  DeleteWalletBeneficiary   inDeleteWalletBeneficiary) {  
   JSONObject  respJSON =    walletService.deleteBeneficiary(inDeleteWalletBeneficiary);  
   return  respJSON.toString();  
}




@PostMapping(value="fetch/merchant/disbursement", produces = "application/json") 
@ResponseBody   String       fetchMerchantDisbursement(@Valid  @RequestBody  MerchantDisbursementReq   inMerchantDisbursementReq) {  
   JSONObject  respJSON =    walletService.fetchMerchantDisbursement(inMerchantDisbursementReq);  
   return  respJSON.toString();  
}



@PostMapping(value="generic/fetch/my/balances", produces = "application/json") 
@ResponseBody   String       fetchMyWalletBalances(@Valid  @RequestBody  GenericWalletBalanceReq   inGenericWalletBalanceReq) {  
   JSONObject  respJSON =    walletService.fetchMyWalletBalances(inGenericWalletBalanceReq);  
   return  respJSON.toString();  
}



@PostMapping(value="fetch/statement", produces = "application/json") 
@ResponseBody   String       getWalletStatement(@Valid  @RequestBody  WalletStatementReq   inWalletStatementReq) {  
   JSONObject  respJSON =    walletService.getWalletStatement(inWalletStatementReq);  
   return  respJSON.toString();  
}



@GetMapping(value="enquiry/by/mobileno/{mobile-no}", produces = "application/json") 
@ResponseBody   String       walletEnquiryByMobileNo(@PathVariable("mobile-no")  String  mobileNo) {  
   JSONObject  respJSON =    walletService.walletEnquiryByMobileNo(mobileNo);  
   return  respJSON.toString();  
}





@PostMapping(value="create/customer/wallet", produces = "application/json") 
@ResponseBody   String       createCustomerWallet(@PathVariable String  inCustomerRef,  @PathVariable String  inWalletName) {  
   JSONObject  respJSON =    walletService.createCustomerWallet(inCustomerRef,  inWalletName);  
   return  respJSON.toString();  
}





@PostMapping(value="create/merchant/wallet", produces = "application/json") 
@ResponseBody   String       createMerchantWallet(@RequestBody @Valid  CreateNewMerchantWallet   inCreateNewMerchantWallet) {  
   JSONObject  respJSON =    walletService.createMerchantWallet(inCreateNewMerchantWallet);  
   return  respJSON.toString();  
}




@PostMapping(value="create/scheme/provider", produces = "application/json") 
@ResponseBody   String       createSchemeProvider(@RequestBody @Valid  CreateSchemeProviderReq   inCreateSchemeProviderReq) {  
   JSONObject  respJSON =    walletService.createSchemeProvider(inCreateSchemeProviderReq);  
   return  respJSON.toString();  
}



@PostMapping(value="update/scheme/provider", produces = "application/json") 
@ResponseBody   String       updateSchemeProvider(@RequestBody @Valid  CreateSchemeProviderReq   inCreateSchemeProviderReq) {  
   JSONObject  respJSON =    walletService.updateSchemeProvider(inCreateSchemeProviderReq);  
   return  respJSON.toString();  
}




@GetMapping(value="fetch/all/scheme/provider", produces = "application/json") 
@ResponseBody   String       fetchAllSchemeProvider() {  
   JSONObject  respJSON =    walletService.fetchAllSchemeProvider();  
   return  respJSON.toString();  
}



@GetMapping(value="fetch/all/active/scheme/provider", produces = "application/json") 
@ResponseBody   String       fetchAllActiveSchemeProvider() {  
   JSONObject  respJSON =    walletService.fetchAllActiveSchemeProvider();  
   return  respJSON.toString();  
}



@PostMapping(value="create/scheme", produces = "application/json") 
@ResponseBody   String       createSchemeRequest(@RequestBody @Valid  CreateSchemeRequest   inCreateSchemeRequest) {  
   JSONObject  respJSON =    walletService.createSchemeRequest(inCreateSchemeRequest);  
   return  respJSON.toString();  
}


@PostMapping(value="update/scheme", produces = "application/json") 
@ResponseBody   String       updateSchemeRequest(@RequestBody @Valid  CreateSchemeRequest   inCreateSchemeRequest) {  
   JSONObject  respJSON =    walletService.updateSchemeRequest(inCreateSchemeRequest);  
   return  respJSON.toString();  
}


 
@GetMapping(value="fetch/all/scheme/info", produces = "application/json") 
@ResponseBody   String       fetchAllSchemeInfo() {  
   JSONObject  respJSON =    walletService.fetchAllSchemeInfo();  
   return  respJSON.toString();  
}




@PostMapping(value="initialize/partner/wallet", produces = "application/json") 
@ResponseBody   String       initializePartnerWallet(@RequestBody @Valid  InitializePartnerWalletReq   inInitializePartnerWalletReq) {  
   JSONObject  respJSON =    walletService.initializePartnerWallet(inInitializePartnerWalletReq);  
   return  respJSON.toString();  
}

 

@GetMapping(value="'view/customer/kyc/upgrade/request", produces = "application/json") 
@ResponseBody   String       viewCustKycUpgradeReq() {  
   JSONObject  respJSON =    walletService.viewCustKycUpgradeReq();  
   return  respJSON.toString();  
}




@PostMapping(value="create/partner/operational/wallet", produces = "application/json") 
@ResponseBody   String       createPartnerOperationalWallet(@RequestBody @Valid  PartnerOperationalWalletReq   inPartnerOperationalWalletReq) {  
   JSONObject  respJSON =    walletService.createPartnerOperationalWallet(inPartnerOperationalWalletReq);  
   return  respJSON.toString();  
}


@PostMapping(value="update/partner/operational/wallet", produces = "application/json") 
@ResponseBody   String       updatePartnerOperationalWallet(@RequestBody @Valid  PartnerOperationalWalletReq   inPartnerOperationalWalletReq) {  
   JSONObject  respJSON =    walletService.updatePartnerOperationalWallet(inPartnerOperationalWalletReq);  
   return  respJSON.toString();  
}


/**
@PostMapping(value="create/wallet", produces = "application/json") 
@ResponseBody   String       createWallet(@RequestBody @Valid  CreateWalletRequest   inCreateWalletRequest) {  
   JSONObject  respJSON =    walletService.createWallet(inCreateWalletRequest);  
   return  respJSON.toString();  
}
***/

  
 
@PostMapping(value="approve/or/reject/kyc/upgrade/request", produces = "application/json") 
@ResponseBody   String       approveOrRejectWalletKycRequest(@RequestBody @Valid  ApproveOrRejectKycUpgradeReq   inApproveOrRejectKycUpgradeReq) {  
   JSONObject  respJSON =    walletService.approveOrRejectWalletKycRequest(inApproveOrRejectKycUpgradeReq);  
   return  respJSON.toString();  
}       
    




@PostMapping(value="add/wallet/to/app/and/partner", produces = "application/json") 
@ResponseBody   String       addWalletToAppAndPartner(@RequestBody @Valid  AddWalletToAppAndPartnerReq   inAddWalletToAppAndPartnerReq) {  
   JSONObject  respJSON =    walletService.addWalletToAppAndPartner(inAddWalletToAppAndPartnerReq);  
   return  respJSON.toString();  
}


 
 
@PostMapping(value="fetch/merchant/wallet/info", produces = "application/json") 
@ResponseBody   String       fetchMerchantWalletInfo(@RequestBody @Valid  FetchMerchantWalletInfoReq   inFetchMerchantWalletInfoReq) {  
   JSONObject  respJSON =    walletService.fetchMerchantWalletInfo(inFetchMerchantWalletInfoReq);  
   return  respJSON.toString();  
}
    
  

@GetMapping(value="get/wallets", produces = "application/json") 
@ResponseBody  String     getSomeMerchantWallets() {  
   JSONObject  respJSON =    walletService.getMerchantWallets();  
   return   respJSON.toString();
}


 
@GetMapping(value="admin/get/user/wallet/{user-wallet-id}", produces = "application/json") 
@ResponseBody   String       adminGetUserWallet(@PathVariable("user-wallet-id") long  userWalletId) {  
   JSONObject  respJSON =    walletService.adminGetUserWallet(userWalletId);  
   return  respJSON.toString();  
}





@PostMapping(value="create/schemeless/operation/wallet", produces = "application/json") 
@ResponseBody   String       createSchemelessOpWallet(@RequestBody @Valid  CreateSchemelessOpWalletReq  inCreateSchemelessOpWalletReq) {  
   JSONObject  respJSON =    walletService.createSchemelessOpWallet(inCreateSchemelessOpWalletReq);  
   return  respJSON.toString();  
}
    
    
  
@PostMapping(value="fcreate/scheme/operation/wallet", produces = "application/json") 
@ResponseBody   String       createSchemeOpWallet(@RequestBody @Valid  CreateSchemeOpWalletReq   inCreateSchemeOpWalletReq) {  
   JSONObject  respJSON =    walletService.createSchemeOpWallet(inCreateSchemeOpWalletReq);  
   return  respJSON.toString();  
}


 
@GetMapping(value="fetch/agents/under/super/agent", produces = "application/json") 
@ResponseBody   String       fetchAgentsUnderSuperAgent() {  
   JSONObject  respJSON =    walletService.fetchAgentsUnderSuperAgent();  
   return  respJSON.toString();  
}


         
         
         


}
