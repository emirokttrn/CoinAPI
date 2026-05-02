package com.emir.criptoapi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.ServletWebRequest;

import java.time.LocalDateTime;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandle {
    @ExceptionHandler(UserNotFound.class)
    public ResponseEntity<ErrorResponse> userNotFound(UserNotFound ex, ServletWebRequest servletWebRequest) {
        ErrorResponse response = new ErrorResponse(ex.getMessage(), LocalDateTime.now(), HttpStatus.NOT_FOUND.value(), servletWebRequest.getRequest().getRequestURI());
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(UserAlreadyExist.class)
    public ResponseEntity<ErrorResponse> userAlreadyExist(UserAlreadyExist ex, ServletWebRequest servletWebRequest) {
        ErrorResponse response = new ErrorResponse(ex.getMessage(), LocalDateTime.now(), HttpStatus.CONFLICT.value(), servletWebRequest.getRequest().getRequestURI());
        return new ResponseEntity<>(response, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(ResourceNotFound.class)
    public ResponseEntity<ErrorResponse> resourceNotFound(ResourceNotFound ex, ServletWebRequest servletWebRequest) {
        ErrorResponse response = new ErrorResponse(ex.getMessage(), LocalDateTime.now(), HttpStatus.NOT_FOUND.value(), servletWebRequest.getRequest().getRequestURI());
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(ResourceAlreadyExist.class)
    public ResponseEntity<ErrorResponse> userAlreadyExist(ResourceAlreadyExist ex, ServletWebRequest servletWebRequest) {
        ErrorResponse response = new ErrorResponse(ex.getMessage(), LocalDateTime.now(), HttpStatus.CONFLICT.value(), servletWebRequest.getRequest().getRequestURI());
        return new ResponseEntity<>(response, HttpStatus.CONFLICT);
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<List<ErrorResponse>> validationException(MethodArgumentNotValidException ex , ServletWebRequest request)
    {
        List<ErrorResponse> list = ex.getFieldErrors().stream().map(a-> new ErrorResponse(
                a.getDefaultMessage(),
                LocalDateTime.now(),
                HttpStatus.BAD_REQUEST.value(),
               request.getRequest().getRequestURI()
        )).toList();
        return new ResponseEntity<>(list,HttpStatus.BAD_REQUEST);
    }
}
