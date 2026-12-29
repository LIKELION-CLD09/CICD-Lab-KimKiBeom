package com.project2.reservation.global.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@Configuration
@EnableJpaAuditing // 엔티티 생성/수정 시간 자동 감시 활성화
public class JpaConfig {
}