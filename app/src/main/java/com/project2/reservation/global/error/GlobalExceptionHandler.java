package com.project2.reservation.global.error;

import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.http.ResponseEntity;

import com.project2.reservation.global.common.ApiResponse;
import com.project2.reservation.global.error.custom.BusinessException;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex) {
    return ResponseEntity
        .status(ErrorCode.INVALID_INPUT_VALUE.getHttpStatus().value())
        .body(ApiResponse.error(ErrorCode.INVALID_INPUT_VALUE, "유효하지 않은 요청입니다."));
    }

    @ExceptionHandler(BusinessException.class)
    protected ResponseEntity<Object> handleBusinessException(BusinessException ex) {
    return ResponseEntity
        .status(ex.getErrorCode().getHttpStatus().value())
        .body(ApiResponse.error(ex.getErrorCode(), ex.getMessage()));
    }
}
