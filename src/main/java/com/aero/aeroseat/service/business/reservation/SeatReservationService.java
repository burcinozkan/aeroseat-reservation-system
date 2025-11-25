package com.aero.aeroseat.service.business.reservation;

import com.aero.aeroseat.dto.reservation.CreateReservationRequest;
import com.aero.aeroseat.dto.reservation.ReservationResponse;
import com.aero.aeroseat.entity.Reservation;
import com.aero.aeroseat.entity.Seat;
import com.aero.aeroseat.entity.SeatStatus;
import com.aero.aeroseat.mapper.ReservationMapper;
import com.aero.aeroseat.repository.ReservationRepository;
import com.aero.aeroseat.repository.SeatRepository;
import com.aero.aeroseat.service.lock.RedisLockService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.redisson.api.RLock;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SeatReservationService {

    private final SeatRepository seatRepository;
    private final ReservationRepository reservationRepository;
    private final ReservationMapper reservationMapper;
    private final RedisLockService redisLockService;

    @Transactional
    public ReservationResponse reserveSeats(CreateReservationRequest request) {

        List<Long> seatIds = request.getSeatIds();

        // Redis lock list
        List<RLock> redisLocks = new ArrayList<>();

        try {
            //  (distributed lock)
            for (Long seatId : seatIds) {
                RLock lock = redisLockService.acquireLock("LOCK_SEAT_" + seatId);
                redisLocks.add(lock);
            }

            // 2) DB lock (Pessimistic Write)
            List<Seat> lockedSeats = seatIds.stream()
                    .map(id -> seatRepository.findWithLockingById(id)
                            .orElseThrow(() -> new EntityNotFoundException("Seat not found: " + id))
                    )
                    .toList();

            // 3) Double check 
            for (Seat seat : lockedSeats) {
                if (seat.getStatus() != SeatStatus.AVAILABLE) {
                    throw new IllegalStateException("Seat already reserved or sold: " + seat.getSeatNumber());
                }
            }

            // 4)  RESERVED 
            lockedSeats.forEach(seat -> seat.setStatus(SeatStatus.RESERVED));
            seatRepository.saveAll(lockedSeats);

            // 5) Create reservation record
            Reservation reservation = Reservation.builder()
                    .userId(request.getUserId())
                    .seats(lockedSeats)
                    .build();

            reservationRepository.save(reservation);

            // 6) Return DTO
            return reservationMapper.toResponse(reservation);

        } finally {
            // 7) Release Redis locks
            redisLocks.forEach(redisLockService::releaseLock);
        }
    }
}
