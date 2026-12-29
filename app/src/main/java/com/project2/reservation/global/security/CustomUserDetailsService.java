package com.project2.reservation.global.security;

import com.project2.reservation.domain.user.entity.UserEntity;
import com.project2.reservation.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository; // 회원 정보 조회용 리포지토리

    // 이메일(username)로 회원을 조회하여 Spring Security 인증 객체(CustomUserDetails)로 변환
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        UserEntity user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("사용자를 찾을 수 없습니다: " + email));
        return new CustomUserDetails(user.getUserId(), user.getEmail(), user.getPasswordHash(), user.getRole());
    }
}
