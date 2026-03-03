package org.example.hotel.controller;

import org.example.hotel.model.*;
import org.example.hotel.service.HotelService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/hotels")
public class HotelController {
    
    private final HotelService hotelService;
    
    public HotelController(HotelService hotelService) {
        this.hotelService = hotelService;
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<Hotel>> searchHotels(
            @RequestParam(required = false) String city,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate checkIn,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate checkOut,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(required = false) Integer starRating,
            @RequestParam(required = false) Integer peopleCount) {
        
        try {
            List<Hotel> hotels = hotelService.searchHotels(city, checkIn, checkOut, 
                                                         minPrice, maxPrice, starRating, peopleCount);
            return ResponseEntity.ok(hotels);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    
    
    @PostMapping("/reserve")
    public ResponseEntity<Reservation> makeReservation(@RequestBody ReservationRequest request) {
        try {
            System.out.println("=== DEMANDE DE RÉSERVATION REÇUE ===");
            System.out.println("Hotel ID: " + request.getHotelId());
            System.out.println("Room ID: " + request.getRoomId());
            System.out.println("Check-in: " + request.getCheckIn());
            System.out.println("Check-out: " + request.getCheckOut());
            
            if (request.getClient() != null) {
                System.out.println("Client: " + request.getClient().getFirstName() + " " + request.getClient().getLastName());
            } else {
                System.out.println("Client: NULL");
            }
            
            Reservation reservation = hotelService.makeReservation(
                request.getHotelId(), 
                request.getRoomId(), 
                request.getClient(), 
                request.getCheckIn(), 
                request.getCheckOut()
            );
            
            System.out.println("✅ Réservation créée: " + reservation.getReservationNumber());
            return ResponseEntity.ok(reservation);
            
        } catch (Exception e) {
            System.out.println("❌ Erreur de réservation: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/reservations")
    public ResponseEntity<List<Reservation>> getAllReservations() {
        return ResponseEntity.ok(hotelService.getAllReservations());
    }
    
    @GetMapping
    public ResponseEntity<List<Hotel>> getAllHotels() {
        return ResponseEntity.ok(hotelService.getAllHotels());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Hotel> getHotelById(@PathVariable Long id) {
        return hotelService.getHotelById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    // DTO for reservation request
    public static class ReservationRequest {
        private Long hotelId;
        private Long roomId;
        private Client client;
        private LocalDate checkIn;
        private LocalDate checkOut;
        
        // getters and setters
        public Long getHotelId() { return hotelId; }
        public void setHotelId(Long hotelId) { this.hotelId = hotelId; }
        
        public Long getRoomId() { return roomId; }
        public void setRoomId(Long roomId) { this.roomId = roomId; }
        
        public Client getClient() { return client; }
        public void setClient(Client client) { this.client = client; }
        
        public LocalDate getCheckIn() { return checkIn; }
        public void setCheckIn(LocalDate checkIn) { this.checkIn = checkIn; }
        
        public LocalDate getCheckOut() { return checkOut; }
        public void setCheckOut(LocalDate checkOut) { this.checkOut = checkOut; }
    }
}