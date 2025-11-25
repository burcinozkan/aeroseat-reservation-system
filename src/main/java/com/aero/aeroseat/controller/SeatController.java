package com.aero.aeroseat.controller;

import com.aero.aeroseat.dto.seat.SeatResponse;
import com.aero.aeroseat.service.business.SeatService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/seats")
@RequiredArgsConstructor
public class SeatController {

    private final SeatService seatService;

    @GetMapping("/flight/{flightId}")
    public List<SeatResponse> getSeatsByFlight(@PathVariable Long flightId) {
        return seatService.getSeatsByFlight(flightId);
    }
}
