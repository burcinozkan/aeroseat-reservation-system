package com.aero.aeroseat.mapper;

import com.aero.aeroseat.dto.reservation.ReservationResponse;
import com.aero.aeroseat.entity.Reservation;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class ReservationMapper {

    public ReservationResponse toResponse(Reservation r) {
        return ReservationResponse.builder()
                .reservationId(r.getId())
                .userId(r.getUserId())
                .seatIds(
                        r.getSeats().stream()
                                .map(seat -> seat.getId())
                                .collect(Collectors.toList())
                )
                .createdAt(r.getCreatedAt())
                .build();
    }
}
