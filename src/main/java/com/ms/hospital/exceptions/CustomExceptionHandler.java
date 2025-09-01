package com.ms.hospital.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageConversionException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

@RestControllerAdvice
public class CustomExceptionHandler {





    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ResponseException> handleValidationException(MethodArgumentNotValidException ex) {
        String errorMessage = ex.getBindingResult().getFieldErrors().stream()
                .map(fieldError -> fieldError.getField() + ": " + fieldError.getDefaultMessage())
                .collect(Collectors.joining(", "));

        ResponseException responseException = ResponseException.builder()
                .error("Validation input error")
                .message(errorMessage)
                .timeStamp(LocalDateTime.now())
                .status(HttpStatus.BAD_REQUEST.value())
                .build();

        return new ResponseEntity<>(responseException, HttpStatus.BAD_REQUEST);
    }


    @ExceptionHandler(HttpMessageConversionException.class)
    public ResponseEntity<ResponseException> handleMissingBodyException(HttpMessageConversionException ex) {
        ResponseException responseException=ResponseException.builder()
                .error("Body is required")
                .message("Məlumatlar əksikdir!")
                .timeStamp(LocalDateTime.now())
                .status(HttpStatus.BAD_REQUEST.value())
                .build();
        return new ResponseEntity<>(responseException, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MsmTransactionException.class)
    public ResponseEntity<ResponseException> handleMsmTransactionException(MsmTransactionException ex) {
        ResponseException responseException=ResponseException.builder()
                .error("Otp message error")
                .message(ex.getMessage())
                .timeStamp(LocalDateTime.now())
                .status(HttpStatus.BAD_REQUEST.value())
                .build();
        return new ResponseEntity<>(responseException, HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(InvalidUserStatusException .class)
    public ResponseEntity<ResponseException> handleUserStatusException(InvalidUserStatusException  ex) {
        ResponseException responseException=ResponseException.builder()
                .error("Invalid user status")
                .message(ex.getMessage())
                .timeStamp(LocalDateTime.now())
                .status(HttpStatus.BAD_REQUEST.value())
                .build();
        return new ResponseEntity<>(responseException, HttpStatus.BAD_REQUEST);
    }


    @ExceptionHandler(ResourceNotFoundException .class)
    public ResponseEntity<ResponseException> handleResourceNotFoundException(ResourceNotFoundException  ex) {
        ResponseException responseException=ResponseException.builder()
                .error("Resource not found error")
                .message(ex.getMessage())
                .timeStamp(LocalDateTime.now())
                .status(HttpStatus.NOT_FOUND.value())
                .build();
        return new ResponseEntity<>(responseException, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(InvalidOtpCodeException .class)
    public ResponseEntity<ResponseException> handleInvalidOtpCodeException(InvalidOtpCodeException  ex) {
        ResponseException responseException=ResponseException.builder()
                .error("Invalid Otp error")
                .message(ex.getMessage())
                .timeStamp(LocalDateTime.now())
                .status(HttpStatus.BAD_REQUEST.value())
                .build();
        return new ResponseEntity<>(responseException, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ExpiredOtpException.class)
    public ResponseEntity<ResponseException> handleExpiredOtpException(ExpiredOtpException ex) {
        ResponseException responseException=ResponseException.builder()
                .error("Expired Otp error")
                .message(ex.getMessage())
                .timeStamp(LocalDateTime.now())
                .status(HttpStatus.BAD_REQUEST.value())
                .build();
        return new ResponseEntity<>(responseException, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(UnderageException.class)
    public ResponseEntity<ResponseException> handleUnderageException(UnderageException ex) {
        ResponseException responseException=ResponseException.builder()
                .error("Under age error")
                .message(ex.getMessage())
                .timeStamp(LocalDateTime.now())
                .status(HttpStatus.BAD_REQUEST.value())
                .build();
        return new ResponseEntity<>(responseException, HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(UsernameAlreadyExistException.class)
    public ResponseEntity<ResponseException> handleUsernameAlreadyExistException(UsernameAlreadyExistException ex) {
        ResponseException responseException=ResponseException.builder()
                .error("User already exists")
                .message(ex.getMessage())
                .timeStamp(LocalDateTime.now())
                .status(HttpStatus.CONFLICT.value())
                .build();
        return new ResponseEntity<>(responseException, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(MissingFieldException.class)
    public ResponseEntity<ResponseException> handleMissingFieldException(MissingFieldException ex) {
        ResponseException responseException=ResponseException.builder()
                .error("Missed required fields")
                .message(ex.getMessage())
                .timeStamp(LocalDateTime.now())
                .status(HttpStatus.BAD_REQUEST.value())
                .build();
        return new ResponseEntity<>(responseException, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ResponseException> handleUserNotFoundException(UserNotFoundException ex) {
        ResponseException responseException=ResponseException.builder()
                .error("User not found")
                .message(ex.getMessage())
                .timeStamp(LocalDateTime.now())
                .status(HttpStatus.NOT_FOUND.value())
                .build();
        return new ResponseEntity<>(responseException, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(WrongPasswordException.class)
    public ResponseEntity<ResponseException> handleWrongPasswordException(WrongPasswordException ex) {
        ResponseException responseException=ResponseException.builder()
                .error("Wrong password")
                .message(ex.getMessage())
                .timeStamp(LocalDateTime.now())
                .status(HttpStatus.UNAUTHORIZED.value())
                .build();
        return new ResponseEntity<>(responseException, HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(RefreshTokenNotSetException.class)
    public ResponseEntity<ResponseException> handleRefreshTokenNotSetException(RefreshTokenNotSetException ex) {
        ResponseException responseException=ResponseException.builder()
                .error("Refresh token not found")
                .message(ex.getMessage())
                .timeStamp(LocalDateTime.now())
                .status(HttpStatus.UNAUTHORIZED.value())
                .build();
        return new ResponseEntity<>(responseException, HttpStatus.UNAUTHORIZED);
    }


}
