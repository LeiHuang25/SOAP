package org.example.hotel.model;

public class HotelPartner {
    private Long hotelId;
    private Long agencyId;
    private double agencyDiscount; 

    public HotelPartner() {}

    public HotelPartner(Long hotelId, Long agencyId, double agencyDiscount) {
        this.hotelId = hotelId;
        this.agencyId = agencyId;
        this.agencyDiscount = agencyDiscount;
    }

    // Getters and Setters
    public Long getHotelId() { return hotelId; }
    public void setHotelId(Long hotelId) { this.hotelId = hotelId; }

    public Long getAgencyId() { return agencyId; }
    public void setAgencyId(Long agencyId) { this.agencyId = agencyId; }

    public double getAgencyDiscount() { return agencyDiscount; }
    public void setAgencyDiscount(double agencyDiscount) { this.agencyDiscount = agencyDiscount; }
}