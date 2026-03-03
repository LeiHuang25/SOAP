package org.example.hotel.soap.model;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Offer", propOrder = {
    "offerId",
    "roomType", 
    "bedCount",
    "availableDate",
    "price",
    "hotelName",
    "imageUrl"  
})
public class Offer {

    @XmlElement(required = true)
    protected long offerId;

    @XmlElement(required = true)
    protected String roomType;

    @XmlElement(required = true)
    protected int bedCount;

    @XmlElement(required = true)
    protected String availableDate;

    @XmlElement(required = true)
    protected double price;

    @XmlElement(required = true)
    protected String hotelName;

    @XmlElement(required = false)  
    protected String imageUrl;

    // Getters and Setters
    public long getOfferId() { return offerId; }
    public void setOfferId(long value) { this.offerId = value; }

    public String getRoomType() { return roomType; }
    public void setRoomType(String value) { this.roomType = value; }

    public int getBedCount() { return bedCount; }
    public void setBedCount(int value) { this.bedCount = value; }

    public String getAvailableDate() { return availableDate; }
    public void setAvailableDate(String value) { this.availableDate = value; }

    public double getPrice() { return price; }
    public void setPrice(double value) { this.price = value; }

    public String getHotelName() { return hotelName; }
    public void setHotelName(String value) { this.hotelName = value; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String value) { this.imageUrl = value; }
}