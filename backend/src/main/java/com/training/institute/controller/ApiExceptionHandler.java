package com.training.institute.controller;
import org.springframework.http.*; import org.springframework.web.bind.MethodArgumentNotValidException; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestControllerAdvice public class ApiExceptionHandler {
 @ExceptionHandler(NoSuchElementException.class) public ResponseEntity<Map<String,String>> notFound(Exception e){return response(HttpStatus.NOT_FOUND,e.getMessage());}
 @ExceptionHandler({IllegalStateException.class,IllegalArgumentException.class}) public ResponseEntity<Map<String,String>> rule(Exception e){return response(HttpStatus.BAD_REQUEST,e.getMessage());}
 @ExceptionHandler(MethodArgumentNotValidException.class) public ResponseEntity<Map<String,String>> validation(MethodArgumentNotValidException e){String msg=e.getBindingResult().getFieldErrors().stream().map(x->x.getField()+": "+x.getDefaultMessage()).findFirst().orElse("Invalid input");return response(HttpStatus.BAD_REQUEST,msg);}
 @ExceptionHandler(Exception.class) public ResponseEntity<Map<String,String>> other(Exception e){return response(HttpStatus.BAD_REQUEST,e.getMessage()==null?"Request could not be processed":e.getMessage());}
 private ResponseEntity<Map<String,String>> response(HttpStatus s,String m){return ResponseEntity.status(s).body(Map.of("error",m==null?"Request failed":m,"status",s.toString()));}
}
