package com.project2.reservation.global.security;

import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.util.StringUtils;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.FilterChain;
import java.io.IOException;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import lombok.RequiredArgsConstructor;
import com.project2.reservation.global.error.ErrorCode;

@Slf4j
@RequiredArgsConstructor
public class JwtFilter extends OncePerRequestFilter {

    public static final String EXCEPTION_ATTRIBUTE = "jwtException"; // EntryPoint로 전달할 예외 속성 키
    private static final String AUTHORIZATION_HEADER = "Authorization";
    private static final String BEARER_PREFIX = "Bearer ";

    private final JwtUtil jwtUtil;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain) throws ServletException, IOException {

        // 요청 헤더에서 Bearer 토큰 추출
        String token = resolveToken(request);

        if (StringUtils.hasText(token)) {
            try {
                // 서명 검증 및 Access Token 타입 확인 후 SecurityContext에 인증 객체 등록
                if (jwtUtil.validateToken(token) && jwtUtil.isAccessToken(token)) {
                    Authentication authentication = jwtUtil.getAuthentication(token);
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                } else {
                    // Refresh Token 오용 또는 유효하지 않은 토큰인 경우
                    request.setAttribute(EXCEPTION_ATTRIBUTE, ErrorCode.INVALID_TOKEN);
                }
            } catch (ExpiredJwtException e) {
                // 만료된 토큰인 경우 만료 전용 에러 코드 기록
                request.setAttribute(EXCEPTION_ATTRIBUTE, ErrorCode.EXPIRED_TOKEN);
            } catch (JwtException | IllegalArgumentException e) {
                // 서명 불일치, 형식 오류 등 기타 JWT 예외 처리
                request.setAttribute(EXCEPTION_ATTRIBUTE, ErrorCode.INVALID_TOKEN);
            }
        }

        // 다음 필터로 요청 전달
        filterChain.doFilter(request, response);
    }

    // Authorization 헤더에서 "Bearer " 접두사를 제거하고 순수 토큰 문자열만 반환
    private String resolveToken(HttpServletRequest request) {
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        if (StringUtils.hasText(bearerToken) && bearerToken.startsWith(BEARER_PREFIX)) {
            return bearerToken.substring(BEARER_PREFIX.length());
        }
        return null;
    }
}

