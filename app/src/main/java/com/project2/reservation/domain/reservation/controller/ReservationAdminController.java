package com.project2.reservation.domain.reservation.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.RequiredArgsConstructor;
import com.project2.reservation.domain.reservation.service.ReservationService;
import com.project2.reservation.global.common.ApiResponse;
import com.project2.reservation.domain.reservation.dto.ReservationResponseDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import com.project2.reservation.global.security.CustomUserDetails;
import com.project2.reservation.domain.reservation.enums.ReservationStatus;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import com.project2.reservation.domain.reservation.dto.ReservationApproveResponseDto;
import com.project2.reservation.domain.reservation.dto.ReservationRejectResponseDto;

@RestController
@RequestMapping("/api/admin/reservations")
@RequiredArgsConstructor
public class ReservationAdminController {

    private final ReservationService reservationService;

    @GetMapping
    public ResponseEntity<ApiResponse<ReservationResponseDto>> getReservations(@RequestParam(value = "status", required = false) ReservationStatus status, @AuthenticationPrincipal CustomUserDetails customUser) {
        return ResponseEntity.ok(ApiResponse.ok(reservationService.getAdminReservation(status, customUser)));
    }

    @PostMapping("/{reservationId}/approve")
    public ResponseEntity<ApiResponse<ReservationApproveResponseDto>> approveReservation(@PathVariable Long reservationId, @AuthenticationPrincipal CustomUserDetails customUser) {
        return ResponseEntity.ok(ApiResponse.ok(reservationService.approveReservation(reservationId, customUser)));
    }

    @PostMapping("/{reservationId}/reject")
    public ResponseEntity<ApiResponse<ReservationRejectResponseDto>> rejectReservation(@PathVariable Long reservationId, @RequestParam String rejectReason, @AuthenticationPrincipal CustomUserDetails customUser) {
        return ResponseEntity.ok(ApiResponse.ok(reservationService.rejectReservation(reservationId, rejectReason, customUser)));
    }
}
