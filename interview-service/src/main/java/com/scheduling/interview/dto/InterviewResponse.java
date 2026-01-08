package com.scheduling.interview.dto;

import java.time.LocalDateTime;
import java.util.Set;

import com.scheduling.interview.entity.Interview;
import com.scheduling.interview.enums.InterviewStatus;
import com.scheduling.interview.enums.InterviewType;

public class InterviewResponse {
	
	private Long id;
	private CandidateDTO candidate;
	private Set<InterviewerDTO> interviewers;
	private LocalDateTime scheduledAt;
	private Integer durationMinutes;
	private InterviewType type;
	private InterviewStatus status;
	private String meetingLink;
	private String notes;
	
	public InterviewResponse(Long id, LocalDateTime scheduledAt, Integer durationMinutes, InterviewType type,
			InterviewStatus status, String meetingLink, String notes) {
		this.id = id;
		this.scheduledAt = scheduledAt;
		this.durationMinutes = durationMinutes;
		this.type = type;
		this.status = status;
		this.meetingLink = meetingLink;
		this.notes = notes;
	}


	public static InterviewResponse getInterview(Interview interview) {
		 return new InterviewResponse(
		            interview.getId(),
		            interview.getScheduledAt(),
		            interview.getDurationMinutes(),
		            interview.getType(),
		            interview.getStatus(),
		            interview.getMeetingLink(),
		            interview.getNotes()
		        );
	}
	
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public CandidateDTO getCandidate() {
		return candidate;
	}
	public void setCandidate(CandidateDTO candidate) {
		this.candidate = candidate;
	}
	public Set<InterviewerDTO> getInterviewers() {
		return interviewers;
	}
	public void setInterviewers(Set<InterviewerDTO> interviewers) {
		this.interviewers = interviewers;
	}
	public LocalDateTime getScheduledAt() {
		return scheduledAt;
	}
	public void setScheduledAt(LocalDateTime scheduledAt) {
		this.scheduledAt = scheduledAt;
	}
	public Integer getDurationMinutes() {
		return durationMinutes;
	}
	public void setDurationMinutes(Integer durationMinutes) {
		this.durationMinutes = durationMinutes;
	}
	public InterviewType getType() {
		return type;
	}
	public void setType(InterviewType type) {
		this.type = type;
	}
	public InterviewStatus getStatus() {
		return status;
	}
	public void setStatus(InterviewStatus status) {
		this.status = status;
	}
	public String getMeetingLink() {
		return meetingLink;
	}
	public void setMeetingLink(String meetingLink) {
		this.meetingLink = meetingLink;
	}
	public String getNotes() {
		return notes;
	}
	public void setNotes(String notes) {
		this.notes = notes;
	}
	

}
