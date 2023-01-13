package com.tl.spotcash.agencybanking.custommodels.cbsIntegrator;

/**
 *
 * @author clifford.owino
 */
public class CbsAccountsResponseMapper {
    
    CustomerAccounts accounts;
    String errorString;
    String responseCode;
    String encryptedAccounts;


    public CustomerAccounts getAccounts() {
        return accounts;
    }

    public void setAccounts(CustomerAccounts accounts) {
        this.accounts = accounts;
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

    public String getEncryptedAccounts() {
        return encryptedAccounts;
    }

    public void setEncryptedAccounts(String encryptedAccounts) {
        this.encryptedAccounts = encryptedAccounts;
    }
}
