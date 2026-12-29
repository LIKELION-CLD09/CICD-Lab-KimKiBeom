package com.project2.reservation.domain.user.service;

import org.springframework.stereotype.Service;
import com.project2.reservation.domain.user.dto.UserLoginDto;
import com.project2.reservation.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.project2.reservation.domain.user.entity.UserEntity;
import com.project2.reservation.domain.user.dto.UserSignUpRequestDto;
import com.project2.reservation.global.error.custom.BusinessException;
import com.project2.reservation.global.error.ErrorCode;
import org.springframework.transaction.annotation.Transactional;
import com.project2.reservation.domain.user.enums.Role;
import com.project2.reservation.global.security.JwtUtil;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Transactional
    public Long signUp(UserSignUpRequestDto userSignUpRequestDto, Role role) {
        if (userRepository.existsByEmail(userSignUpRequestDto.getEmail())) {
            throw new BusinessException(ErrorCode.DUPLICATE_EMAIL);
        }

        if (userRepository.existsByEmployeeNo(userSignUpRequestDto.getEmployeeNo())) {
            throw new BusinessException(ErrorCode.DUPLICATE_EMPLOYEE_NO);
        }

        UserEntity user = UserEntity.builder()
            .email(userSignUpRequestDto.getEmail())
            .employeeNo(userSignUpRequestDto.getEmployeeNo())
            .passwordHash(passwordEncoder.encode(userSignUpRequestDto.getPassword()))
            .name(userSignUpRequestDto.getName())
            .department(userSignUpRequestDto.getDepartment())
            .role(role)
            .build();

        return userRepository.save(user).getUserId();
    }

    @Transactional
    public String login(UserLoginDto userLoginDto) {
        UserEntity user = userRepository.findByEmail(userLoginDto.getEmail())
        .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));

        if (!passwordEncoder.matches(userLoginDto.getPassword(), user.getPasswordHash())) {
            throw new BusinessException(ErrorCode.UNAUTHORIZED);
        }

        return jwtUtil.createAccessToken(user.getUserId(), user.getEmail());
    }
}
