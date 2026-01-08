package com.scheduling.interview.dto;

import java.time.LocalDateTime;

import com.scheduling.interview.entity.Feedback;
import com.scheduling.interview.enums.Rating;

public record FeedbackResponse(
	    Long id,
	    Long interviewId,
	    Long interviewerId,
	    Rating overallRating,
	    LocalDateTime submittedAt
	) {
	    public static FeedbackResponse from(Feedback feedback) {
	        return new FeedbackResponse(
	            feedback.getId(),
	            feedback.getInterview().getId(),
	           feedback.getInterviewerId(),
	            feedback.getOverallRating(),
	            feedback.getSubmittedAt()
	        );
	    }
	}


