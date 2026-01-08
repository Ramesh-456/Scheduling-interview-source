package com.scheduling.interview.controller;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.scheduling.interview.dto.FeedbackResponse;
import com.scheduling.interview.dto.InterviewResponse;
import com.scheduling.interview.dto.PagedResponse;
import com.scheduling.interview.record.ScheduleInterviewRequest;
import com.scheduling.interview.record.SubmitFeedbackRequest;
import com.scheduling.interview.service.InterviewService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/interview")
public class InterviewController {
	 private final InterviewService interviewService;
	    
	    public InterviewController(InterviewService interviewService) {
	        this.interviewService = interviewService;
	    }
	    
	    @PostMapping
	    public ResponseEntity<InterviewResponse> scheduleInterview(
	            @Valid @RequestBody ScheduleInterviewRequest request) {
	        InterviewResponse response = interviewService.scheduleInterview(request);
	        return new ResponseEntity<>(response, HttpStatus.CREATED);
	    }
	    
	    @PostMapping("/feedback")
	    public ResponseEntity<FeedbackResponse> submitFeedback(
	            @Valid @RequestBody SubmitFeedbackRequest request) {
	        FeedbackResponse response = interviewService.submitFeedback(request);
	        return new ResponseEntity<>(response, HttpStatus.CREATED);
	    }
	    
	    @GetMapping
	    public ResponseEntity<PagedResponse<InterviewResponse>> searchInterviews(
	            @RequestParam(required = false) String interviewerName,
	            @RequestParam(required = false) Long candidateId,
	            @RequestParam(defaultValue = "0") int page,
	            @RequestParam(defaultValue = "20") int size,
	            @RequestParam(defaultValue = "scheduledAt") String sortBy,
	            @RequestParam(defaultValue = "DESC") String sortDirection) {
	        
	        Sort.Direction direction = Sort.Direction.fromString(sortDirection);
	        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));
	        
	        PagedResponse<InterviewResponse> response = interviewService.searchInterviews(
	            interviewerName, 
	            candidateId, 
	            pageable
	        );
	        
	        return ResponseEntity.ok(response);
	    }
	    
	    @GetMapping("/{id}")
	    public ResponseEntity<InterviewResponse> getInterview(@PathVariable Long id) {
	        InterviewResponse response = interviewService.getInterviewById(id);
	        return ResponseEntity.ok(response);
	    }
}
