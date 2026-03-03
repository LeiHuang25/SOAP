package org.example.hotel.model;

public class Address {
    private String country;
    private String city;
    private String street;
    private String number;
    private String landmark;
    private String gpsPosition;

    public Address() {}

    public Address(String country, String city, String street, String number, String landmark, String gpsPosition) {
        this.country = country;
        this.city = city;
        this.street = street;
        this.number = number;
        this.landmark = landmark;
        this.gpsPosition = gpsPosition;
    }

    // Getters and Setters
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getStreet() { return street; }
    public void setStreet(String street) { this.street = street; }

    public String getNumber() { return number; }
    public void setNumber(String number) { this.number = number; }

    public String getLandmark() { return landmark; }
    public void setLandmark(String landmark) { this.landmark = landmark; }

    public String getGpsPosition() { return gpsPosition; }
    public void setGpsPosition(String gpsPosition) { this.gpsPosition = gpsPosition; }

    @Override
    public String toString() {
        return number + " " + street + ", " + city + ", " + country;
    }
}