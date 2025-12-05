package com.tl.spotcash.agencybanking.custommodels.event;

public class EventCheckoutResponse {

    private String responseCode;     // CBS response code
    private String responseMessage; // Success response object
    private String errorMessage;     // Error message if failed

    public EventCheckoutResponse() {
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


    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    @Override
    public String toString() {
        return "EventCheckoutResponse{" +
                "responseCode='" + responseCode + '\'' +
                ", responseMessage=" + responseMessage +
                ", errorMessage='" + errorMessage + '\'' +
                '}';
    }
}

