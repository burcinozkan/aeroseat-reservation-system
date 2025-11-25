package com.aero.aeroseat.mapper;

import com.aero.aeroseat.dto.seat.SeatResponse;
import com.aero.aeroseat.entity.Seat;
import org.springframework.stereotype.Component;

@Component
public class SeatMapper {

    public SeatResponse toResponse(Seat seat) {
        return SeatResponse.builder()
                .id(seat.getId())
                .seatNumber(seat.getSeatNumber())
                .seatClass(seat.getSeatClass())   
                .status(seat.getStatus())
                .build();
    }
}
