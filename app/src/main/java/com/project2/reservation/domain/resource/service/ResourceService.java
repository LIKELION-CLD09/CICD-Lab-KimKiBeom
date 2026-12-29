package com.project2.reservation.domain.resource.service;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import com.project2.reservation.domain.resource.repository.ResourceRepository;
import org.springframework.transaction.annotation.Transactional;
import com.project2.reservation.domain.resource.dto.ResourceCreateRequestDto;
import com.project2.reservation.domain.resource.entity.ResourceEntity;
import com.project2.reservation.domain.meetingroom.entity.MeetingRoomEntity;
import com.project2.reservation.domain.meetingroom.repository.MeetingRoomRepository;
import com.project2.reservation.domain.equipment.entity.EquipmentEntity;
import com.project2.reservation.domain.resource.enums.ResourceType;
import com.project2.reservation.domain.equipment.repository.EquipmentRepository;
import com.project2.reservation.global.error.custom.BusinessException;
import com.project2.reservation.global.error.ErrorCode;
import com.project2.reservation.domain.resource.dto.ResourceResponseDto;
import com.project2.reservation.domain.resource.dto.ResourceUpdateRequestDto;
import com.project2.reservation.domain.resource.dto.ResourceUpdateResponseDto;
import com.project2.reservation.domain.resource.enums.ResourceStatus;
import com.project2.reservation.domain.reservation.entity.ReservationEntity;
import com.project2.reservation.domain.reservation.repository.ReservationRepository;
import com.project2.reservation.domain.reservation.enums.ReservationStatus;
import com.project2.reservation.domain.user.repository.UserRepository;
import java.util.List;
import java.time.LocalDateTime;
import com.project2.reservation.global.security.CustomUserDetails;
import com.project2.reservation.domain.resource.dto.ResourceDeleteResponseDto;
import java.util.ArrayList;
import com.project2.reservation.domain.resource.dto.ResourceGetDetailResponseDto;
import com.project2.reservation.global.dto.StartEndTimeDto;
import com.project2.reservation.domain.meetingroom.entity.MeetingRoomEntity;
import com.project2.reservation.domain.equipment.entity.EquipmentEntity;
import com.project2.reservation.domain.equipment.dto.EquipmentDto;
import com.project2.reservation.domain.meetingroom.dto.MeetingRoomDto;


@Service
@RequiredArgsConstructor
public class ResourceService {

    private final ResourceRepository resourceRepository;
    private final MeetingRoomRepository meetingRoomRepository;
    private final EquipmentRepository equipmentRepository;
    private final ReservationRepository reservationRepository;
    private final UserRepository userRepository;
    
    @Transactional
    public ResourceResponseDto createResource(ResourceCreateRequestDto resourceCreateRequestDto) { 
        
        ResourceEntity resource = ResourceEntity.builder()
            .resourceType(resourceCreateRequestDto.getResourceType())
            .name(resourceCreateRequestDto.getName())
            .description(resourceCreateRequestDto.getDescription())
            .location(resourceCreateRequestDto.getLocation())
            .status(resourceCreateRequestDto.getStatus())
            .requiresApproval(resourceCreateRequestDto.getRequiresApproval())
            .build();
        
        resourceRepository.save(resource);

        if (resourceCreateRequestDto.getResourceType() == ResourceType.MEETING_ROOM) {
            MeetingRoomEntity meetingRoom = MeetingRoomEntity.builder()
                .resource(resource)
                .capacity(resourceCreateRequestDto.getMeetingRoom().getCapacity())
                .build();
            meetingRoomRepository.save(meetingRoom);
        } 
        else {
            if(!equipmentRepository.existsByAssetCode(resourceCreateRequestDto.getEquipment().getAssetCode())) {
                EquipmentEntity equipment = EquipmentEntity.builder()
                    .resource(resource)
                    .category(resourceCreateRequestDto.getEquipment().getCategory())
                    .modelName(resourceCreateRequestDto.getEquipment().getModelName())
                    .assetCode(resourceCreateRequestDto.getEquipment().getAssetCode())
                    .build();
                equipmentRepository.save(equipment);
            } 
            else {
                throw new BusinessException(ErrorCode.DUPLICATE_ASSET_CODE);
            }
        }
        
        return ResourceResponseDto.builder()
            .resourceId(resource.getResourceId())
            .resourceType(resource.getResourceType())
            .name(resource.getName())
            .location(resource.getLocation())
            .requiredApproval(resource.getRequiresApproval())
            .build();
    }
    
    //update
    @Transactional
    public ResourceUpdateResponseDto updateResource(Long resourceId, ResourceUpdateRequestDto resourceUpdateRequestDto, CustomUserDetails admin) {
        ResourceEntity resource = resourceRepository.findById(resourceId)
            .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND));

        Long affectedReservationsCount = 0L;
        if(resourceUpdateRequestDto.getStatus() != ResourceStatus.AVAILABLE) {
            affectedReservationsCount = cancleReservationByStatusChange(resourceId, resourceUpdateRequestDto.getStatusChangeReason(), admin.getUserId());
        }

        resource.update(resourceUpdateRequestDto);
        resourceRepository.save(resource);

        return ResourceUpdateResponseDto.builder()
            .resourceId(resource.getResourceId())
            .status(resource.getStatus())
            .affectedReservationsCount(affectedReservationsCount)
            .build();
    }
    
    //soft delete
    @Transactional
    public ResourceDeleteResponseDto deleteResource(Long resourceId, CustomUserDetails admin) {
        ResourceEntity resource = resourceRepository.findById(resourceId)
            .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND));

        resource.setStatus(ResourceStatus.UNAVAILABLE);
        resource.setDeletedAt(LocalDateTime.now());

        cancleReservationByStatusChange(resourceId, "Resource deleted", admin.getUserId());

        resourceRepository.save(resource);
        return ResourceDeleteResponseDto.builder()
            .resourceId(resourceId)
            .deletedAt(LocalDateTime.now())
            .build();
    }

    //cancel reservation by status change
    @Transactional
    private Long cancleReservationByStatusChange(Long resourceId, String message, Long userId) {
        List<ReservationEntity> reservations = reservationRepository.findByResource_ResourceId(resourceId);

        for(ReservationEntity reservation : reservations) {
            reservation.setStatus(ReservationStatus.CANCELLED);
            reservation.setRejectReason(message);
            reservation.setCanceledAt(LocalDateTime.now());
            reservation.setProcessedBy(userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND)));
            reservationRepository.save(reservation);
        }
        return (long) reservations.size();
    }
    
    //get available resource
    @Transactional
    public List<ResourceResponseDto> getAvailableResource(ResourceType resourceType) {
        List<ResourceEntity> resources;        
        if(resourceType == null) {
            resources = resourceRepository.findByStatus(ResourceStatus.AVAILABLE);
        }
        else {
            resources = resourceRepository.findByResourceTypeAndStatus(resourceType, ResourceStatus.AVAILABLE);
        }
        List<ResourceResponseDto> resourceResponseDtos = new ArrayList<>();

        for(ResourceEntity resource : resources) {
            resourceResponseDtos.add(ResourceResponseDto.builder()
                .resourceId(resource.getResourceId())
                .resourceType(resource.getResourceType())
                .name(resource.getName())
                .location(resource.getLocation())
                .requiredApproval(resource.getRequiresApproval())
                .build());
        }

        return resourceResponseDtos;
    }

    //get detail resource
    @Transactional
    public ResourceGetDetailResponseDto getDetailResource(Long resourceId) {
        ResourceEntity resource = resourceRepository.findById(resourceId)
            .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND));

        //get unavailable times from reservations
        List<StartEndTimeDto> unavailableTimes = new ArrayList<>();
        for(ReservationEntity reservation : reservationRepository.findByResource_ResourceId(resourceId)) {
            unavailableTimes.add(StartEndTimeDto.builder()
                .startDateTime(reservation.getStartAt())
                .endDateTime(reservation.getEndAt())
                .build());
        }

        //get meeting room or equipment
        MeetingRoomEntity meetingRoom = null;
        EquipmentEntity equipment = null;
        if(resource.getResourceType() == ResourceType.MEETING_ROOM) {
            meetingRoom = meetingRoomRepository.findByResource_ResourceId(resourceId)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND));
        }
        else {
            equipment = equipmentRepository.findByResource_ResourceId(resourceId)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND));
        }

        //convert to dto for response
        MeetingRoomDto meetingRoomDto = null;
        EquipmentDto equipmentDto = null;
        if(meetingRoom != null) {
            meetingRoomDto = MeetingRoomDto.builder()
                .capacity(meetingRoom.getCapacity())
                .build();
        }
        else if(equipment != null) {
            equipmentDto = EquipmentDto.builder()
                .category(equipment.getCategory())
                .modelName(equipment.getModelName())
                .assetCode(equipment.getAssetCode())
                .build();
        }

        return ResourceGetDetailResponseDto.builder()
            .resourceId(resource.getResourceId())
            .resourceType(resource.getResourceType())
            .name(resource.getName())
            .description(resource.getDescription())
            .location(resource.getLocation())
            .status(resource.getStatus())
            .requiresApproval(resource.getRequiresApproval())
            .unavailableTimes(unavailableTimes)
            .meetingRoom(meetingRoomDto)
            .equipment(equipmentDto)
            .build();
    }
}
