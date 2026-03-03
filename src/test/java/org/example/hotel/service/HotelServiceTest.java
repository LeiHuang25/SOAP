package org.example.hotel.service;

import org.example.hotel.model.Hotel;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class HotelServiceTest {

    @Autowired
    private HotelService hotelService;

    @Test
    void testHotelSearch() {
        System.out.println("=== TESTING HOTEL SEARCH ===");
        
        List<Hotel> hotels = hotelService.searchHotels(
            "Paris", 
            LocalDate.of(2024, 1, 15), 
            LocalDate.of(2024, 1, 20), 
            null, null, null, 2
        );
        
        assertFalse(hotels.isEmpty(), "Should find hotels in Paris");
        
        System.out.println("Found " + hotels.size() + " hotels in Paris");
        for (Hotel hotel : hotels) {
            System.out.println(" " + hotel.getName() + 
                " - " + hotel.getStarRating() + " stars - " + 
                hotel.getRooms().size() + " rooms available");
            
            final Hotel finalHotel = hotel; 
            assertFalse(finalHotel.getRooms().isEmpty(), "Hotel should have available rooms");
            finalHotel.getRooms().forEach(room -> {
                assertTrue(room.isAvailable(), "Room should be available");
                assertTrue(room.getBedCount() >= 2, "Room should accommodate at least 2 people");
            });
        }
        
        System.out.println(" Hotel search test passed!");
    }

    @Test
    void testPriceFilter() {
        System.out.println("=== TESTING PRICE FILTER ===");
        
        List<Hotel> hotels = hotelService.searchHotels(
            "Paris", 
            LocalDate.of(2024, 1, 15), 
            LocalDate.of(2024, 1, 20), 
            100.0, 200.0, null, 1
        );
        
        System.out.println("Found " + hotels.size() + " hotels in price range 100-200");
        
        final double minPrice = 100.0; 
        final double maxPrice = 200.0;
        
        hotels.forEach(hotel -> {
            hotel.getRooms().forEach(room -> {
                assertTrue(room.getBasePrice() >= minPrice && room.getBasePrice() <= maxPrice, 
                    "Room price should be between 100 and 200");
            });
        });
        
        System.out.println(" Price filter test passed!");
    }
}