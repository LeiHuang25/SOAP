package org.example.hotel.model;

public class Room {
    private Long id;
    private String type;
    private int bedCount;
    private double basePrice;
    private boolean available;
    private String imageUrl;  

    public Room() {}

    public Room(Long id, String type, int bedCount, double basePrice, boolean available) {
        this.id = id;
        this.type = type;
        this.bedCount = bedCount;
        this.basePrice = basePrice;
        this.available = available;
    }

    public Room(Long id, String type, int bedCount, double basePrice, boolean available, String imageUrl) {
        this.id = id;
        this.type = type;
        this.bedCount = bedCount;
        this.basePrice = basePrice;
        this.available = available;
        this.imageUrl = imageUrl;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public int getBedCount() { return bedCount; }
    public void setBedCount(int bedCount) { this.bedCount = bedCount; }

    public double getBasePrice() { return basePrice; }
    public void setBasePrice(double basePrice) { this.basePrice = basePrice; }

    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    
    public String getFullImageUrl() {
        if (imageUrl != null && !imageUrl.startsWith("http")) {
            return "http://localhost:8080" + imageUrl;
        }
        return imageUrl;
    }
}