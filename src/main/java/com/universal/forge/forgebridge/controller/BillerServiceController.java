/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.universal.forge.forgebridge.controller;

import com.universal.forge.forgebridge.services.BillerService;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.AirtimePurchase;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.BeneficiaryListRequest;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.BillerValidationRequest;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.CableTVPaymentRequest;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.DataSubscriptionRequest;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.ElectricityPaymentRequest;
// import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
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
//@SecurityRequirement(name = "bearerAuth")
@RestController
@RequestMapping("/v1/billerservice")
public   class   BillerServiceController {
    
    
    
  private   BillerService    billerService;
   
  
  public   BillerServiceController(BillerService  inBillerService){
      billerService =  inBillerService;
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
   
 
 
  @GetMapping(value="/airtime/providers", produces = "application/json") 
@ResponseBody  String      getAirtimeProviders() {  
   JSONObject  respJSON  =    billerService.getAirtimeProviders();  
   return  respJSON.toString();  
}
 
    
 @GetMapping(value="/data/providers", produces = "application/json") 
@ResponseBody  String      getDataProviders() {  
   JSONObject  respJSON  =    billerService.getDataProviders();  
   return  respJSON.toString();  
}



 @GetMapping(value="/data/plans", produces = "application/json") 
@ResponseBody  String      getDataPlans() {  
   JSONObject  respJSON  =    billerService.getDataPlans();  
   return  respJSON.toString();  
}
    
   
 @GetMapping(value="/gotv/bouquet", produces = "application/json") 
@ResponseBody  String      getGoTvBouquet() {  
   JSONObject  respJSON  =    billerService.getGoTvBouquet();  
   return  respJSON.toString();  
}




 @GetMapping(value="/dstv/bouquet", produces = "application/json") 
@ResponseBody  String      getDsTvBouquet() {  
   JSONObject  respJSON  =    billerService.getDsTvBouquet();  
   return  respJSON.toString();  
}





 @GetMapping(value="/startimes/bouquet", produces = "application/json") 
@ResponseBody  String      getStartimesBouquet() {  
   JSONObject  respJSON  =    billerService.getStartimesBouquet();  
   return  respJSON.toString();  
}


    
    
@PostMapping(value="/buy/airtime", produces = "application/json") 
@ResponseBody  String      purchaseAirtime(@RequestBody @Valid  AirtimePurchase   inAirtimePurchase) {  
   JSONObject  respJSON  =    billerService.purchaseAirtime("AirtimePurch",  inAirtimePurchase);  
   return  respJSON.toString();  
}


@PostMapping(value="/buy/data", produces = "application/json") 
@ResponseBody  String      subscribeData(@RequestBody @Valid  DataSubscriptionRequest   inDataSubscribeReq) {  
   JSONObject  respJSON  =    billerService.subscribeData("DataSubscribe", inDataSubscribeReq);  
   return  respJSON.toString();  
}

  


@PostMapping(value="/buy/electricity", produces = "application/json") 
@ResponseBody  String      purchaseElectricity(@RequestBody @Valid  ElectricityPaymentRequest   inElectricPaymentReq) {  
   JSONObject  respJSON  =    billerService.purchaseElectricity("ElectricityPurch",  inElectricPaymentReq);  
   return  respJSON.toString();  
}


@PostMapping(value="/subscribe/cabletv", produces = "application/json") 
@ResponseBody  String      subscribeCableTV(@RequestBody @Valid  CableTVPaymentRequest   inCableTVPaymentReq) {  
   JSONObject  respJSON  =    billerService.subscribeCableTV("SubscribeCableTV", inCableTVPaymentReq);  
   return  respJSON.toString();  
}



@PostMapping(value="/validate/biller", produces = "application/json") 
@ResponseBody  String      validateBiller(@RequestBody @Valid  BillerValidationRequest   inBillerValidatnReq) {  
   JSONObject  respJSON  =    billerService.validateBiller(inBillerValidatnReq);  
   return  respJSON.toString();  
}



@GetMapping(value="/electricity/billers", produces = "application/json") 
@ResponseBody  String      getElectricityBillers() {  
   JSONObject  respJSON  =    billerService.getElectricityBillers();  
   return  respJSON.toString();  
}




@GetMapping(value="/cabletv/billers", produces = "application/json") 
@ResponseBody  String      getCableTVBillers() {  
   JSONObject  respJSON  =    billerService.getCableTVBillers();  
   return  respJSON.toString();  
}



@PostMapping(value="/airtime/beneficiaries", produces = "application/json") 
@ResponseBody  String      getAirtimeBeneficiaries(@RequestBody @Valid  BeneficiaryListRequest   inBeneficiaryListReq) {  
   JSONObject  respJSON  =    billerService.getAirtimeBeneficiaries(inBeneficiaryListReq);  
   return  respJSON.toString();  
}



@PostMapping(value="/data/beneficiaries", produces = "application/json") 
@ResponseBody  String      getDataBeneficiaries(@RequestBody @Valid  BeneficiaryListRequest   inBeneficiaryListReq) {  
   JSONObject  respJSON  =    billerService.getDataBeneficiaries(inBeneficiaryListReq);  
   return  respJSON.toString();  
}


@PostMapping(value="/electricity/beneficiaries", produces = "application/json") 
@ResponseBody  String      getPowerBeneficiaries(@RequestBody @Valid  BeneficiaryListRequest   inBeneficiaryListReq) {  
   JSONObject  respJSON  =    billerService.getPowerBeneficiaries(inBeneficiaryListReq);  
   return  respJSON.toString();  
}



@PostMapping(value="/gotv/beneficiaries", produces = "application/json") 
@ResponseBody  String      getGoTvBeneficiaries(@RequestBody @Valid  BeneficiaryListRequest   inBeneficiaryListReq) {  
   JSONObject  respJSON  =    billerService.getGoTvBeneficiaries(inBeneficiaryListReq);  
   return  respJSON.toString();  
}



@PostMapping(value="/dstv/beneficiaries", produces = "application/json") 
@ResponseBody  String      getDsTvBeneficiaries(@RequestBody @Valid  BeneficiaryListRequest   inBeneficiaryListReq) {  
   JSONObject  respJSON  =    billerService.getDsTvBeneficiaries(inBeneficiaryListReq);  
   return  respJSON.toString();  
}



@PostMapping(value="/Startimes/beneficiaries", produces = "application/json") 
@ResponseBody  String      getStartimesBeneficiaries(@RequestBody @Valid  BeneficiaryListRequest   inBeneficiaryListReq) {  
   JSONObject  respJSON  =    billerService.getStartimesBeneficiaries(inBeneficiaryListReq);  
   return  respJSON.toString();  
}


 





    
}



