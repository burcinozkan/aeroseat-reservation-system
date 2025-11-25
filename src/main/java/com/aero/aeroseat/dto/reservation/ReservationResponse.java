package com.aero.aeroseat.dto.reservation;

import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ReservationResponse {
    private Long reservationId;
    private Long userId;
    private List<Long> seatIds;
    private LocalDateTime createdAt;
}
