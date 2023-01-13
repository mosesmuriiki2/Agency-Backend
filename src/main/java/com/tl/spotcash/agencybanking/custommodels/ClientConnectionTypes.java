package com.tl.spotcash.agencybanking.custommodels;

/**
 *
 * @author babaliam
 */
public enum ClientConnectionTypes {
    DIRECT_CONNECTION("VPN"),
    STAGED("STAGED"),
    ISO8583_CLIENT("ISO"),
    SOA_CLIENT("SOAP"),
    T24_CLIENT("T24"),
    UNKNOWN("");

    private String connectiontype;

    ClientConnectionTypes(String connectiontype) {
        this.connectiontype = connectiontype;
    }

    public String getconnectionType() {
        return connectiontype;

    }
}
