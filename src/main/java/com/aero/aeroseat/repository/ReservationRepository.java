package com.aero.aeroseat.repository;
import com.aero.aeroseat.entity.Reservation;

import org.springframework.data.jpa.repository.JpaRepository;
public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    
}
