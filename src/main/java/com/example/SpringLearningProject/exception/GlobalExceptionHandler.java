package com.example.SpringLearningProject.exception;

import com.example.SpringLearningProject.logger.LogMgr;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.UUID;

//In Java, uncaught exceptions can be handled using the Thread.UncaughtExceptionHandler interface

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleException(Exception e) {
        LogMgr.log(LogMgr.springLog, "Exception Found: "  + e.getMessage(), UUID.randomUUID().toString());
        return new ResponseEntity<>("Exception Found: {}" + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> handleMethodArgInvalidException(MethodArgumentNotValidException e) {
        LogMgr.log(LogMgr.springLog, "InvalidArgException Found: "  + e.getMessage(), UUID.randomUUID().toString());
        return new ResponseEntity<>("Exception : {} " + e.getMessage(), HttpStatus.METHOD_NOT_ALLOWED);
    }
}
