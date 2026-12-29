package com.project2.reservation.domain.resource.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.Valid;
import com.project2.reservation.domain.resource.enums.ResourceType;
import com.project2.reservation.domain.resource.enums.ResourceStatus;
import com.project2.reservation.domain.meetingroom.dto.MeetingRoomDto;
import com.project2.reservation.domain.equipment.dto.EquipmentDto;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ResourceCreateRequestDto {
    @NotNull
    private ResourceType resourceType;

    @NotNull
    private String name;

    private String description;

    @NotNull
    private String location;
    
    @NotNull
    private ResourceStatus status;
    
    @NotNull
    private Boolean requiresApproval;

    @Valid
    private MeetingRoomDto meetingRoom;

    @Valid
    private EquipmentDto equipment;
}
