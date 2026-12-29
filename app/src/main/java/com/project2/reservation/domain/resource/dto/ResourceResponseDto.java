package com.project2.reservation.domain.resource.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import com.project2.reservation.domain.resource.enums.ResourceType;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResourceResponseDto {

    @NotNull
    private Long resourceId;

    @NotNull
    private ResourceType resourceType;

    @NotNull
    private String name;

    @NotNull
    private String location;

    @NotNull
    private boolean requiredApproval;
}
