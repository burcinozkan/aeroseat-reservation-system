package com.aero.aeroseat.dto.flight;

import lombok.*;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateFlightRequest {
    private String flightNumber;
    private String departure;
    private String arrival;
    private Integer capacity;
}
