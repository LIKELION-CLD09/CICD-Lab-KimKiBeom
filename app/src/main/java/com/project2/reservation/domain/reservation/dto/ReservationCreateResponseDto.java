package com.project2.reservation.domain.reservation.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.project2.reservation.global.dto.StartEndTimeDto;
import com.project2.reservation.domain.reservation.enums.ReservationStatus;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ReservationCreateResponseDto {
    private Long reservationId;
    private Long resourceId;
    private String purpose;
    private ReservationStatus status;
    private StartEndTimeDto startEndTime;
}
