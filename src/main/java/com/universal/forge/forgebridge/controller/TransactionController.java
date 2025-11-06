/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.universal.forge.forgebridge.controller;

import com.universal.forge.forgebridge.services.TransactionService; 
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.AcceptOrRejectRequestMoney;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.AirtimePurchase;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.CableTVPaymentRequest;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.DataSubscriptionRequest;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.DisbursePaymentReq;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.ElectricityPaymentRequest;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.FundTransfer;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.MyTrxnHistoryRequest;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.RequestMoney;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.RuntimeParameterReq;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.SameOwnerWalletTransferReq;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.SendMoney;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.SuperAgentTellerTrxnReq;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.TellerTrxnHistoryRequest;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.TrxnAuthourization;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.TrxnHistoryDownloadRequest;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.TrxnUserGraphReportReq;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.UserTrxnFlowReportReq;
import com.universal.paycard.solution.coop.pouchii.customer.out.requests.ValidatePaymentRequest;
import com.universal.paycard.solution.coop.pouchii.in.requests.DepositNotifyRequestData;
// import io.swagger.v3.oas.annotations.tags.Tag;
 
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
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
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;


/**
 *
 * @author BOLAJI-OGEYINGBO
 */
// @Tag(name = "Forge - Pouchii Trxn Service API", description = "Endpoints for Pouchii Wallet Trxn Services")
// @Slf4j 
//@SecurityRequirement(name = "Bearer Authentication")
//@SecurityRequirement(name = "bearerAuth")
@RestController
@RequestMapping("/v1/trxnservice")
public class   TransactionController    {
      
 
  private   TransactionService    trxnService;
   
  
  public   TransactionController(TransactionService  inTrxnService){
      trxnService =  inTrxnService;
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
   
 
 
 
 
 
 
 @PostMapping(value="fund/wallet/advise",  produces = "application/json")
@ResponseBody   String     fundWalletAdviseCallBack(@Valid DepositNotifyRequestData  depositNotifyRequestData) { 
   JSONObject  respJSON =    trxnService.updateWalletBalance("Deposit", depositNotifyRequestData);  
   return  respJSON.toString();
  //  return ResponseEntity.ok(respResult);  
}

 

@PostMapping(value="send/money", produces = "application/json")  
@ResponseBody   String         sendMoney(@Valid  @RequestBody  SendMoney  sendMoney) {  
   JSONObject  respJSON =    trxnService.sendMoney("SendToBank", sendMoney);  
  return  respJSON.toString(); 
}

  
@PostMapping(value="fund/transfer", produces = "application/json") 
@ResponseBody   String       fundTransfer(@Valid  @RequestBody  FundTransfer  inFundTransfer) {  
   JSONObject  respJSON =    trxnService.fundTransfer("FundTransfer",inFundTransfer);  
   return  respJSON.toString();
}


@PostMapping(value="/same/owner/wallet/transfer", produces = "application/json") 
@ResponseBody   String        sameOwnerWalletTransfer(@RequestBody @Valid  SameOwnerWalletTransferReq   inSameOwnerWalletTransferReq) {  
   JSONObject  respJSON  =    trxnService.sameOwnerWalletTransfer("OwnerInterWalletTrxn", inSameOwnerWalletTransferReq);  
   return  respJSON.toString();  
}


@PostMapping(value="request/funds", produces = "application/json")  
@ResponseBody   String     requestMoney(@Valid  @RequestBody  RequestMoney   requestMoney) {  
   JSONObject  respJSON =  trxnService.requestMoney("RequestMoney",  requestMoney);  
   return  respJSON.toString();  
}




@PostMapping(value="accept/or/reject/fund/request", produces = "application/json") 
@ResponseBody   String        acceptOrRejectRequestMoney(@RequestBody @Valid  AcceptOrRejectRequestMoney  acceptOrRejectReqMoney) {  
   JSONObject  respJSON  =    trxnService.acceptOrRejectRequestMoney("", acceptOrRejectReqMoney);  
   return  respJSON.toString();  
}
 


@PostMapping(value="/buy/airtime", produces = "application/json") 
@ResponseBody   String        purchaseAirtime(@RequestBody @Valid  AirtimePurchase   inAirtimePurchase) {  
   JSONObject  respJSON  =    trxnService.purchaseAirtime("AirtimePurch",  inAirtimePurchase);  
   return  respJSON.toString();  
}


@PostMapping(value="/buy/data", produces = "application/json") 
@ResponseBody   String        subscribeData(@RequestBody @Valid  DataSubscriptionRequest   inDataSubscribeReq) {  
   JSONObject  respJSON  =    trxnService.subscribeData("DataSubscribe", inDataSubscribeReq);  
   return  respJSON.toString();  
}

  


@PostMapping(value="/buy/electricity", produces = "application/json") 
@ResponseBody   String        purchaseElectricity(@RequestBody @Valid  ElectricityPaymentRequest   inElectricPaymentReq) {  
   JSONObject  respJSON  =    trxnService.purchaseElectricity("ElectricityPurch",  inElectricPaymentReq);  
   return  respJSON.toString();  
}


@PostMapping(value="/subscribe/cabletv", produces = "application/json") 
@ResponseBody   String        subscribeCableTV(@RequestBody @Valid  CableTVPaymentRequest   inCableTVPaymentReq) {  
   JSONObject  respJSON  =    trxnService.subscribeCableTV("SubscribeCableTV", inCableTVPaymentReq);  
   return  respJSON.toString();  
}




@PostMapping(value="/validate/payment", produces = "application/json") 
@ResponseBody   String        validatePayment(@RequestBody @Valid  ValidatePaymentRequest   inValidatePaymentReq) {  
   JSONObject  respJSON  =    trxnService.validatePayment(inValidatePaymentReq);  
   return  respJSON.toString();  
}


 




 
@GetMapping(value="/verify/transaction/{trxn-reference}", produces = "application/json") 
@ResponseBody   String        trxnVerification(@PathVariable("trxn-reference")  String   inTrxnReference) {  
   JSONObject  respJSON  =    trxnService.trxnVerification(inTrxnReference);  
   return  respJSON.toString();  
}

 
@PostMapping(value="/transaction/details/{trxn-reference}", produces = "application/json") 
@ResponseBody   String        trxnDetails(@PathVariable("trxn-reference")  String   inTrxnReference) {  
   JSONObject  respJSON  =    trxnService.trxnDetails(inTrxnReference);  
   return  respJSON.toString();  
}



 
@PostMapping(value="/authourize/transaction", produces = "application/json") 
@ResponseBody   String        trxnAuthourization(@RequestBody @Valid  TrxnAuthourization    inTrxnAuthourization) {  
   JSONObject  respJSON  =    trxnService.trxnAuthourization("TrxnAuthourization", inTrxnAuthourization);  
   return  respJSON.toString();  
}



@PostMapping(value="/disburse/payment", produces = "application/json") 
@ResponseBody   String        disbursePayment(@RequestBody @Valid  DisbursePaymentReq   inDisbursePaymentReq) {  
   JSONObject  respJSON  =    trxnService.disbursePayment("PaymentDisburse",  inDisbursePaymentReq);  
   return  respJSON.toString();  
} 



 
@PostMapping(value="/my/transaction/history", produces = "application/json") 
@ResponseBody   String        trxnHistory(@RequestBody @Valid  MyTrxnHistoryRequest   inMyTrxnHistoryRequest) {  
   JSONObject  respJSON  =    trxnService.trxnHistory("TrxnHistory",  inMyTrxnHistoryRequest);  
   return  respJSON.toString();  
}



@PostMapping(value="/export/transaction/history", produces = "application/json") 
@ResponseBody   String        trxnHistoryDownload(@RequestBody @Valid  TrxnHistoryDownloadRequest   inTrxnHistoryDownloadRequest) {  
   JSONObject  respJSON  =    trxnService.trxnHistoryDownload("TrxnHistoryDownload",  inTrxnHistoryDownloadRequest);  
   return  respJSON.toString();  
}




@GetMapping(value="/my/request-money/notifications", produces = "application/json") 
@ResponseBody   String        getMyRequestMoneyNotifctns() {  
   JSONObject  respJSON  =    trxnService.getMyRequestMoneyNotifctns();  
   return  respJSON.toString();  
}



 
@GetMapping(value="/customer/request-money/notifications", produces = "application/json") 
@ResponseBody   String        getMyRequestMoneyNotifctnsByCustRef(@PathVariable("customer-reference")  String   inCustomerRef) {  
   JSONObject  respJSON  =    trxnService.getMyRequestMoneyNotifctnsByCustRef(inCustomerRef);  
   return  respJSON.toString();  
}





        
@GetMapping(value="/teller/trxn/history/and/balance/{teller-id}", produces = "application/json") 
@ResponseBody   String        getTellerTrxnHistoryWithBal(@PathVariable("teller-id")  String   inTellerId) {  
   JSONObject  respJSON  =    trxnService.getTellerTrxnHistoryWithBal(inTellerId);  
   return  respJSON.toString();  
}



@PostMapping(value="/teller/trxn/history/{teller-id}", produces = "application/json") 
@ResponseBody   String        getTellerTrxnHistory(@RequestBody @Valid  TellerTrxnHistoryRequest   inTellerTrxnHistoryReq, @PathVariable("teller-id")  String   inTellerId) {  
   JSONObject  respJSON  =    trxnService.getTellerTrxnHistory(inTellerTrxnHistoryReq, inTellerId);  
   return  respJSON.toString();  
}


 
@PostMapping(value="/runtime/parameters", produces = "application/json") 
@ResponseBody   String        resolveRuntimeParameters(@RequestBody @Valid  RuntimeParameterReq   inRuntimeParameterReq) {  
   JSONObject  respJSON  =    trxnService.resolveRuntimeParameters(inRuntimeParameterReq);  
   return  respJSON.toString();  
}        
         



 
                
@GetMapping(value="/loan/detail/{trxn-reference}", produces = "application/json") 
@ResponseBody   String        getLoanTrxnDetails(@PathVariable("trxn-reference")  String   inTrxnReference) {  
   JSONObject  respJSON  =    trxnService.getLoanTrxnDetails(inTrxnReference);  
   return  respJSON.toString();  
}


@PostMapping(value="/user/transaction/flow", produces = "application/json") 
@ResponseBody   String        getUserTrxnFlowReport(@RequestBody @Valid  UserTrxnFlowReportReq   inUserTrxnFlowReportReq) {  
   JSONObject  respJSON  =    trxnService.getUserTrxnFlowReport(inUserTrxnFlowReportReq);  
   return  respJSON.toString();  
} 



@PostMapping(value="/user/graph", produces = "application/json") 
@ResponseBody   String        getTrxnUserGraphReport(@RequestBody @Valid  TrxnUserGraphReportReq    inTrxnUserGraphReportReq) {  
   JSONObject  respJSON  =    trxnService.getTrxnUserGraphReport(inTrxnUserGraphReportReq);  
   return  respJSON.toString();  
} 



@PostMapping(value="/user/trxn/flow/graph", produces = "application/json") 
@ResponseBody   String        getUserTrxnFlowGraphReport(@RequestBody @Valid  TrxnUserGraphReportReq    inTrxnUserGraphReportReq) {  
   JSONObject  respJSON  =    trxnService.getUserTrxnFlowGraphReport(inTrxnUserGraphReportReq);  
   return  respJSON.toString();  
} 



@PostMapping(value="/super/agent/trxn/stats", produces = "application/json") 
@ResponseBody   String        getSuperAgentTellerTrxnStats(@RequestBody @Valid   SuperAgentTellerTrxnReq  inSuperAgentTellerTrxnReq) {  
   JSONObject  respJSON  =    trxnService.getSuperAgentTellerTrxnStats(inSuperAgentTellerTrxnReq);  
   return  respJSON.toString();  
} 





}

