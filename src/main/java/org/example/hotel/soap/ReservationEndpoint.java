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

@Endpoint
public class ReservationEndpoint {

    private static final String NAMESPACE_URI = "http://example.org/hotel";

    @Autowired
    private HotelService hotelService;

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "ReservationRequest")
    @ResponsePayload
    public ReservationResponse makeReservation(@RequestPayload ReservationRequest request) {
        
        ReservationResponse response = new ReservationResponse();

        // Vérifier l'identité de l'agence de voyages
        if (!isValidAgency(request.getAgencyId(), request.getAgencyLogin(), request.getAgencyPassword())) {
            response.setStatus("ERROR: Invalid agency credentials");
            return response;
        }

        try {
            // Extraire l'identifiant de l'hôtel et l'identifiant de la chambre
            long offerId = request.getOfferId();
            long hotelId = offerId / 100;
            long roomId = offerId % 100;

            // Créer des informations client
            Client client = new Client();
            client.setFirstName(request.getClientInfo().getFirstName());
            client.setLastName(request.getClientInfo().getLastName());
            client.setEmail(request.getClientInfo().getEmail());

            CreditCard creditCard = new CreditCard();
            creditCard.setCardNumber(request.getClientInfo().getCreditCardNumber());
            creditCard.setCardHolder(request.getClientInfo().getCardHolder());
            creditCard.setExpiryDate(request.getClientInfo().getExpiryDate());
            creditCard.setCvv(request.getClientInfo().getCvv());
            
            client.setCreditCard(creditCard);

            // date de conversion
            LocalDate checkIn = request.getCheckInAsLocalDate();
            LocalDate checkOut = request.getCheckOutAsLocalDate();

            // Créer une réservation
            Reservation reservation = hotelService.makeReservation(hotelId, roomId, client, checkIn, checkOut);

            response.setStatus("SUCCESS");
            response.setReservationReference(reservation.getReservationNumber());
            response.setMessage("Reservation confirmed for " + client.getFullName());

        } catch (Exception e) {
            response.setStatus("ERROR");
            response.setMessage("Reservation failed: " + e.getMessage());
        }

        return response;
    }

    private boolean isValidAgency(String agencyId, String login, String password) {
        return "agency1".equals(agencyId) && "user1".equals(login) && "pass123".equals(password);
    }
}