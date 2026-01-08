package com.scheduling.interview.dto;

import com.scheduling.interview.enums.DepartmentLevel;
import com.scheduling.interview.enums.InterviewerLevel;


public class InterviewerDTO {
	
	 private Long id;
		
	    private String firstName;

		private String lastName;
	    
	    private String email;
	    
	    private DepartmentLevel department;
	    
	    private InterviewerLevel level;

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
