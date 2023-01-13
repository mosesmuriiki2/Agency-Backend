package com.tl.spotcash.agencybanking.custommodels.cbsIntegrator;

/**
 *
 * @author mwendwakelvin
 */
public class CbsResponseMapper {

    String errorString;
    String responseCode;
    String responseMessage;

    public String getErrorString() {
        return errorString;
    }

    public void setErrorString(String errorString) {
        this.errorString = errorString;
    }

    public String getResponseCode() {
        return responseCode;
    }

    public void setResponseCode(String responseCode) {
        this.responseCode = responseCode;
    }

    public String getResponseMessage() {
        return responseMessage;
    }

    public void setResponseMessage(String responseMessage) {
        this.responseMessage = responseMessage;
    }
}