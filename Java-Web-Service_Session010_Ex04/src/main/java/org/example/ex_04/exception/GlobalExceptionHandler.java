package org.example.ex_04.exception;

import lombok.extern.slf4j.Slf4j;

import org.example.ex_04.payload.ErrorResponse;
import org.springframework.http.*;

import org.springframework.web.bind.*;
import org.springframework.web.bind.annotation.*;

import java.util.stream.Collectors;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(
            BusinessException.class
    )
    public ResponseEntity<ErrorResponse>
    handleBusiness(
            BusinessException e
    ){

        log.warn(
                "{}",
                e.getMessage()
        );

        return ResponseEntity
                .status(
                        HttpStatus.BAD_REQUEST
                )
                .body(
                        ErrorResponse
                                .builder()
                                .status(400)
                                .errorCode(
                                        "PROMO_INVALID"
                                )
                                .message(
                                        e.getMessage()
                                )
                                .build()
                );
    }



    @ExceptionHandler(
            MethodArgumentNotValidException.class
    )
    public ResponseEntity<ErrorResponse>
    handleValidation(
            MethodArgumentNotValidException e
    ){

        String message=
                e.getBindingResult()
                        .getFieldErrors()
                        .stream()
                        .map(
                                x->x.getDefaultMessage()
                        )
                        .collect(
                                Collectors.joining(",")
                        );

        log.warn(
                "Validation lỗi {}",
                message
        );

        return ResponseEntity
                .badRequest()
                .body(
                        ErrorResponse
                                .builder()
                                .status(400)
                                .errorCode(
                                        "PROMO_INVALID"
                                )
                                .message(
                                        message
                                )
                                .build()
                );

    }



    @ExceptionHandler(
            Exception.class
    )
    public ResponseEntity<ErrorResponse>
    handleException(
            Exception e
    ){

        log.error(
                "Lỗi hệ thống",
                e
        );

        return ResponseEntity
                .status(
                        HttpStatus.INTERNAL_SERVER_ERROR
                )
                .body(
                        ErrorResponse
                                .builder()
                                .status(500)
                                .message(
                                        "Lỗi máy chủ nội bộ. Vui lòng liên hệ quản trị viên"
                                )
                                .build()
                );

    }

}