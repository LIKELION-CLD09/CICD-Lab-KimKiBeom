package com.project2.reservation.global.dto;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.time.LocalDateTime;

public class StartEndTimeValidator implements ConstraintValidator<ValidStartEndTime, StartEndTimeDto> {

    @Override
    public boolean isValid(StartEndTimeDto value, ConstraintValidatorContext context) {
        if (value == null) {
            return true; // startEndTime 자체가 null인 경우의 필수 여부는 @NotNull로 별도 제어
        }

        LocalDateTime start = value.getStartDateTime();
        LocalDateTime end = value.getEndDateTime();

        // 둘 중 하나라도 null이면 @NotNull에 맡기기 위해 여기서 false를 막지 않음(필요시 조정 가능)
        if (start == null || end == null) {
            return true;
        }

        // start가 end보다 이전(전)이어야 함 (같거나 늦으면 false)
        return start.isBefore(end);
    }
}