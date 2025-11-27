package com.nsdl.esign.exceptions;

import org.springframework.http.ResponseEntity;

//package com.example.esign.exception;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.nsdl.esign.dto.GenericResponse;

@ControllerAdvice
public class GlobalExceptionHandler {
 @ExceptionHandler(Exception.class)
 public ResponseEntity<GenericResponse> handleAll(Exception ex) {
     // log already done in controllers, return generic message
     return ResponseEntity.status(500).body(new GenericResponse("ERROR", "Internal server error", ex.getMessage()));
 }
}
