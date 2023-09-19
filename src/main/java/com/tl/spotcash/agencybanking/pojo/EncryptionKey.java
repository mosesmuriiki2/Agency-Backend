package com.tl.spotcash.agencybanking.pojo;

import lombok.Data;

@Data
public class EncryptionKey {
    private String deviceId;
    private String key;
    private String clientId;
}
