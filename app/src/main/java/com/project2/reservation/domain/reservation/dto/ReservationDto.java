package com.project2.reservation.domain.reservation.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.project2.reservation.domain.resource.enums.ResourceType;
import com.project2.reservation.domain.resource.enums.ResourceStatus;
import com.project2.reservation.global.dto.StartEndTimeDto;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.Valid;
import com.project2.reservation.domain.reservation.enums.ReservationStatus;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ReservationDto {
    @NotNull
    private Long reservationId;
    @NotNull
    private Long resourceId;
    @NotNull
    private ResourceType resourceType;
    @NotNull
    private ResourceStatus resourceStatus;
    @NotNull
    private ReservationStatus reservationStatus;
    @Valid
    private StartEndTimeDto startEndTime;
}
