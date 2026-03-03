package org.example.hotel.model;

import java.util.List;

public class Hotel {
    private Long id;
    private String name;
    private Address address;
    private int starRating;
    private List<Room> rooms;

    public Hotel() {}

    public Hotel(Long id, String name, Address address, int starRating, List<Room> rooms) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.starRating = starRating;
        this.rooms = rooms;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Address getAddress() { return address; }
    public void setAddress(Address address) { this.address = address; }

    public int getStarRating() { return starRating; }
    public void setStarRating(int starRating) { this.starRating = starRating; }

    public List<Room> getRooms() { return rooms; }
    public void setRooms(List<Room> rooms) { this.rooms = rooms; }
}