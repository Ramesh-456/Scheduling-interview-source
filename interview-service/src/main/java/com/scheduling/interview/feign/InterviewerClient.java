package com.scheduling.interview.feign;

import java.util.List;
import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import com.scheduling.interview.dto.InterviewerDTO;

@FeignClient(name="si-interviewer")
public interface InterviewerClient {
	
	@GetMapping("/api/interviewer/{id}")
	public InterviewerDTO findByInterviewerId(@PathVariable Long id);
	
	@GetMapping("/api/interviewer/search")
	Map<Long, InterviewerDTO> searchByName(@RequestParam("name") String name);

}
