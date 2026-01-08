package com.scheduling.interview.interviewer.entity;

import com.scheduling.interview.enums.DepartmentLevel;
import com.scheduling.interview.enums.InterviewerLevel;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "interviewer")
public class Interviewer {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
	
    private String firstName;
    
    private String lastName;
    
    private String email;
    
    @Enumerated(EnumType.STRING)
    private DepartmentLevel department;
    
    @Enumerated(EnumType.STRING)
    private InterviewerLevel level;
    
    public Interviewer() {}
    
    public Interviewer(String firstName, String lastName, String email, 
    		DepartmentLevel department, InterviewerLevel level) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
		this.department = department;
		this.level = level;
    }	

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public DepartmentLevel getDepartment() {
		return department;
	}

	public void setDepartment(DepartmentLevel department) {
		this.department = department;
	}

	public InterviewerLevel getLevel() {
		return level;
	}

	public void setLevel(InterviewerLevel level) {
		this.level = level;
	}
}
