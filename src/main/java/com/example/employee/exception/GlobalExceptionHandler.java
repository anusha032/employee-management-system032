package com.example.employee.exception;
import org.springframework.http.*; import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*; import org.springframework.validation.FieldError;
import jakarta.validation.ConstraintViolationException; import java.util.*;
@RestControllerAdvice
public class GlobalExceptionHandler {
 @ExceptionHandler(ResourceNotFoundException.class) @ResponseStatus(HttpStatus.NOT_FOUND)
 public Map<String,Object> notFound(ResourceNotFoundException e){return Map.of("status",404,"error","Not Found","message",e.getMessage());}
 @ExceptionHandler(MethodArgumentNotValidException.class) @ResponseStatus(HttpStatus.BAD_REQUEST)
 public Map<String,Object> invalid(MethodArgumentNotValidException e){Map<String,String> errors=new LinkedHashMap<>(); for(FieldError f:e.getBindingResult().getFieldErrors()) errors.put(f.getField(),f.getDefaultMessage()); return Map.of("status",400,"error","Validation Failed","messages",errors);}
 @ExceptionHandler(ConstraintViolationException.class) @ResponseStatus(HttpStatus.BAD_REQUEST)
 public Map<String,Object> constraint(ConstraintViolationException e){return Map.of("status",400,"error","Validation Failed","message",e.getMessage());}
 @ExceptionHandler(Exception.class) @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
 public Map<String,Object> general(Exception e){return Map.of("status",500,"error","Internal Server Error","message","Unexpected error occurred");}
}