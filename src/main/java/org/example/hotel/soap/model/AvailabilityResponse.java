package org.example.hotel.soap.model;

import jakarta.xml.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "AvailabilityResponse", propOrder = {
    "status",
    "offers"
})
@XmlRootElement(name = "AvailabilityResponse", namespace = "http://example.org/hotel")
public class AvailabilityResponse {

    @XmlElement(required = true)
    protected String status;

    @XmlElement(name = "offer")
    protected List<Offer> offers = new ArrayList<>();

    // Getters and Setters
    public String getStatus() { return status; }
    public void setStatus(String value) { this.status = value; }

    public List<Offer> getOffers() { return offers; }
    public void setOffers(List<Offer> value) { this.offers = value; }
}