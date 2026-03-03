package org.example.hotel.soap.model;

import jakarta.xml.bind.annotation.*;
import java.time.LocalDate;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "AvailabilityRequest", propOrder = {
    "agencyId",
    "agencyPassword",
    "checkIn",
    "checkOut",
    "peopleCount"
})
@XmlRootElement(name = "AvailabilityRequest", namespace = "http://example.org/hotel")
public class AvailabilityRequest {

    @XmlElement(required = true)
    protected String agencyId;

    @XmlElement(required = true)
    protected String agencyPassword;

    @XmlElement(required = true)
    protected String checkIn;  

    @XmlElement(required = true)
    protected String checkOut; 

    @XmlElement(required = true)
    protected int peopleCount;

    // Getters and Setters
    public String getAgencyId() { return agencyId; }
    public void setAgencyId(String value) { this.agencyId = value; }

    public String getAgencyPassword() { return agencyPassword; }
    public void setAgencyPassword(String value) { this.agencyPassword = value; }

    public String getCheckIn() { return checkIn; }
    public void setCheckIn(String value) { this.checkIn = value; }

    public String getCheckOut() { return checkOut; }
    public void setCheckOut(String value) { this.checkOut = value; }

    public int getPeopleCount() { return peopleCount; }
    public void setPeopleCount(int value) { this.peopleCount = value; }

    
    public LocalDate getCheckInAsLocalDate() {
        return LocalDate.parse(checkIn);
    }

    public LocalDate getCheckOutAsLocalDate() {
        return LocalDate.parse(checkOut);
    }
}