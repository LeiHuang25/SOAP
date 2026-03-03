package org.example.hotel.soap.model;

import jakarta.xml.bind.annotation.*;
import java.time.LocalDate;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ReservationRequest", propOrder = {
    "agencyId",
    "agencyLogin",
    "agencyPassword",
    "offerId",
    "checkIn",
    "checkOut",
    "clientInfo"
})
@XmlRootElement(name = "ReservationRequest", namespace = "http://example.org/hotel")
public class ReservationRequest {

    @XmlElement(required = true)
    protected String agencyId;

    @XmlElement(required = true)
    protected String agencyLogin;

    @XmlElement(required = true)
    protected String agencyPassword;

    @XmlElement(required = true)
    protected long offerId;

    @XmlElement(required = true)
    protected String checkIn;  

    @XmlElement(required = true)
    protected String checkOut; 

    @XmlElement(required = true)
    protected ClientInfo clientInfo;

    // Getters and Setters
    public String getAgencyId() { return agencyId; }
    public void setAgencyId(String value) { this.agencyId = value; }

    public String getAgencyLogin() { return agencyLogin; }
    public void setAgencyLogin(String value) { this.agencyLogin = value; }

    public String getAgencyPassword() { return agencyPassword; }
    public void setAgencyPassword(String value) { this.agencyPassword = value; }

    public long getOfferId() { return offerId; }
    public void setOfferId(long value) { this.offerId = value; }

    public String getCheckIn() { return checkIn; }
    public void setCheckIn(String value) { this.checkIn = value; }

    public String getCheckOut() { return checkOut; }
    public void setCheckOut(String value) { this.checkOut = value; }

    public ClientInfo getClientInfo() { return clientInfo; }
    public void setClientInfo(ClientInfo value) { this.clientInfo = value; }

    
    public LocalDate getCheckInAsLocalDate() {
        return LocalDate.parse(checkIn);
    }

    public LocalDate getCheckOutAsLocalDate() {
        return LocalDate.parse(checkOut);
    }
}