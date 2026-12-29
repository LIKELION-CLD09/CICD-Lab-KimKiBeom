package com.project2.reservation.domain.reservation.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.Valid;
import com.project2.reservation.global.dto.StartEndTimeDto;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ReservationCreateRequestDto {
    @NotNull
    private Long resourceId;
    @NotNull
    private String purpose;
    @Valid
    private StartEndTimeDto startEndTime;
}
