package com.project2.reservation.domain.reservation.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import com.project2.reservation.domain.reservation.repository.ReservationRepository;
import com.project2.reservation.domain.reservation.entity.ReservationEntity;
import com.project2.reservation.domain.reservation.dto.ReservationCreateRequestDto;
import com.project2.reservation.domain.reservation.dto.ReservationCreateResponseDto;
import com.project2.reservation.global.error.custom.BusinessException;
import com.project2.reservation.global.error.ErrorCode;
import com.project2.reservation.global.security.CustomUserDetails;
import com.project2.reservation.domain.resource.entity.ResourceEntity;
import com.project2.reservation.domain.resource.repository.ResourceRepository;
import com.project2.reservation.domain.resource.enums.ResourceStatus;
import com.project2.reservation.domain.reservation.enums.ReservationStatus;
import com.project2.reservation.domain.user.entity.UserEntity;
import com.project2.reservation.domain.user.repository.UserRepository;
import java.util.List;
import org.springframework.transaction.annotation.Transactional;
import com.project2.reservation.domain.reservation.dto.ReservationResponseDto;
import com.project2.reservation.domain.reservation.dto.ReservationDetailDto;
import com.project2.reservation.domain.reservation.dto.ReservationDto;
import com.project2.reservation.global.dto.StartEndTimeDto;
import com.project2.reservation.domain.reservation.dto.ReservationCancelResponseDto;
import com.project2.reservation.domain.reservation.dto.ReservationReturnResponseDto;
import com.project2.reservation.domain.user.enums.Role;
import com.project2.reservation.domain.reservation.dto.ReservationApproveResponseDto;
import com.project2.reservation.domain.reservation.dto.ReservationRejectResponseDto;

@Service
@RequiredArgsConstructor
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final ResourceRepository resourceRepository;
    private final UserRepository userRepository;

    @Transactional
    public ReservationCreateResponseDto createReservation(ReservationCreateRequestDto reservationCreateRequestDto, CustomUserDetails customUser) {
        ResourceEntity resource = resourceRepository.findById(reservationCreateRequestDto.getResourceId())
            .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND));

        // 자원 상태가 예약 가능한 상태가 아니면 예약 불가
        if(resource.getStatus() != ResourceStatus.AVAILABLE) {
            throw new BusinessException(ErrorCode.RESOURCE_NOT_RESERVABLE);
        }

        // 예약 시간이 겹치는 예약이 있는지 확인
        if(reservationRepository.existsOverlappingReservation(reservationCreateRequestDto.getResourceId(), 
                                                            List.of(ReservationStatus.CONFIRMED, ReservationStatus.PENDING),
                                                            reservationCreateRequestDto.getStartEndTime().getStartDateTime(), 
                                                            reservationCreateRequestDto.getStartEndTime().getEndDateTime())) {
            throw new BusinessException(ErrorCode.RESERVATION_TIME_OVERLAP);
        }

        // 사용자 정보 조회
        UserEntity user = userRepository.findById(customUser.getUserId())
            .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));

        // 예약 상태 결정(시간 겹치는 예약이 있으면 예약 불가)
        ReservationStatus reservationStatus = ReservationStatus.CONFIRMED;
        if(resource.getRequiresApproval()) {
            reservationStatus = ReservationStatus.PENDING;
        }
        // 예약 정보 생성
        ReservationEntity reservation = ReservationEntity.builder()
            .user(user)
            .resource(resource)
            .startAt(reservationCreateRequestDto.getStartEndTime().getStartDateTime())
            .endAt(reservationCreateRequestDto.getStartEndTime().getEndDateTime())
            .purpose(reservationCreateRequestDto.getPurpose())
            .status(reservationStatus)
            .build();
        reservationRepository.save(reservation);
        // 예약 정보 반환
        return ReservationCreateResponseDto.builder()
            .reservationId(reservation.getReservationId())
            .resourceId(reservation.getResource().getResourceId())
            .purpose(reservation.getPurpose())
            .status(reservation.getStatus())
            .startEndTime(reservationCreateRequestDto.getStartEndTime())
            .build();
    }
    
    // 사용자 예약 정보 조회
    @Transactional
    public ReservationResponseDto getReservation(CustomUserDetails customUser) {
        List<ReservationEntity> reservations = reservationRepository.findByUser_UserId(customUser.getUserId());
        List<ReservationDto> reservationDtos = new ArrayList<>();
        for(ReservationEntity reservation : reservations) {
            reservationDtos.add(ReservationDto.builder()
                .reservationId(reservation.getReservationId())
                .resourceId(reservation.getResource().getResourceId())
                .resourceType(reservation.getResource().getResourceType())
                .resourceStatus(reservation.getResource().getStatus())
                .reservationStatus(reservation.getStatus())
                .startEndTime(StartEndTimeDto.build(reservation.getStartAt(), reservation.getEndAt()))
                .build());
        }
        return ReservationResponseDto.builder().reservations(reservationDtos).build();
    }
    
    // 사용자 예약 상세 조회
    @Transactional
    public ReservationDetailDto getDetailReservation(Long reservationId, CustomUserDetails customUser) {
        ReservationEntity reservation = reservationRepository.findById(reservationId)
            .orElseThrow(() -> new BusinessException(ErrorCode.RESERVATION_NOT_FOUND));
        if(reservation.getUser().getUserId() != customUser.getUserId()) {
            throw new BusinessException(ErrorCode.FORBIDDEN);
        }
        return ReservationDetailDto.builder()
            .reservationId(reservation.getReservationId())
            .resourceId(reservation.getResource().getResourceId())
            .resourceName(reservation.getResource().getName())
            .resourceType(reservation.getResource().getResourceType())
            .location(reservation.getResource().getLocation())
            .purpose(reservation.getPurpose())
            .status(reservation.getStatus())
            .rejectReason(reservation.getRejectReason())
            .returnedAt(reservation.getReturnedAt())
            .canceledAt(reservation.getCanceledAt())
            .startEndTime(StartEndTimeDto.build(reservation.getStartAt(), reservation.getEndAt()))
            .build();
    }
    
    @Transactional
    public ReservationCancelResponseDto cancelReservation(Long reservationId, CustomUserDetails customUser) {
        ReservationEntity reservation = reservationRepository.findById(reservationId)
            .orElseThrow(() -> new BusinessException(ErrorCode.RESERVATION_NOT_FOUND));
        if(reservation.getUser().getUserId() != customUser.getUserId()) {
            throw new BusinessException(ErrorCode.FORBIDDEN);
        }
        reservation.setStatus(ReservationStatus.CANCELLED);
        reservation.setCanceledAt(LocalDateTime.now());
        reservationRepository.save(reservation);
        return ReservationCancelResponseDto.builder()
            .reservationId(reservation.getReservationId())
            .canceledAt(reservation.getCanceledAt())
            .build();
    }

    @Transactional
    public ReservationReturnResponseDto returnReservation(Long reservationId, CustomUserDetails customUser) {
        ReservationEntity reservation = reservationRepository.findById(reservationId)
            .orElseThrow(() -> new BusinessException(ErrorCode.RESERVATION_NOT_FOUND));
        if(reservation.getUser().getUserId() != customUser.getUserId()) {
            throw new BusinessException(ErrorCode.FORBIDDEN);
        }
        reservation.setStatus(ReservationStatus.CANCELLED);
        reservation.setCanceledAt(LocalDateTime.now());
        reservationRepository.save(reservation);
        return ReservationReturnResponseDto.builder()
            .reservationId(reservation.getReservationId())
            .returnedAt(reservation.getReturnedAt())
            .build();
    }

    // 관리자 예약 정보 조회
    @Transactional
    public ReservationResponseDto getAdminReservation(ReservationStatus status, CustomUserDetails customUser) {
        if(customUser.getRole() != Role.ADMIN) {
            throw new BusinessException(ErrorCode.FORBIDDEN);
        }
        List<ReservationEntity> reservations = null;
        if(status == null) {
            reservations = reservationRepository.findAll();
        }else{
            reservations = reservationRepository.findAllByStatus(status);
        }
        List<ReservationDto> reservationDtos = new ArrayList<>();
        for(ReservationEntity reservation : reservations) {
            reservationDtos.add(ReservationDto.builder()
                .reservationId(reservation.getReservationId())
                .resourceId(reservation.getResource().getResourceId())
                .resourceType(reservation.getResource().getResourceType())
                .resourceStatus(reservation.getResource().getStatus())
                .reservationStatus(reservation.getStatus())
                .startEndTime(StartEndTimeDto.build(reservation.getStartAt(), reservation.getEndAt()))
                .build());
        }
        return ReservationResponseDto.builder().reservations(reservationDtos).build();
    }

    // 관리자 예약 승인
    @Transactional
    public ReservationApproveResponseDto approveReservation(Long reservationId, CustomUserDetails customUser) {
        if(customUser.getRole() != Role.ADMIN) {
            throw new BusinessException(ErrorCode.FORBIDDEN);
        }
        ReservationEntity reservation = reservationRepository.findById(reservationId)
            .orElseThrow(() -> new BusinessException(ErrorCode.RESERVATION_NOT_FOUND));
        reservation.setStatus(ReservationStatus.CONFIRMED);
        reservationRepository.save(reservation);

        return ReservationApproveResponseDto.builder()
            .reservationId(reservation.getReservationId())
            .status(reservation.getStatus())
            .build();
    }

    // 관리자 예약 승인
    @Transactional
    public ReservationRejectResponseDto rejectReservation(Long reservationId, String rejectReason, CustomUserDetails customUser) {
        if(customUser.getRole() != Role.ADMIN) {
            throw new BusinessException(ErrorCode.FORBIDDEN);
        }
        UserEntity processedBy = userRepository.findById(customUser.getUserId())
            .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));
        ReservationEntity reservation = reservationRepository.findById(reservationId)
            .orElseThrow(() -> new BusinessException(ErrorCode.RESERVATION_NOT_FOUND));
        reservation.setStatus(ReservationStatus.REJECTED);
        reservation.setProcessedBy(processedBy);
        reservation.setRejectReason(rejectReason);
        reservationRepository.save(reservation);

        return ReservationRejectResponseDto.builder()
            .reservationId(reservation.getReservationId())
            .status(reservation.getStatus())
            .rejectReason(rejectReason)
            .build();
    }
}
