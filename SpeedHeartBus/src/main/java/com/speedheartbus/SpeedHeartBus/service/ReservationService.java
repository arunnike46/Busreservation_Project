package com.speedheartbus.SpeedHeartBus.service;


import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.speedheartbus.SpeedHeartBus.entity.Reservation;
import com.speedheartbus.SpeedHeartBus.repository.ReservationRepository;

@Service
public class ReservationService {

    @Autowired
    private ReservationRepository reservationRepository;

    // Save Reservation
    public Reservation reserveTicket(Reservation reservation) {

        // Generate Reservation ID
        reservation.setReservationId(
                "RES-" + UUID.randomUUID().toString().substring(0, 8));

        // Default Values
        reservation.setTicketPrice(950);
        reservation.setBookingStatus("CONFIRMED");

        return reservationRepository.save(reservation);
    }

    // Get All Reservations
    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }
}
