package com.project2.reservation.global.error;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public enum ErrorCode {

    // —— 400 BAD_REQUEST: 요청 값·시간·상태 전이 오류 ——
    MISSING_REQUIRED_FIELD(HttpStatus.BAD_REQUEST, "400", "BAD_REQUEST"),
    INVALID_QUERY_PARAMETER(HttpStatus.BAD_REQUEST, "400", "BAD_REQUEST"),
    RESERVATION_TIME_IN_PAST(HttpStatus.BAD_REQUEST, "400", "BAD_REQUEST"),
    RESERVATION_END_NOT_AFTER_START(HttpStatus.BAD_REQUEST, "400", "BAD_REQUEST"),
    INVALID_RESERVATION_STATUS_TRANSITION(HttpStatus.BAD_REQUEST, "400", "BAD_REQUEST"),
    INVALID_INPUT_VALUE(HttpStatus.BAD_REQUEST, "400", "BAD_REQUEST"),

    // —— 401 UNAUTHORIZED: 인증 실패 ——
    UNAUTHORIZED(HttpStatus.UNAUTHORIZED, "401", "UNAUTHORIZED"),
    MISSING_TOKEN(HttpStatus.UNAUTHORIZED, "401", "UNAUTHORIZED"),
    EXPIRED_TOKEN(HttpStatus.UNAUTHORIZED, "401", "UNAUTHORIZED"),
    INVALID_TOKEN(HttpStatus.UNAUTHORIZED, "401", "UNAUTHORIZED"),

    // —— 403 FORBIDDEN: 인가(권한·소유권) 실패 ——
    FORBIDDEN(HttpStatus.FORBIDDEN, "403", "FORBIDDEN"),
    FORBIDDEN_NOT_ADMIN(HttpStatus.FORBIDDEN, "403", "FORBIDDEN"),
    FORBIDDEN_NOT_RESOURCE_OWNER(HttpStatus.FORBIDDEN, "403", "FORBIDDEN"),

    // —— 404 NOT_FOUND: 대상 부재 또는 비활성화 ——
    USER_NOT_FOUND(HttpStatus.NOT_FOUND, "404", "NOT_FOUND"),
    RESOURCE_NOT_FOUND(HttpStatus.NOT_FOUND, "404", "NOT_FOUND"),
    RESERVATION_NOT_FOUND(HttpStatus.NOT_FOUND, "404", "NOT_FOUND"),
    RESOURCE_DELETED(HttpStatus.NOT_FOUND, "404", "NOT_FOUND"),

    // —— 409 CONFLICT: 현재 상태·데이터 충돌 ——
    DUPLICATE_EMAIL(HttpStatus.CONFLICT, "409", "CONFLICT"),
    DUPLICATE_EMPLOYEE_NO(HttpStatus.CONFLICT, "409", "CONFLICT"),
    DUPLICATE_ASSET_CODE(HttpStatus.CONFLICT, "409", "CONFLICT"),
    RESERVATION_TIME_OVERLAP(HttpStatus.CONFLICT, "409", "CONFLICT"),
    RESOURCE_NOT_RESERVABLE(HttpStatus.CONFLICT, "409", "CONFLICT");

    private final HttpStatus httpStatus;
    private final String code;
    private final String message;

    ErrorCode(HttpStatus httpStatus, String code, String message) {
        this.httpStatus = httpStatus;
        this.code = code;
        this.message = message;
    }
}