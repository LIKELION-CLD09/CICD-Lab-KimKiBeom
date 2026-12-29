package com.project2.reservation.domain.resource.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import jakarta.validation.constraints.NotNull;
import com.project2.reservation.domain.resource.enums.ResourceStatus;
import com.project2.reservation.domain.meetingroom.dto.MeetingRoomDto;
import com.project2.reservation.domain.equipment.dto.EquipmentDto;
import jakarta.validation.Valid;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResourceUpdateRequestDto {
    @NotNull
    private String name;

    private String description;

    @NotNull
    private String location;
    
    @NotNull
    private ResourceStatus status;
    
    @NotNull
    private Boolean requiresApproval;
    
    private String statusChangeReason;

    @Valid
    private MeetingRoomDto meetingRoom;

    @Valid
    private EquipmentDto equipment;
}
