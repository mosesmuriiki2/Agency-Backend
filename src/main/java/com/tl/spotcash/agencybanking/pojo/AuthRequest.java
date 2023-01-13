package com.tl.spotcash.agencybanking.pojo;

public class AuthRequest {
    //@NotNull @Length(min = 10, max = 12)
    private String msisdn;

    //@NotNull @Length(min = 4)
    private String password;
    private String uniqueId;
    private String latitude;
    private String longitude;
    private String locality;

    public String getLatitude() {
        return latitude;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }

    public String getLongitude() {
        return longitude;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }

    public String getLocality() {
        return locality;
    }

    public void setLocality(String locality) {
        this.locality = locality;
    }

    public String getUniqueId() {
        return uniqueId;
    }

    public void setUniqueId(String uniqueId) {
        this.uniqueId = uniqueId;
    }

    private String deviceId;
    public String getMsisdn() {return msisdn;}

    public void setMsisdn(String msisdn) {this.msisdn = msisdn;}

    public String getPassword() {return password;}

    public void setPassword(String password) {this.password = password;}

    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }
}
