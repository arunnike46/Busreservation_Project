package com.speedheartbus.SpeedHeartBus.contoller;


import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.speedheartbus.SpeedHeartBus.entity.Reservation;
import com.speedheartbus.SpeedHeartBus.service.ReservationService;

@RestController
public class ReservationController {

    @Autowired
    private ReservationService reservationService;

    // POST API
    @PostMapping("/reserveTicket")
    public Map<String, Object> reserveTicket(
            @RequestBody Reservation reservation) {

        Reservation savedReservation =
                reservationService.reserveTicket(reservation);

        Map<String, Object> response = new HashMap<>();

        response.put("message", "Ticket Reserved Successfully");
        response.put("reservationId",
                savedReservation.getReservationId());
        response.put("passengerName",
                savedReservation.getPassengerName());
        response.put("busNumber",
                savedReservation.getBusNumber());
        response.put("fromPlace",
                savedReservation.getFromPlace());
        response.put("toPlace",
                savedReservation.getToPlace());
        response.put("seatNumber",
                savedReservation.getSeatNumber());
        response.put("ticketPrice",
                savedReservation.getTicketPrice());
        response.put("bookingStatus",
                savedReservation.getBookingStatus());

        return response;
    }

    // GET API
    @GetMapping("/getReservations")
    public List<Reservation> getReservations() {

        return reservationService.getAllReservations();
    }
}
