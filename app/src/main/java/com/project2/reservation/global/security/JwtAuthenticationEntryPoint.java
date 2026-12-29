package com.project2.reservation.global.security;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

import com.project2.reservation.global.common.ApiResponse;
import com.project2.reservation.global.error.ErrorCode;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {

    private final ObjectMapper objectMapper; // 공통 응답 객체를 JSON 문자열로 직렬화

    @Override
    public void commence(
            HttpServletRequest request,
            HttpServletResponse response,
            AuthenticationException authException) throws IOException {

        // 필터에서 전달한 JWT 예외 코드가 있으면 우선 적용, 없으면 기본 인증 필요(A001) 사용
        Object exceptionAttr = request.getAttribute(JwtFilter.EXCEPTION_ATTRIBUTE);
        ErrorCode errorCode = (exceptionAttr instanceof ErrorCode code) ? code : ErrorCode.UNAUTHORIZED;

        // 401 상태 코드 및 UTF-8 JSON 응답 헤더 설정
        response.setStatus(errorCode.getHttpStatus().value());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding(StandardCharsets.UTF_8.name());

        // ApiResponse 형식으로 에러 본문 출력
        ApiResponse<Void> body = ApiResponse.error(errorCode);
        response.getWriter().write(objectMapper.writeValueAsString(body));
    }
}