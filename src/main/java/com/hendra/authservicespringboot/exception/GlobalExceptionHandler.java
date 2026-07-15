package com.hendra.authservicespringboot.exception;

import com.hendra.authservicespringboot.dto.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler({ResponseStatusException.class})
    public ResponseEntity<ApiResponse<?>> notfoundException(ResponseStatusException ex){
        ApiResponse<String> apiResponse = ApiResponse.error(ex.getReason());
        return ResponseEntity.status(ex.getStatusCode()).body(apiResponse);
    }
}
