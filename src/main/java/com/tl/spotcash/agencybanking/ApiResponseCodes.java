package com.tl.spotcash.agencybanking;

import lombok.Getter;

@Getter
public enum ApiResponseCodes {
    SUCCESS("00"),
    ERROR("01");

    private final String code;
    ApiResponseCodes(String code) {this.code = code;}
}
