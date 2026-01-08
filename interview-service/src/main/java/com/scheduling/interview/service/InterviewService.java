package com.scheduling.interview.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import com.scheduling.interview.dto.CandidateDTO;
import com.scheduling.interview.dto.FeedbackResponse;
import com.scheduling.interview.dto.InterviewResponse;
import com.scheduling.interview.dto.InterviewerDTO;
import com.scheduling.interview.dto.PagedResponse;
import com.scheduling.interview.entity.Feedback;
import com.scheduling.interview.entity.Interview;
import com.scheduling.interview.enums.CandidateStatus;
import com.scheduling.interview.enums.InterviewStatus;
import com.scheduling.interview.exception.CandidateNotFoundException;
import com.scheduling.interview.exception.InterviewNotFoundException;
import com.scheduling.interview.exception.InterviewerNotFoundException;
import com.scheduling.interview.exception.SchedulingDateValidationException;
import com.scheduling.interview.exceptions.BusinessValidationException;
import com.scheduling.interview.exceptions.DuplicateResourceException;
import com.scheduling.interview.feign.CandidateClient;
import com.scheduling.interview.feign.InterviewerClient;
import com.scheduling.interview.repository.FeedbackRepository;
import com.scheduling.interview.repository.InterviewRepository;

import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Predicate;

import com.scheduling.interview.record.ScheduleInterviewRequest;
import com.scheduling.interview.record.SubmitFeedbackRequest;

@Service
public class InterviewService  {
	
	@Autowired
	CandidateClient candidateClient;
	
	@Autowired
	InterviewerClient interviewerClient;
	
	@Autowired 
	InterviewRepository interviewRepository;
	
	@Autowired 
	FeedbackRepository feedbackRepository;

	@Transactional
	public InterviewResponse scheduleInterview(ScheduleInterviewRequest request) {
		
		CandidateDTO candidateDTO = Optional.ofNullable(candidateClient.findById(request.candidateId()).getBody())
		.orElseThrow(() -> new CandidateNotFoundException(
                "Candidate not found with id: " + request.candidateId()));
		if(candidateDTO.getStatus().equals(CandidateStatus.INACTIVE)) {
			throw new CandidateNotFoundException(
	                "Candidate status is inactive. so cant able to schedult interview -> " + request.candidateId());
		}
		
		 Set<InterviewerDTO> interviewers = request.interviewerIds().stream()
		            .map(id-> 
		            Optional.ofNullable(interviewerClient.findByInterviewerId(id))
		            .orElseThrow(() ->  new InterviewerNotFoundException("Interviewer not found with id: " + id)))
		            .collect(Collectors.toSet());
		 
		 
		  // Validate scheduled time
	        if (request.scheduledAt().isBefore(LocalDateTime.now())) {
	            throw new SchedulingDateValidationException(
	                "Interview cannot be scheduled in the past");
	        }
	        
	        Interview interview = new Interview(
	        		candidateDTO.getId(),
	                request.scheduledAt(),
	                request.durationMinutes(),
	                request.type(),
	                InterviewStatus.SCHEDULED,
	                request.meetingLink(),
	                request.notes()
	            );
	        interview.setInterviewerIds(request.interviewerIds());
	        interviewRepository.save(interview);
	        InterviewResponse interviewResponse = InterviewResponse.getInterview(interview);
	        interviewResponse.setCandidate(candidateDTO);
	        interviewResponse.setInterviewers(interviewers);
		
		return interviewResponse;
	}
	
	
	public FeedbackResponse submitFeedback(SubmitFeedbackRequest request) {
        // Validate interview exists
        Interview interview = interviewRepository.findById(request.interviewId())
            .orElseThrow(() -> new InterviewNotFoundException(
                "Interview not found with id: " + request.interviewId()));
        
        // Validate interview is completed
        if (interview.getStatus() != InterviewStatus.COMPLETED) {
            throw new BusinessValidationException(
                "Feedback can only be submitted for completed interviews");
        }
        
        // Validate interviewer exists and is part of the interview
        InterviewerDTO interviewerDTO = Optional.ofNullable(interviewerClient.findByInterviewerId(request.interviewerId()))
            .orElseThrow(() -> new InterviewerNotFoundException(
                "Interviewer not found with id: " + request.interviewerId()));
        
        if (!interview.getInterviewerIds().contains(interviewerDTO.getId())) {
            throw new BusinessValidationException(
                "Interviewer is not assigned to this interview");
        }
        
        // Check for duplicate feedback
        feedbackRepository.findByInterviewIdAndInterviewerId(
            request.interviewId(), 
            request.interviewerId()
        ).ifPresent(existing -> {
            throw new DuplicateResourceException(
                "Feedback already submitted by this interviewer for this interview");
        });
        
        Feedback feedback = new Feedback();
        feedback.setInterview(interview);
        feedback.setInterviewerId(interviewerDTO.getId());
        feedback.setOverallRating(request.overallRating());
        feedback.setSubmittedAt(LocalDateTime.now());
        
        Feedback savedFeedback = feedbackRepository.save(feedback);
        return FeedbackResponse.from(savedFeedback);
	}
	
	
	@Transactional(readOnly = true)
    public PagedResponse<InterviewResponse> searchInterviews(
            String interviewerName, 
            Long candidateId, 
            Pageable pageable) {
		
		
		
		 // 1️⃣ Resolve name → IDs
	   
	    	Map<Long, InterviewerDTO> interviewerIds = interviewerName != null && !interviewerName.isBlank()
	    												? interviewerClient.searchByName(interviewerName)
	    														: new HashMap<>();

	        if (interviewerIds.isEmpty()) {
//	            return PagedResponse.empty(pageable);
	        }
	    
	   final CandidateDTO candidateDTO = candidateId != null 
		   								? candidateClient.findById(candidateId).getBody()
		   										: null;;

	    
        
        Specification<Interview> spec = (root, query, criteriaBuilder) ->{
        	List<Predicate> predicates = new ArrayList<>();
      	  if (candidateId != null) {
                predicates.add(criteriaBuilder.equal(root.get("candidateId"), candidateId));
            }
      	  if (ObjectUtils.isEmpty(interviewerIds)) {
                Join<Interview, Long> join = root.joinSet("interviewerIds");
                predicates.add(join.in(interviewerIds.keySet()));
                query.distinct(true); 
            }
      	  return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
      };
        
        Page<Interview> interviewPage = interviewRepository.findAll(spec, pageable);
        Page<InterviewResponse> responsePage = interviewPage.map(interview->{
        	InterviewResponse interviewResponse = InterviewResponse.getInterview(interview);
        	interviewResponse.setCandidate(candidateDTO);
        	
        	interviewResponse.setInterviewers(interview.getInterviewerIds()
        			.stream()
        			.map(id->interviewerIds.get(id))
        			.collect(Collectors.toSet()));
        	return interviewResponse;
        });
        
        return PagedResponse.from(responsePage);
    }
	
	 @Transactional(readOnly = true)
	    public InterviewResponse getInterviewById(Long id) {
	        Interview interview = interviewRepository.findById(id)
	            .orElseThrow(() -> new InterviewNotFoundException(
	                "Interview not found with id: " + id));
	        InterviewResponse interviewResponse =   InterviewResponse.getInterview(interview);
	        interviewResponse.setCandidate(
	        		Optional.ofNullable(candidateClient.findById(interview.getCandidateId()).getBody())
	        		.orElseThrow(() -> new CandidateNotFoundException(
                "Candidate not found with id: " + interview.getCandidateId())));
	        
	        interviewResponse.setInterviewers(interview.getInterviewerIds().stream()
            .map(interviewerId-> 
            	Optional.ofNullable(interviewerClient.findByInterviewerId(interviewerId))
	            .orElseThrow(() ->  new InterviewerNotFoundException("Interviewer not found with id: " + interviewerId)))
	            .collect(Collectors.toSet()));
	        return interviewResponse;
	    }
	
//	private  Specification<Interview> withFilters( Long candidateId, Set<Long> interviewerIds ){
//		return (root, query, criteriaBuilder) ->{
//        	List<Predicate> predicates = new ArrayList<>();
//      	  if (candidateId != null) {
//                predicates.add(criteriaBuilder.equal(root.get("candidateId"), candidateId));
//            }
//      	  if (ObjectUtils.isEmpty(interviewerIds)) {
//                Join<Interview, Long> join = root.joinSet("interviewerIds");
//                predicates.add(join.in(interviewerIds));
//                query.distinct(true); 
//            }
//      	  return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
//      };
//	}
}
