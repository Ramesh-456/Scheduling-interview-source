package com.scheduling.interview.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.scheduling.interview.dto.CandidateDTO;


@FeignClient(name="si-candidate")
public interface CandidateClient {

	@GetMapping("/api/candidate/{id}")
	public ResponseEntity<CandidateDTO> findById(@PathVariable Long id);
	


}