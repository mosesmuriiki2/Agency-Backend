
package com.tl.spotcash.agencybanking.adapter.SOAP.Spotcash.stubs;

import javax.xml.bind.annotation.*;


/**
 * <p>Java class for anonymous complex type.
 *
 * <p>The following schema fragment specifies the expected content contained within this class.
 *
 * <pre>
 * &lt;complexType&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="agentPhoneNo" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="responseMessage" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 *
 *
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
        "agentPhoneNo",
        "responseMessage"
})
@XmlRootElement(name = "GetAgentBalance")
public class GetAgentBalance {

    @XmlElement(required = true)
    protected String agentPhoneNo;
    @XmlElement(required = true)
    protected String responseMessage;

    /**
     * Gets the value of the agentPhoneNo property.
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getAgentPhoneNo() {
        return agentPhoneNo;
    }

    /**
     * Sets the value of the agentPhoneNo property.
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setAgentPhoneNo(String value) {
        this.agentPhoneNo = value;
    }

    /**
     * Gets the value of the responseMessage property.
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getResponseMessage() {
        return responseMessage;
    }

    /**
     * Sets the value of the responseMessage property.
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setResponseMessage(String value) {
        this.responseMessage = value;
    }

}