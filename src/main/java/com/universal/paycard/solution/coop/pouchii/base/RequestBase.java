/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.universal.paycard.solution.coop.pouchii.base;

import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 *
 * @author bolaj
 */
public class RequestBase {
    
   private  String  requestChannelId = "FORGE";
    private  String  requestChannel = "Api";
    private  String  requestChannelType = "Integrator";
    private  String  requestApplicationCode = "POUCHII";
    private  String  requestApplicationModule = "INTEGRATOR";
    private  String  requestPartnerCode = "FORGE"; 
    
    @JsonIgnore
    public  String  requestReference;

    /**
     * @return the requestChannelId
     */
    public String getRequestChannelId() {
        return requestChannelId;
    }

    /**
     * @param requestChannelId the requestChannelId to set
     */
    public void setRequestChannelId(String requestChannelId) {
        this.requestChannelId = requestChannelId;
    }

    /**
     * @return the requestChannel
     */
    public String getRequestChannel() {
        return requestChannel;
    }

    /**
     * @param requestChannel the requestChannel to set
     */
    public void setRequestChannel(String requestChannel) {
        this.requestChannel = requestChannel;
    }

    /**
     * @return the requestChannelType
     */
    public String getRequestChannelType() {
        return requestChannelType;
    }

    /**
     * @param requestChannelType the requestChannelType to set
     */
    public void setRequestChannelType(String requestChannelType) {
        this.requestChannelType = requestChannelType;
    }

    /**
     * @return the requestApplicationCode
     */
    public String getRequestApplicationCode() {
        return requestApplicationCode;
    }

    /**
     * @param requestApplicationCode the requestApplicationCode to set
     */
    public void setRequestApplicationCode(String requestApplicationCode) {
        this.requestApplicationCode = requestApplicationCode;
    }

    /**
     * @return the requestApplicationModule
     */
    public String getRequestApplicationModule() {
        return requestApplicationModule;
    }

    /**
     * @param requestApplicationModule the requestApplicationModule to set
     */
    public void setRequestApplicationModule(String requestApplicationModule) {
        this.requestApplicationModule = requestApplicationModule;
    }

    /**
     * @return the requestPartnerCode
     */
    public String getRequestPartnerCode() {
        return requestPartnerCode;
    }

    /**
     * @param requestPartnerCode the requestPartnerCode to set
     */
    public void setRequestPartnerCode(String requestPartnerCode) {
        this.requestPartnerCode = requestPartnerCode;
    }
        
     
    
    
}
