package com.tl.spotcash.agencybanking.pojo;

public class EncryptedData {
    private String transTemp;

    private String data;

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
}