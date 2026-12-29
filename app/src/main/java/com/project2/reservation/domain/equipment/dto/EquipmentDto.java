package com.project2.reservation.domain.equipment.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EquipmentDto {
    @NotNull
    private String category;

    @NotNull
    private String modelName;

    @NotNull
    private String assetCode;
}
