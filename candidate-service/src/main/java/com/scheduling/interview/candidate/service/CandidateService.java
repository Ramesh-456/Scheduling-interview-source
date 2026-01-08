package com.scheduling.interview.candidate.service;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.scheduling.interview.candidate.entity.Candidate;
import com.scheduling.interview.candidate.repository.CandidateRepository;
import com.scheduling.interview.dto.CandidateDTO;

@Service
public class CandidateService {
	
	@Autowired
	CandidateRepository candidateRepository;
	
	
	
	public CandidateDTO findById(Long id) {
		ModelMapper modelMapper = new ModelMapper(); 
		return modelMapper.map(candidateRepository.findById(id).orElse(null), CandidateDTO.class);
	}
	
	public CandidateDTO create(CandidateDTO  candidateDTO) {
		ModelMapper modelMapper = new ModelMapper(); 
		
		Candidate candidate = modelMapper.map(candidateDTO, Candidate.class);
		candidateRepository.save(candidate);
		 return modelMapper.map(candidate, CandidateDTO.class);
	}
}
