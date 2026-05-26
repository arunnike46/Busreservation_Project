package com.speedheartbus.SpeedHeartBus.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.speedheartbus.SpeedHeartBus.entity.Reservation;

public interface ReservationRepository
        extends JpaRepository<Reservation, Long> {

}