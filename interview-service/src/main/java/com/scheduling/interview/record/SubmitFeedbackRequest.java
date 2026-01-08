package com.scheduling.interview.record;

import com.scheduling.interview.enums.Rating;

import jakarta.validation.constraints.NotNull;

public record SubmitFeedbackRequest(
		@NotNull(message = "Interview ID is required")
	    Long interviewId,
	    
	    @NotNull(message = "Interviewer ID is required")
	    Long interviewerId,
	    
	    @NotNull(message = "Overall rating is required")
	    Rating overallRating
	    
	
	) {

}
