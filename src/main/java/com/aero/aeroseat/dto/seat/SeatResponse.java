package com.aero.aeroseat.dto.seat;

import com.aero.aeroseat.entity.SeatStatus;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SeatResponse {
    private Long id;
    private String seatNumber;
    private String seatClass;  
    private SeatStatus status;
}
