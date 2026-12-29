package com.project2.reservation.domain.reservation.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.project2.reservation.domain.reservation.dto.ReservationCreateRequestDto;
import com.project2.reservation.domain.reservation.dto.ReservationCreateResponseDto;
import com.project2.reservation.domain.reservation.service.ReservationService;
import com.project2.reservation.global.security.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import com.project2.reservation.domain.reservation.dto.ReservationResponseDto;
import com.project2.reservation.domain.reservation.dto.ReservationDetailDto;
import org.springframework.web.bind.annotation.PathVariable;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.ResponseEntity;
import com.project2.reservation.global.common.ApiResponse;
import org.springframework.web.bind.annotation.DeleteMapping;
import com.project2.reservation.domain.reservation.dto.ReservationCancelResponseDto;
import com.project2.reservation.domain.reservation.dto.ReservationReturnResponseDto;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final ReservationService reservationService;

    @PostMapping
    public ResponseEntity<ApiResponse<ReservationCreateResponseDto>> createReservation(@Valid @RequestBody ReservationCreateRequestDto reservationCreateRequestDto, @AuthenticationPrincipal CustomUserDetails customUser) {
        return ResponseEntity.ok(ApiResponse.ok(reservationService.createReservation(reservationCreateRequestDto, customUser)));
    }

    @GetMapping("/my")
    public ResponseEntity<ApiResponse<ReservationResponseDto>> getReservation(@AuthenticationPrincipal CustomUserDetails customUser) {
        return ResponseEntity.ok(ApiResponse.ok(reservationService.getReservation(customUser)));
    }

    @GetMapping("/{reservationId}")
    public ResponseEntity<ApiResponse<ReservationDetailDto>> getDetailReservation(@PathVariable(value = "reservationId") @NotNull Long reservationId, @AuthenticationPrincipal CustomUserDetails customUser) {
        return ResponseEntity.ok(ApiResponse.ok(reservationService.getDetailReservation(reservationId, customUser)));
    }

    @DeleteMapping("/{reservationId}/cancel")
    public ResponseEntity<ApiResponse<ReservationCancelResponseDto>> cancelReservation(@PathVariable(value = "reservationId") @NotNull Long reservationId, @AuthenticationPrincipal CustomUserDetails customUser) {
        return ResponseEntity.ok(ApiResponse.ok(reservationService.cancelReservation(reservationId, customUser)));
    }

    @DeleteMapping("/{reservationId}/return")
    public ResponseEntity<ApiResponse<ReservationReturnResponseDto>> returnReservation(@PathVariable(value = "reservationId") @NotNull Long reservationId, @AuthenticationPrincipal CustomUserDetails customUser) {
        return ResponseEntity.ok(ApiResponse.ok(reservationService.returnReservation(reservationId, customUser)));
    }
}
