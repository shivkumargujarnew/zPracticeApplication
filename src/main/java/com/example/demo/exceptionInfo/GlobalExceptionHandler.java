package com.example.demo.exceptionInfo;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
       @ExceptionHandler(value=ResourSeNotFoundException.class)
	  public ResponseEntity<ProblemDetail> handleReso(ResourSeNotFoundException ex){
		  ProblemDetail dt=ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, ex.getMessage());
	
	    return ResponseEntity.badRequest().body(dt);
	  }
}
