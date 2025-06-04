package com.tl.spotcash.agencybanking.entity;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import java.math.BigDecimal;
import java.math.BigInteger;
@Entity
@Table(name = "SP_CLIENTS_APP_BRIDGE_CONFIGS")
@XmlRootElement
@NamedQueries({
        @NamedQuery(name = "SpClientsAppBridgeConfigs.findAll", query = "SELECT s FROM SpClientsAppBridgeConfigs s"),
        @NamedQuery(name = "SpClientsAppBridgeConfigs.findById", query = "SELECT s FROM SpClientsAppBridgeConfigs s WHERE s.id = :id"),
        @NamedQuery(name = "SpClientsAppBridgeConfigs.findByClientId", query = "SELECT s FROM SpClientsAppBridgeConfigs s WHERE s.clientId = :clientId"),
        @NamedQuery(name = "SpClientsAppBridgeConfigs.findByHostUrl", query = "SELECT s FROM SpClientsAppBridgeConfigs s WHERE s.hostUrl = :hostUrl"),
        @NamedQuery(name = "SpClientsAppBridgeConfigs.findByInTrash", query = "SELECT s FROM SpClientsAppBridgeConfigs s WHERE s.inTrash = :inTrash")})
public class SpClientsAppBridgeConfigs {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID")
    private BigDecimal id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "CLIENT_ID")
    private BigInteger clientId;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "BRIDGE_ENDPOINT_TYPE")
    private String bridgeEndpointType;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "HOST_URL")
    private String hostUrl;
    @Size(max = 255)
    @Column(name = "INTRASH")
    private String inTrash;
    @Size(max = 255)
    @Column(name = "USERNAME")
    private String username;
    @Size(max = 255)
    @Column(name = "PASSWORD")
    private String password;

    public SpClientsAppBridgeConfigs() {
    }

    public SpClientsAppBridgeConfigs(BigDecimal id) {
        this.id = id;
    }

    public SpClientsAppBridgeConfigs(BigDecimal id, BigInteger clientId, String bridgeEndpointType, String hostUrl) {
        this.id = id;
        this.clientId = clientId;
        this.bridgeEndpointType = bridgeEndpointType;
        this.hostUrl = hostUrl;
    }

    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public BigInteger getClientId() {
        return clientId;
    }

    public void setClientId(BigInteger clientId) {
        this.clientId = clientId;
    }

    public String getBridgeEndpointType() {
        return bridgeEndpointType;
    }

    public void setBridgeEndpointType(String bridgeEndpointType) {
        this.bridgeEndpointType = bridgeEndpointType;
    }

    public String getHostUrl() {
        return hostUrl;
    }

    public void setHostUrl(String hostUrl) {
        this.hostUrl = hostUrl;
    }

    public String getInTrash() {
        return inTrash;
    }

    public void setIntrash(String inTrash) {
        this.inTrash = inTrash;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof SpClientsAppBridgeConfigs)) {
            return false;
        }
        SpClientsAppBridgeConfigs other = (SpClientsAppBridgeConfigs) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "SpClientsAppBridgeConfigs{" +
                "id=" + id +
                ", clientId=" + clientId +
                ", bridgeEndpointType='" + bridgeEndpointType + '\'' +
                ", hostUrl='" + hostUrl + '\'' +
                '}';
    }
}
