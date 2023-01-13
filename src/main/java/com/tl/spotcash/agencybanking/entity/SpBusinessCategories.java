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
import java.util.Date;

/**
 *
 * @author liam
 */
@Entity
@Table(name = "SP_BUSINESS_CATEGORIES")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "SpBusinessCategories.findAll", query = "SELECT s FROM SpBusinessCategories s"),
    @NamedQuery(name = "SpBusinessCategories.findById", query = "SELECT s FROM SpBusinessCategories s WHERE s.id = :id"),
    @NamedQuery(name = "SpBusinessCategories.findByTitle", query = "SELECT s FROM SpBusinessCategories s WHERE s.title = :title"),
    @NamedQuery(name = "SpBusinessCategories.findByDescription", query = "SELECT s FROM SpBusinessCategories s WHERE s.description = :description"),
    @NamedQuery(name = "SpBusinessCategories.findByStatus", query = "SELECT s FROM SpBusinessCategories s WHERE s.status = :status"),
    @NamedQuery(name = "SpBusinessCategories.findByIntrash", query = "SELECT s FROM SpBusinessCategories s WHERE s.intrash = :intrash"),
    @NamedQuery(name = "SpBusinessCategories.findByDateCreated", query = "SELECT s FROM SpBusinessCategories s WHERE s.dateCreated = :dateCreated")})
public class SpBusinessCategories implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID")
    private BigDecimal id;
    @Size(max = 255)
    @Column(name = "TITLE")
    private String title;
    @Size(max = 255)
    @Column(name = "DESCRIPTION")
    private String description;
    @Column(name = "STATUS")
    private BigInteger status;
    @Size(max = 255)
    @Column(name = "INTRASH")
    private String intrash;
    @Column(name = "DATE_CREATED")
    @Temporal(TemporalType.TIMESTAMP)
    private Date dateCreated;

    public SpBusinessCategories() {
    }

    public SpBusinessCategories(BigDecimal id) {
        this.id = id;
    }

    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigInteger getStatus() {
        return status;
    }

    public void setStatus(BigInteger status) {
        this.status = status;
    }

    public String getIntrash() {
        return intrash;
    }

    public void setIntrash(String intrash) {
        this.intrash = intrash;
    }

    public Date getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(Date dateCreated) {
        this.dateCreated = dateCreated;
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
        if (!(object instanceof SpBusinessCategories)) {
            return false;
        }
        SpBusinessCategories other = (SpBusinessCategories) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.tl.spotcash.agencybanking.entity.SpBusinessCategories[ id=" + id + " ]";
    }
    
}
