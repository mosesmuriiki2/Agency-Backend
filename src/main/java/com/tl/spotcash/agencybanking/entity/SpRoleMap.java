/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.tl.spotcash.agencybanking.entity;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;

/**
 *
 * @author liam
 */
@Entity
@Table(name = "SP_ROLE_MAP")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "SpRoleMap.findAll", query = "SELECT s FROM SpRoleMap s"),
    @NamedQuery(name = "SpRoleMap.findById", query = "SELECT s FROM SpRoleMap s WHERE s.id = :id"),
    @NamedQuery(name = "SpRoleMap.findByUserId", query = "SELECT s FROM SpRoleMap s WHERE s.userId = :userId"),
    @NamedQuery(name = "SpRoleMap.findByRoleId", query = "SELECT s FROM SpRoleMap s WHERE s.roleId = :roleId"),
    @NamedQuery(name = "SpRoleMap.findByCreationtime", query = "SELECT s FROM SpRoleMap s WHERE s.creationtime = :creationtime")})
public class SpRoleMap implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID")
    private BigDecimal id;
    @Column(name = "USER_ID")
    private BigInteger userId;
    @Column(name = "ROLE_ID")
    private BigInteger roleId;
    @Size(max = 255)
    @Column(name = "CREATIONTIME")
    private String creationtime;

    public SpRoleMap() {
    }

    public SpRoleMap(BigDecimal id) {
        this.id = id;
    }

    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public BigInteger getUserId() {
        return userId;
    }

    public void setUserId(BigInteger userId) {
        this.userId = userId;
    }

    public BigInteger getRoleId() {
        return roleId;
    }

    public void setRoleId(BigInteger roleId) {
        this.roleId = roleId;
    }

    public String getCreationtime() {
        return creationtime;
    }

    public void setCreationtime(String creationtime) {
        this.creationtime = creationtime;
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
        if (!(object instanceof SpRoleMap)) {
            return false;
        }
        SpRoleMap other = (SpRoleMap) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.tl.spotcash.agencybanking.entity.SpRoleMap[ id=" + id + " ]";
    }
    
}
