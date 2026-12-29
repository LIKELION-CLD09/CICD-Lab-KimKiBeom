package com.project2.reservation.domain.reservation.dto;

import java.time.LocalDateTime;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReservationReturnResponseDto {
    private Long reservationId;
    private LocalDateTime returnedAt;
}
