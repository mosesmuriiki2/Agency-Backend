package com.tl.spotcash.agencybanking.custommodels.cbsIntegrator;

/**
 * Maps the class object to the response from cbs
 *
 */
public class CbsTransactionsResponseMapper {

    TransactionsReport transactions;
    String errorString;
    String responseCode;

    public TransactionsReport getTransactions() {
        return transactions;
    }

    public void setTransactions(TransactionsReport transactions) {
        this.transactions = transactions;
    }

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

}
