package com.hospital.management.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class AuthErrorHandler {

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<String> handle(AuthenticationException e) {
        e.printStackTrace(); // Render logs lo kanipisthundi
        return ResponseEntity.status(401).body("Login failed: " + e.getClass().getSimpleName());
    }
}