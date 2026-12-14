package com.slotbooking.exception;
import java.time.LocalDateTime;
import java.util.Map;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
@RestControllerAdvice
public class GlobalExceptionHandler {
 @ExceptionHandler(AuthenticationException.class) public ResponseEntity<?> badLogin(AuthenticationException ex){return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("timestamp",LocalDateTime.now(),"message","Invalid email or password"));}
 @ExceptionHandler(DuplicateKeyException.class) public ResponseEntity<?> duplicate(DuplicateKeyException ex){return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("timestamp",LocalDateTime.now(),"message","Already exists or already booked"));}
 @ExceptionHandler(ApiException.class) public ResponseEntity<?> handle(ApiException ex){return ResponseEntity.status(ex.getStatus()).body(Map.of("timestamp",LocalDateTime.now(),"message",ex.getMessage()));}
 @ExceptionHandler(MethodArgumentNotValidException.class) public ResponseEntity<?> validation(MethodArgumentNotValidException ex){return ResponseEntity.badRequest().body(Map.of("timestamp",LocalDateTime.now(),"message","Validation failed"));}
}
