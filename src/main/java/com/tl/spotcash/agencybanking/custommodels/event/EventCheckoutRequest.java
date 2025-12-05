package com.tl.spotcash.agencybanking.custommodels.event;

public class EventCheckoutRequest {

    private String requestID;
    private String idNumber;
    private String agentDevicePhone;
    private String eventId;
    private String clientId;      // <-- add this
    private String storeUserId;   // <-- add this

    public EventCheckoutRequest() {
    }

    public EventCheckoutRequest(String requestID, String idNumber, String agentDevicePhone, String eventId, String clientId, String storeUserId) {
        this.requestID = requestID;
        this.idNumber = idNumber;
        this.agentDevicePhone = agentDevicePhone;
        this.eventId = eventId;
        this.clientId = clientId;
        this.storeUserId = storeUserId;
    }

    public String getRequestID() { return requestID; }
    public void setRequestID(String requestID) { this.requestID = requestID; }

    public String getIdNumber() { return idNumber; }
    public void setIdNumber(String idNumber) { this.idNumber = idNumber; }

    public String getAgentDevicePhone() { return agentDevicePhone; }
    public void setAgentDevicePhone(String agentDevicePhone) { this.agentDevicePhone = agentDevicePhone; }

    public String getEventId() { return eventId; }
    public void setEventId(String eventId) { this.eventId = eventId; }

    public String getClientId() { return clientId; }
    public void setClientId(String clientId) { this.clientId = clientId; }

    public String getStoreUserId() { return storeUserId; }
    public void setStoreUserId(String storeUserId) { this.storeUserId = storeUserId; }

    @Override
    public String toString() {
        return "EventCheckoutRequest{" +
                "requestID='" + requestID + '\'' +
                ", idNumber='" + idNumber + '\'' +
                ", agentDevicePhone='" + agentDevicePhone + '\'' +
                ", eventId='" + eventId + '\'' +
                ", clientId='" + clientId + '\'' +
                ", storeUserId='" + storeUserId + '\'' +
                '}';
    }
}
