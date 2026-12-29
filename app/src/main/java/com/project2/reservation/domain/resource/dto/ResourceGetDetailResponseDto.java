package com.project2.reservation.domain.resource.dto;

import com.project2.reservation.domain.resource.enums.ResourceType;
import com.project2.reservation.domain.resource.enums.ResourceStatus;
import com.project2.reservation.global.dto.StartEndTimeDto;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.project2.reservation.domain.meetingroom.dto.MeetingRoomDto;
import com.project2.reservation.domain.equipment.dto.EquipmentDto;
import lombok.Builder;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ResourceGetDetailResponseDto {
    private Long resourceId;
    private ResourceType resourceType;
    private String name;
    private String description;
    private String location;
    private ResourceStatus status;
    private boolean requiresApproval;
    private List<StartEndTimeDto> unavailableTimes;
    private MeetingRoomDto meetingRoom;
    private EquipmentDto equipment;
}
