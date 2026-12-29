package com.project2.reservation.domain.reservation.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotNull;
import com.project2.reservation.domain.resource.enums.ResourceType;
import com.project2.reservation.domain.reservation.enums.ReservationStatus;
import com.project2.reservation.global.dto.StartEndTimeDto;
import jakarta.validation.Valid;
import java.time.LocalDateTime;


@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ReservationDetailDto {
    @NotNull
    private Long reservationId;
    @NotNull
    private Long resourceId;
    @NotNull
    private String resourceName;
    @NotNull
    private ResourceType resourceType;
    @NotNull
    private String location;
    @Valid 
    private StartEndTimeDto startEndTime;
    @NotNull
    private String purpose;
    @NotNull
    private ReservationStatus status;
    private String rejectReason;
    private LocalDateTime returnedAt;
    private LocalDateTime canceledAt;
}
