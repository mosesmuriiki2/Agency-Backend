package com.tl.spotcash.agencybanking.custommodels.cbsIntegrator;

/**
 *
 * @author clifford.owino
 */
public enum ResponseCodes {
    SUCCESS("000"),
    STANDARD_SUCCESS("00"),
    REVERSE_FAIL("59"),
    FAIL("14");

    private final String responseCode;

    private ResponseCodes(String responseCode) {
        this.responseCode = responseCode;
    }

    public String getResponseCode() {
        return this.responseCode;
    }
}
