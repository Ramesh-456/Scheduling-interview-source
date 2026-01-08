package com.scheduling.interview.record;

import java.time.LocalDateTime;
import java.util.Set;

import com.scheduling.interview.enums.InterviewType;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public record ScheduleInterviewRequest(
	    @NotNull(message = "Candidate ID is required")
	    Long candidateId,
	    
	    @NotEmpty(message = "At least one interviewer is required")
	    Set<Long> interviewerIds,
	    
	    @NotNull(message = "Scheduled time is required")
	    @Future(message = "Scheduled time must be in the future")
	    LocalDateTime scheduledAt,
	    
	    @NotNull(message = "Duration is required")
	    @Min(value = 15, message = "Duration must be at least 15 minutes")
	    @Max(value = 60, message = "Duration cannot exceed 1 hour")
	    Integer durationMinutes,
	    
	    @NotNull(message = "Interview type is required")
	    InterviewType type,
	    
	    String meetingLink,
	    String notes
	) {}
