package com.project2.reservation.domain.resource.dto;

import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class ResourceDeleteResponseDto {
    private Long resourceId;
    private LocalDateTime deletedAt;
}
