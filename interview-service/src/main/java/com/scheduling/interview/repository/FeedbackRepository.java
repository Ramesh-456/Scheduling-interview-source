package com.scheduling.interview.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

import com.scheduling.interview.entity.Feedback;

@Repository
public interface FeedbackRepository  extends JpaRepository<Feedback, Long> {
	
	 List<Feedback> findByInterviewId(Long interviewId);
	 
	 Optional<Feedback> findByInterviewIdAndInterviewerId(Long interviewId, Long interviewerId);

}
