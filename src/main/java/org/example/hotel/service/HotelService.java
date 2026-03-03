package org.example.hotel.service;

import org.example.hotel.model.*;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class HotelService {
    
    private final List<Hotel> hotels = new ArrayList<>();
    private final List<Reservation> reservations = new ArrayList<>();
    private Long reservationCounter = 1L;
    private Long clientCounter = 1L;

    public HotelService() {
        initializeSampleData();
    }
    
    private void initializeSampleData() {
        // Création d'un hôtel à Paris
        Address address1 = new Address("France", "Paris", "Champs-Élysées", "123", 
                                      "Near Arc de Triomphe", "48.8738, 2.2950");
        Address address2 = new Address("France", "Paris", "Rue de Rivoli", "456", 
                                      "Near Louvre Museum", "48.8606, 2.3376");
        Address address3 = new Address("France", "Paris", "Boulevard Saint-Germain", "789", 
                                      "In Saint-Germain-des-Prés", "48.8530, 2.3320");

        // Créer l'Hôtel 1 : Hôtel de luxe
        Hotel hotel1 = new Hotel(1L, "Paris Excellence Hotel", address1, 5, new ArrayList<>());
        hotel1.getRooms().addAll(Arrays.asList(
            new Room(1L, "Single Room", 1, 120.0, true, "/images/room-single-luxury.jpg"),
            new Room(2L, "Double Room", 2, 200.0, true, "/images/room-double-luxury.jpg"),
            new Room(3L, "Deluxe Suite", 3, 350.0, true, "/images/suite-deluxe.jpg"),
            new Room(4L, "Presidential Suite", 4, 600.0, true, "/images/suite-presidential.jpg")
        ));

        // Créer un hôtel 2 : Hôtel de milieu de gamme
        Hotel hotel2 = new Hotel(2L, "Louvre Palace Hotel", address2, 4, new ArrayList<>());
        hotel2.getRooms().addAll(Arrays.asList(
            new Room(5L, "Single Room", 1, 80.0, true, "/images/room-single-standard.jpg"),
            new Room(6L, "Double Room", 2, 140.0, true, "/images/room-double-standard.jpg"),
            new Room(7L, "Family Room", 4, 220.0, true, "/images/room-family.jpg")
        ));

        // Créer un hôtel 3 : Hôtel économique
        Hotel hotel3 = new Hotel(3L, "Saint-Germain Inn", address3, 3, new ArrayList<>());
        hotel3.getRooms().addAll(Arrays.asList(
            new Room(8L, "Single Room", 1, 60.0, true, "/images/room-single-budget.jpg"),
            new Room(9L, "Double Room", 2, 100.0, true, "/images/room-double-budget.jpg"),
            new Room(10L, "Twin Room", 2, 95.0, true, "/images/room-twin.jpg")
        ));

        hotels.addAll(Arrays.asList(hotel1, hotel2, hotel3));
    }
    
    public List<Hotel> searchHotels(String city, LocalDate checkIn, LocalDate checkOut, 
                                   Double minPrice, Double maxPrice, Integer starRating, 
                                   Integer peopleCount) {
        
        // Créez une variable finale pour les expressions lambda.
        final int finalPeopleCount = (peopleCount != null) ? peopleCount : 1;
        final Integer finalStarRating = starRating;
        final String finalCity = city;
        final Double finalMinPrice = minPrice;
        final Double finalMaxPrice = maxPrice;
        
        return hotels.stream()
            .filter(hotel -> finalCity == null || hotel.getAddress().getCity().equalsIgnoreCase(finalCity))
            .filter(hotel -> finalStarRating == null || hotel.getStarRating() == finalStarRating)
            .map(hotel -> {
                // Filtrer les chambres disponibles pour chaque hôtel
                List<Room> availableRooms = hotel.getRooms().stream()
                    .filter(Room::isAvailable)
                    .filter(room -> room.getBedCount() >= finalPeopleCount)
                    .filter(room -> finalMinPrice == null || room.getBasePrice() >= finalMinPrice)
                    .filter(room -> finalMaxPrice == null || room.getBasePrice() <= finalMaxPrice)
                    .collect(Collectors.toList());
                
                // Ne retournez que dans les hôtels disposant de chambres disponibles.
                if (!availableRooms.isEmpty()) {
                	availableRooms.forEach(room -> {
                        if (room.getImageUrl() != null && !room.getImageUrl().startsWith("http")) {
                            room.setImageUrl("http://localhost:8080" + room.getImageUrl());
                        }else if (room.getImageUrl() == null) {
                            room.setImageUrl("http://localhost:8080/images/default-room.jpg");
                        }
                    });
                	
                    Hotel hotelCopy = new Hotel(hotel.getId(), hotel.getName(), 
                                              hotel.getAddress(), hotel.getStarRating(), 
                                              availableRooms);
                    return hotelCopy;
                }
                return null;
            })
            .filter(Objects::nonNull)
            .collect(Collectors.toList());
    }
    
    public Reservation makeReservation(Long hotelId, Long roomId, Client client, 
                                     LocalDate checkIn, LocalDate checkOut) {
        
        if (checkIn.isAfter(checkOut) || checkIn.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Invalid dates");
        }

        // Trouver des hôtels et des chambres
        Hotel hotel = hotels.stream()
            .filter(h -> h.getId().equals(hotelId))
            .findFirst()
            .orElseThrow(() -> new RuntimeException("Hotel not found"));

        Room room = hotel.getRooms().stream()
            .filter(r -> r.getId().equals(roomId))
            .findFirst()
            .orElseThrow(() -> new RuntimeException("Room not found"));

        if (!room.isAvailable()) {
            throw new RuntimeException("Room is not available");
        }

        
        client.setId(clientCounter++);

        
        long nights = checkOut.toEpochDay() - checkIn.toEpochDay();
        double totalPrice = room.getBasePrice() * nights;

        
        Reservation reservation = new Reservation();
        reservation.setId(reservationCounter++);
        reservation.setHotel(hotel);
        reservation.setRoom(room);
        reservation.setClient(client);
        reservation.setCheckInDate(checkIn);
        reservation.setCheckOutDate(checkOut);
        reservation.setTotalPrice(totalPrice);
        reservation.setReservationNumber("RES" + System.currentTimeMillis());

        // Indiquer que la chambre est indisponible
        room.setAvailable(false);

        reservations.add(reservation);
        return reservation;
    }
    
    public List<Reservation> getAllReservations() {
        return new ArrayList<>(reservations);
    }
    
    public List<Hotel> getAllHotels() {
        return new ArrayList<>(hotels);
    }
    
    public Optional<Hotel> getHotelById(Long id) {
        return hotels.stream()
            .filter(hotel -> hotel.getId().equals(id))
            .findFirst();
    }
}