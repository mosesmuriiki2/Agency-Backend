package com.tl.spotcash.agencybanking.pojo;

public class EncryptedData {
    private String transTemp;

    private String data;
    private String deviceId;
    private String clientId;

    public EncryptedData() {}

    public EncryptedData(String transTemp) {
        this.transTemp = transTemp;
    }

    public String getTransTemp() {
        return transTemp;
    }

    public void setTransTemp(String transTemp) {
        this.transTemp = transTemp;
    }

    public String getData() {return data;}

    public void setData(String data) {this.data = data;}

    public String getDeviceId() { return deviceId; }

    public void setDeviceId(String deviceId) { this.deviceId = deviceId; }

    public String getClientId() { return clientId; }

    public void setClientId(String clientId) { this.clientId = clientId; }
}