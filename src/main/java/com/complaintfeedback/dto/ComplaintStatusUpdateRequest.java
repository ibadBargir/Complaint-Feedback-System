package com.complaintfeedback.dto;

import com.complaintfeedback.enums.Status;

import jakarta.validation.constraints.NotBlank;

public class ComplaintStatusUpdateRequest {

	@NotBlank
	private Status status;
	
	
	private String resolutionNotes;


	public Status getStatus() {
		return status;
	}


	public void setStatus(Status status) {
		this.status = status;
	}


	public String getResolutionNotes() {
		return resolutionNotes;
	}


	public void setResolutionNotes(String resolutionNotes) {
		this.resolutionNotes = resolutionNotes;
	}
	
	
}
