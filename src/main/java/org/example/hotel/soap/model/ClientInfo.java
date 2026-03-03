package org.example.hotel.soap.model;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ClientInfo", propOrder = {
    "firstName",
    "lastName",
    "email",
    "creditCardNumber",
    "cardHolder",
    "expiryDate",
    "cvv"
})
public class ClientInfo {

    @XmlElement(required = true)
    protected String firstName;

    @XmlElement(required = true)
    protected String lastName;

    @XmlElement(required = true)
    protected String email;

    @XmlElement(required = true)
    protected String creditCardNumber;

    @XmlElement(required = true)
    protected String cardHolder;

    @XmlElement(required = true)
    protected String expiryDate;

    @XmlElement(required = true)
    protected String cvv;

    // Getters and Setters
    public String getFirstName() { return firstName; }
    public void setFirstName(String value) { this.firstName = value; }

    public String getLastName() { return lastName; }
    public void setLastName(String value) { this.lastName = value; }

    public String getEmail() { return email; }
    public void setEmail(String value) { this.email = value; }

    public String getCreditCardNumber() { return creditCardNumber; }
    public void setCreditCardNumber(String value) { this.creditCardNumber = value; }

    public String getCardHolder() { return cardHolder; }
    public void setCardHolder(String value) { this.cardHolder = value; }

    public String getExpiryDate() { return expiryDate; }
    public void setExpiryDate(String value) { this.expiryDate = value; }

    public String getCvv() { return cvv; }
    public void setCvv(String value) { this.cvv = value; }
}