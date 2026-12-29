package com.project2.reservation.global.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.Builder;
import jakarta.validation.constraints.NotNull;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@ValidStartEndTime
public class StartEndTimeDto {
    @NotNull
    private LocalDateTime startDateTime;

    @NotNull
    private LocalDateTime endDateTime;

    public static StartEndTimeDto build(LocalDateTime startDateTime, LocalDateTime endDateTime) {
        return StartEndTimeDto.builder()
            .startDateTime(startDateTime)
            .endDateTime(endDateTime)
            .build();
    }
}
