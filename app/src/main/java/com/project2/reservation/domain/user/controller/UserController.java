package com.project2.reservation.domain.user.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.project2.reservation.domain.user.dto.UserSignUpRequestDto;
import com.project2.reservation.domain.user.service.UserService;
import com.project2.reservation.global.common.ApiResponse;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import com.project2.reservation.domain.user.enums.Role;
import com.project2.reservation.domain.user.dto.UserLoginDto;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/signup")
    public ResponseEntity<ApiResponse<Long>> signUp(@Valid @RequestBody UserSignUpRequestDto userSignUpRequestDto) {
        return ResponseEntity.status(HttpStatus.CREATED)
        .body(ApiResponse.ok(userService.signUp(userSignUpRequestDto, Role.USER)));
    }

    @PostMapping("/signup/admin")
    public ResponseEntity<ApiResponse<Long>> signUpAdmin(@Valid @RequestBody UserSignUpRequestDto userSignUpRequestDto) {
        return ResponseEntity.status(HttpStatus.CREATED)
        .body(ApiResponse.ok(userService.signUp(userSignUpRequestDto, Role.ADMIN)));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<String>> login(@Valid @RequestBody UserLoginDto userLoginDto) {
        return ResponseEntity.status(HttpStatus.OK)
        .body(ApiResponse.ok(userService.login(userLoginDto)));
    }
}
