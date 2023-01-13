package com.tl.spotcash.agencybanking.adapter.ISO.models;

/**
 *
 * @author babaliam
 */
public enum HostParameters {
    HAS_ISO_LENGTH("YES"),
    HAS_NO_ISOLENGTH("NO"),
    UNKNOWN("");

    private String isolength;

    HostParameters(String isolength) {
        this.isolength = isolength;
    }

    public String iso_length_required() {
        return isolength;
    }
}
