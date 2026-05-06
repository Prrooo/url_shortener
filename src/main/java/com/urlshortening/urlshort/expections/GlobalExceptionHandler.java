package com.urlshortening.urlshort.expections;

import com.urlshortening.urlshort.dto.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler{
    @ExceptionHandler(UrlNotFoundException.class)
    public ResponseEntity<ApiResponse<String>> handleNotFound(UrlNotFoundException ex){
        ApiResponse<String> response=new ApiResponse<>(false,null,ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }
}
