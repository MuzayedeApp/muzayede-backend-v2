package com.cengo.muzayedebackendv2.exception.advicer;

import com.cengo.muzayedebackendv2.exception.advicer.response.ErrorResponse;
import com.cengo.muzayedebackendv2.exception.advicer.response.FieldErrorResponse;
import com.cengo.muzayedebackendv2.exception.base.BaseException;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.time.Instant;

@ControllerAdvice
public class GlobalExceptionController {

    @ExceptionHandler({BaseException.class})
    public ResponseEntity<ErrorResponse> handleException(BaseException ex, WebRequest request) {
        var baseErrorMessage = ex.getBaseErrorMessage();

        var errorResponse = ErrorResponse.builder()
                .timestamp(Instant.now())
                .title(baseErrorMessage.getTitle())
                .message(baseErrorMessage.getMessage())
                .description(request.getDescription(false))
                .httpCode(ex.getHttpStatus().value())
                .build();

        return new ResponseEntity<>(errorResponse, new HttpHeaders(), ex.getHttpStatus());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<FieldErrorResponse> handleValidationErrors(MethodArgumentNotValidException ex, WebRequest request) {
        var errors = ex.getFieldErrors().stream()
                .map(violation -> violation.getField() + ": " + violation.getDefaultMessage())
                .toList();

        var errorResponse = FieldErrorResponse.builder()
                .timestamp(Instant.now())
                .errors(errors)
                .description(request.getDescription(false))
                .httpCode(HttpStatus.BAD_REQUEST.value())
                .build();

        return new ResponseEntity<>(errorResponse, new HttpHeaders(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<FieldErrorResponse> handleValidationErrors(ConstraintViolationException ex, WebRequest request) {
        var errors = ex.getConstraintViolations().stream()
                .map(violation -> {
                    if (violation.getPropertyPath().toString().isBlank()){
                        return violation.getMessage();
                    }
                    return violation.getPropertyPath().toString() + ": " + violation.getMessage();
                })
                .toList();

        var errorResponse = FieldErrorResponse.builder()
                .timestamp(Instant.now())
                .errors(errors)
                .description(request.getDescription(false))
                .httpCode(HttpStatus.BAD_REQUEST.value())
                .build();

        return new ResponseEntity<>(errorResponse, new HttpHeaders(), HttpStatus.BAD_REQUEST);
    }


}
