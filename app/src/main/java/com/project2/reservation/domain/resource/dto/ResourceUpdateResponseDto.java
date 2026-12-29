package com.project2.reservation.domain.resource.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import jakarta.validation.constraints.NotNull;
import com.project2.reservation.domain.resource.enums.ResourceType;
import com.project2.reservation.domain.resource.enums.ResourceStatus;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
public class ResourceUpdateResponseDto {
    @NotNull
    private Long resourceId;

    @NotNull
    private ResourceStatus status;

    @NotNull
    private Long affectedReservationsCount;
}
