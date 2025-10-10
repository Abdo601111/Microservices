package com.femon.patitentservice.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> hndleException(MethodArgumentNotValidException ex){
        Map<String,String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach(
                error -> errors.put(error.getDefaultMessage(), error.getDefaultMessage()));



        return  ResponseEntity.badRequest().body(errors);

    }

    @ExceptionHandler(EmailAlreadyExistException.class)
    public ResponseEntity<Map<String,String>> emailAlreadyExistException(EmailAlreadyExistException ex){

        log.warn("Email already exists {}", ex.getMessage());
        Map<String,String> errors = new HashMap<>();
        errors.put("message", "Email already exists");
        return  ResponseEntity.badRequest().body(errors);

    }


    @ExceptionHandler(PatientNotFountException.class)
    public ResponseEntity<Map<String,String>> patientNotfoundException(PatientNotFountException ex){

        log.warn("Patient Not found {}", ex.getMessage());
        Map<String,String> errors = new HashMap<>();
        errors.put("message", "Patient Not Found");
        return  ResponseEntity.badRequest().body(errors);

    }



}
