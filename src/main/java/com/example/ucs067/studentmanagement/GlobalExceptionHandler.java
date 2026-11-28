package com.example.ucs067.studentmanagement;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestControllerAdvice
public class GlobalExceptionHandler {
 @ExceptionHandler(StudentNotFoundException.class)
 public ResponseEntity<Map<String,String>> handleNotFound(StudentNotFoundException ex){
   return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", ex.getMessage()));
 }
 @ExceptionHandler(MethodArgumentNotValidException.class)
 public ResponseEntity<Map<String,String>> handleValidation(MethodArgumentNotValidException ex){
   Map<String,String> errors=new HashMap<>();
   ex.getBindingResult().getFieldErrors().forEach(e->errors.put(e.getField(), e.getDefaultMessage()));
   return ResponseEntity.badRequest().body(errors);
 }
}
