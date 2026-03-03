package org.example.hotel.soap.model;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ReservationResponse", propOrder = {
    "status",
    "reservationReference",
    "message"
})
@XmlRootElement(name = "ReservationResponse", namespace = "http://example.org/hotel")
public class ReservationResponse {

    @XmlElement(required = true)
    protected String status;

    protected String reservationReference;

    @XmlElement(required = true)
    protected String message;

    // Getters and Setters
    public String getStatus() { return status; }
    public void setStatus(String value) { this.status = value; }

    public String getReservationReference() { return reservationReference; }
    public void setReservationReference(String value) { this.reservationReference = value; }

    public String getMessage() { return message; }
    public void setMessage(String value) { this.message = value; }
}