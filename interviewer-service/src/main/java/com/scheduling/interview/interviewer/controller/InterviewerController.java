package com.scheduling.interview.interviewer.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.scheduling.interview.dto.InterviewerDTO;
import com.scheduling.interview.interviewer.service.InterviewerService;



	@RestController
	@RequestMapping("/api/interviewer")
	public class InterviewerController {

	    private final InterviewerService interviewerService;

	    public InterviewerController(InterviewerService interviewerService){
	        this.interviewerService = interviewerService;
	    }

	    @GetMapping("/{id}")
	    public InterviewerDTO findByInterviewerId(@PathVariable Long id){
	        return interviewerService.findByInterviewerId(id);
	    }
	    
	    @GetMapping("/search")
	    public Map<Long, InterviewerDTO> searchByName(@RequestParam String name) {
	        return interviewerService.findIdsByName(name);
	    }
	    
	    @PostMapping
	    public  InterviewerDTO create(@RequestBody InterviewerDTO interviewerDTO) {
	        return interviewerService.create(interviewerDTO);
	    }
	    
//	    @PostMapping
//	    public ResponseEntity<CandidateDTO> createCandidate(@ModelAttribute InterviewerDTO  candidateDTO ){
//	        return ResponseEntity.status(HttpStatus.OK).body(interviewerService.findById(candidateDTO.getId()));
//	    }

	   

	}

