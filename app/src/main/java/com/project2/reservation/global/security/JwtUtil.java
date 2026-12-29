package com.project2.reservation.global.security;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import javax.crypto.SecretKey;
import java.util.Date;
import java.nio.charset.StandardCharsets;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

@Slf4j
@Component
public class JwtUtil {

    private static final String CLAIM_USER_ID = "userId";       // 회원 PK 클레임 키
    private static final String CLAIM_TOKEN_TYPE = "type";      // 토큰 종류 구분 클레임 키
    private static final String TOKEN_TYPE_ACCESS = "ACCESS";   // 액세스 토큰 타입 값

    private final SecretKey secretKey;                          // HMAC-SHA 서명용 비밀키
    private final long accessTokenExpiration;                   // 액세스 토큰 만료 시간 (ms)
    private final CustomUserDetailsService userDetailsService;  // 토큰 주체(email)로 회원 정보 로드

    public JwtUtil(
            @Value("${app.jwt.secret}") String secret,
            @Value("${app.jwt.access-token-expiration}") long accessTokenExpiration,
            CustomUserDetailsService userDetailsService) {
        // 설정 문자열을 UTF-8 바이트로 변환하여 HMAC 서명 키 생성
        this.secretKey = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.accessTokenExpiration = accessTokenExpiration;
        this.userDetailsService = userDetailsService;
    }

    // 인증 요청에 사용할 Access Token 발급
    public String createAccessToken(Long userId, String email) {
        return createToken(userId, email, TOKEN_TYPE_ACCESS, accessTokenExpiration);
    }

    // 공통 JWT 빌더: subject(email), userId, type, 발급일(iat), 만료일(exp)을 담아 서명
    private String createToken(Long userId, String email, String tokenType, long expirationMs) {
        Date now = new Date();
        Date expiry = new Date(now.getTime() + expirationMs);

        return Jwts.builder()
                .subject(email)
                .claim(CLAIM_USER_ID, userId)
                .claim(CLAIM_TOKEN_TYPE, tokenType)
                .issuedAt(now)
                .expiration(expiry)
                .signWith(secretKey)
                .compact();
    }

    // 토큰 서명 검증 후 Payload(Claims) 추출
    public Claims parseClaims(String token) {
        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    // 토큰 유효성 검사: 만료된 경우 ExpiredJwtException을 그대로 전파하여 필터에서 구분 처리
    public boolean validateToken(String token) {
        try {
            parseClaims(token);
            return true;
        } catch (ExpiredJwtException e) {
            log.debug("만료된 JWT 토큰입니다: {}", e.getMessage());
            throw e;
        } catch (JwtException | IllegalArgumentException e) {
            log.debug("유효하지 않은 JWT 토큰입니다: {}", e.getMessage());
            return false;
        }
    }

    // Access Token 여부 확인
    public boolean isAccessToken(String token) {
        Claims claims = parseClaims(token);
        return TOKEN_TYPE_ACCESS.equals(claims.get(CLAIM_TOKEN_TYPE, String.class));
    }

    // 토큰에서 사용자 이메일(subject) 추출
    public String getEmail(String token) {
        return parseClaims(token).getSubject();
    }

    // 토큰에서 회원 고유 ID(userId) 추출
    public Long getUserId(String token) {
        return parseClaims(token).get(CLAIM_USER_ID, Long.class);
    }

    // 토큰의 이메일로 UserDetails를 조회하여 Spring Security Authentication 객체 생성
    public Authentication getAuthentication(String token) {
        String email = getEmail(token);
        UserDetails userDetails = userDetailsService.loadUserByUsername(email);
        return new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
    }
}

