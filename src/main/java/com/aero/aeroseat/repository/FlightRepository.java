package com.aero.aeroseat.repository;

import com.aero.aeroseat.entity.Flight;

import org.springframework.data.jpa.repository.JpaRepository;
public interface FlightRepository extends JpaRepository<Flight, Long> {
    boolean existsByFlightNumber(String flightNumber);
    
}
