package com.aero.aeroseat.repository;

import com.aero.aeroseat.entity.Seat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import jakarta.persistence.LockModeType;

import java.util.List;
import java.util.Optional;

public interface SeatRepository extends JpaRepository<Seat, Long> {

    List<Seat> findByFlightId(Long flightId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<Seat> findWithLockingById(Long id);
}
