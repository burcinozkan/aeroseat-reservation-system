package com.aero.aeroseat.controller;

import com.aero.aeroseat.dto.flight.CreateFlightRequest;
import com.aero.aeroseat.dto.flight.FlightResponse;
import com.aero.aeroseat.entity.Flight;
import com.aero.aeroseat.mapper.FlightMapper;
import com.aero.aeroseat.repository.FlightRepository;
import com.aero.aeroseat.service.business.FlightService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/flights")
@RequiredArgsConstructor
public class FlightController {

    private final FlightService flightService;
    private final FlightRepository flightRepository;
    private final FlightMapper flightMapper;

    @GetMapping
    public List<FlightResponse> getAllFlights() {
        return flightService.getAllFlights();
    }

    @PostMapping
    public FlightResponse createFlight(@RequestBody CreateFlightRequest request) {
        Flight flight = Flight.builder()
                .flightNumber(request.getFlightNumber())
                .departure(request.getDeparture())
                .arrival(request.getArrival())
                .capacity(request.getCapacity())
                .build();

        flightRepository.save(flight);
        return flightMapper.toResponse(flight);
    }
}
