package org.example.hotel.soap;

import org.example.hotel.model.*;
import org.example.hotel.service.HotelService;
import org.example.hotel.soap.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Endpoint
public class AvailabilityEndpoint {

    private static final String NAMESPACE_URI = "http://example.org/hotel";

    @Autowired
    private HotelService hotelService;

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "AvailabilityRequest")
    @ResponsePayload
    public AvailabilityResponse checkAvailability(@RequestPayload AvailabilityRequest request) {
        
        // Vérifier l'identité de l'agence de voyages
        if (!isValidAgency(request.getAgencyId(), request.getAgencyPassword())) {
            AvailabilityResponse response = new AvailabilityResponse();
            response.setStatus("ERROR: Invalid agency credentials");
            return response;
        }

        try {
            // Utilisez des méthodes auxiliaires pour convertir les dates
            LocalDate checkIn = request.getCheckInAsLocalDate();
            LocalDate checkOut = request.getCheckOutAsLocalDate();

            // Rechercher des chambres disponibles
            List<Hotel> availableHotels = hotelService.searchHotels(
                null, 
                checkIn,
                checkOut,
                null, null, null, request.getPeopleCount()
            );

            AvailabilityResponse response = new AvailabilityResponse();
            response.setStatus("SUCCESS");

            // Convertir les chambres disponibles en liste d'offres
            List<Offer> offers = availableHotels.stream()
            	    .flatMap(hotel -> hotel.getRooms().stream()
            	        .map(room -> {
            	            Offer offer = new Offer();
            	            offer.setOfferId(hotel.getId() * 100 + room.getId());
            	            offer.setRoomType(room.getType());
            	            offer.setBedCount(room.getBedCount());
            	            offer.setAvailableDate(request.getCheckIn());
            	            offer.setPrice(calculateAgencyPrice(room.getBasePrice(), request.getAgencyId()));
            	            offer.setHotelName(hotel.getName());
            	            
            	            // Définir l'URL de l'image
            	            if (room.getImageUrl() != null) {
            	                offer.setImageUrl("http://localhost:8080" + room.getImageUrl());
            	            } else {
            	                
            	                offer.setImageUrl("http://localhost:8080/images/default-room.jpg");
            	            }
            	            
            	            return offer;
            	        }))
            	    .collect(Collectors.toList());

            response.getOffers().addAll(offers);
            return response;
            
        } catch (Exception e) {
            AvailabilityResponse response = new AvailabilityResponse();
            response.setStatus("ERROR: " + e.getMessage());
            return response;
        }
    }

    private boolean isValidAgency(String agencyId, String password) {
        // Simplifiez la vérification
        return "agency1".equals(agencyId) && "password123".equals(password);
    }

    private double calculateAgencyPrice(double basePrice, String agencyId) {
        double discount = 1.0;
        if ("agency1".equals(agencyId)) {
            discount = 0.9;
        } else if ("agency2".equals(agencyId)) {
            discount = 0.85;
        }
        return basePrice * discount;
    }
}