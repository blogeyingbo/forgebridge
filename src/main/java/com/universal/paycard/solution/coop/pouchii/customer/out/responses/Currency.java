/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.universal.paycard.solution.coop.pouchii.customer.out.responses;
 
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


/**
 *
 * @author BOLAJI-OGEYINGBO
 */
@JsonPropertyOrder({"name", "code", "symbol"}) 
public class Currency {
    
    @JsonProperty("name")
    private  String  name  =  "";
    
    @JsonProperty("code")
    private  String  code  =  "";
    
    @JsonProperty("symbol")
    private  String  symbol  =  ""; 
    
    
    
    public  String  getName(){
        return  name;
    }
    
    public  String  getCode(){
        return  code;
    }
    
    public  String  getSymbol(){
        return  symbol;
    }
    
     
    
    
    public  void  setName(String  inName){
           name = inName;
    }
    
    public  void  setCode(String  inCode){
           code = inCode;
    }
    
    public  void  setSymbol(String  inSymbol){
           symbol = inSymbol;
    }
    
    
    
    
    
}
