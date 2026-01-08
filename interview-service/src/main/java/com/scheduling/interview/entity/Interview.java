package com.scheduling.interview.entity;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import com.scheduling.interview.enums.InterviewStatus;
import com.scheduling.interview.enums.InterviewType;

import jakarta.persistence.CascadeType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;

@Entity
@Table(name = "interview")
public class Interview {
	  @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
	    
	    private Long candidateId;
	  
	    @ElementCollection
	    @CollectionTable(
	        name = "interview_interviewers",
	        joinColumns = @JoinColumn(name = "interview_id")
	    )
	    @Column(name = "interviewer_id")
	    private Set<Long> interviewerIds = new HashSet<>();
	    
	  
	    
	    private LocalDateTime scheduledAt;
	    
	    private Integer durationMinutes;
	    
	    @Enumerated(EnumType.STRING)
	    private InterviewType type;
	    
	    @Enumerated(EnumType.STRING)
	    private InterviewStatus status;
	    
	    
	    private String meetingLink;
	    private String notes;
	    
	    @OneToMany(mappedBy = "interview", cascade = CascadeType.ALL, orphanRemoval = true)
	    private Set<Feedback> feedbacks = new HashSet<>();
	    
	    // Constructors
	    public Interview() {}

		public Interview(Long candidateId, LocalDateTime scheduledAt, Integer durationMinutes, InterviewType type,
			 InterviewStatus status, String meetingLink, String notes) {
			this.candidateId =candidateId ;
			this.scheduledAt = scheduledAt;
			this.durationMinutes = durationMinutes;
			this.type = type;
			this.status = status;
			this.meetingLink = meetingLink;
			this.notes = notes;
		}

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public Long getCandidateId() {
			return candidateId;
		}

		public void setCandidateId(Long candidateId) {
			this.candidateId = candidateId;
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

		public Set<Feedback> getFeedbacks() {
			return feedbacks;
		}

		public void setFeedbacks(Set<Feedback> feedbacks) {
			this.feedbacks = feedbacks;
		}

		public Set<Long> getInterviewerIds() {
			return interviewerIds;
		}

		public void setInterviewerIds(Set<Long> interviewerIds) {
			this.interviewerIds = interviewerIds;
		}
	    
	   
	    
}
