package com.aero.aeroseat.controller;

import com.aero.aeroseat.dto.reservation.CreateReservationRequest;
import com.aero.aeroseat.dto.reservation.ReservationResponse;
import com.aero.aeroseat.service.business.reservation.SeatReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final SeatReservationService reservationService;

    @PostMapping
    public ReservationResponse reserveSeats(@RequestBody CreateReservationRequest request) {
        return reservationService.reserveSeats(request);
    }
}
