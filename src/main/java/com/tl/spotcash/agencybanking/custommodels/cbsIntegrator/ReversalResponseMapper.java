package com.tl.spotcash.agencybanking.custommodels.cbsIntegrator;

/**
 *
 * @author mwendwakelvin
 */
public class ReversalResponseMapper {

    String responseCode;
    String responseMessage;
    String transactionId;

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

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }
}
