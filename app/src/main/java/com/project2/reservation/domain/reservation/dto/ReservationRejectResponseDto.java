package com.project2.reservation.domain.reservation.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.validation.constraints.NotNull;
import com.project2.reservation.domain.reservation.enums.ReservationStatus;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ReservationRejectResponseDto {
    @NotNull
    private Long reservationId;
    @NotNull
    private ReservationStatus status;
    @NotNull
    private String rejectReason;
}
