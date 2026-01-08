package com.scheduling.interview.controller;

import java.util.Date;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.scheduling.interview.dto.HandlerExceptionDTO;
import com.scheduling.interview.exception.CandidateNotFoundException;
import com.scheduling.interview.exception.InterviewNotFoundException;
import com.scheduling.interview.exception.InterviewerNotFoundException;
import com.scheduling.interview.exception.SchedulingDateValidationException;
import org.springframework.web.bind.MethodArgumentNotValidException;



@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(InterviewNotFoundException.class)
    public ResponseEntity<HandlerExceptionDTO> handleInterviewNotFoundException(InterviewNotFoundException e){
        HandlerExceptionDTO error = new HandlerExceptionDTO("INTERVIEW_NOT_FOUND", e.getMessage(), HttpStatus.NOT_FOUND.value(), new Date());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }
    
    @ExceptionHandler(CandidateNotFoundException.class)
    public ResponseEntity<HandlerExceptionDTO> handleCandidateNotFoundException(CandidateNotFoundException e){
        HandlerExceptionDTO error = new HandlerExceptionDTO("CANDIDATE_NOT_FOUND", e.getMessage(), HttpStatus.NOT_FOUND.value(), new Date());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }
    
    @ExceptionHandler(InterviewerNotFoundException.class)
    public ResponseEntity<HandlerExceptionDTO> handleInterviewerNotFoundException(InterviewerNotFoundException e){
        HandlerExceptionDTO error = new HandlerExceptionDTO("INTERVIEWER_NOT_FOUND", e.getMessage(), HttpStatus.NOT_FOUND.value(), new Date());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }
    
    @ExceptionHandler(SchedulingDateValidationException.class)
    public ResponseEntity<HandlerExceptionDTO> SchedulingDateValidationException(SchedulingDateValidationException e){
        HandlerExceptionDTO error = new HandlerExceptionDTO("SCHEDULING_DATE_ERROR", e.getMessage(), HttpStatus.BAD_REQUEST.value(), new Date());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<HandlerExceptionDTO> MethodArgumentNotValidException(MethodArgumentNotValidException e){
        HandlerExceptionDTO error = new HandlerExceptionDTO("BAD_REQUEST", e.getBindingResult()
					                .getFieldErrors()
					                .get(0)                
					                .getDefaultMessage(), HttpStatus.BAD_REQUEST.value(), new Date());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }
    

    public HandlerExceptionDTO setErrorValues(String errorType, String errorMessage, Integer statusCode, Date date){
        return new HandlerExceptionDTO(errorType, errorMessage, statusCode, date);
    }
}
