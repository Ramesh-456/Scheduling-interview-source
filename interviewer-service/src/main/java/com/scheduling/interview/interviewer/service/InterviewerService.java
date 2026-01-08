package com.scheduling.interview.interviewer.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.scheduling.interview.dto.CandidateDTO;
import com.scheduling.interview.dto.InterviewerDTO;
import com.scheduling.interview.interviewer.entity.Interviewer;
import com.scheduling.interview.interviewer.repository.InterviewerRepository;

@Service
public class InterviewerService {
	
	@Autowired
	InterviewerRepository interviewerRepository;

	public InterviewerDTO findByInterviewerId(Long id) {
		Optional<Interviewer> interviewer = interviewerRepository.findById(id);
		ModelMapper modelMapper = new ModelMapper(); 
		if(interviewer.isEmpty()) {
			return null;
		}
		return modelMapper.map(interviewer.get(), InterviewerDTO.class);
	}

	public Map<Long, InterviewerDTO> findIdsByName(String name) {
		ModelMapper modelMapper = new ModelMapper();
		  return interviewerRepository.findByName(name)
			        .stream()
			        .map(interviewer -> modelMapper.map(interviewer, InterviewerDTO.class))
			        .collect(Collectors.toMap(
			            InterviewerDTO::getId,   
			            dto -> dto,              
			            (existing, replacement) -> existing,
			            HashMap::new             
			        ));
	}

	public InterviewerDTO create(InterviewerDTO interviewerDTO) {
		ModelMapper modelMapper = new ModelMapper();
		Interviewer interviewer = modelMapper.map(interviewerDTO, Interviewer.class);
		interviewerRepository.save(interviewer);
		return modelMapper.map(interviewer, InterviewerDTO.class);
	}

}
