package com.complaintfeedback.dto;

import com.complaintfeedback.enums.Category;
import com.complaintfeedback.enums.Priority;

import jakarta.validation.constraints.NotBlank;

public class ComplaintCreateRequest {
	
	@NotBlank
	private String title;
	
	@NotBlank
	private String desciption;
	
	private Category category;

	
	private Priority priority = Priority.MEDIUM;


	public String getTitle() {
		return title;
	}


	public void setTitle(String title) {
		this.title = title;
	}


	public String getDesciption() {
		return desciption;
	}


	public void setDesciption(String desciption) {
		this.desciption = desciption;
	}


	public Category getCategory() {
		return category;
	}


	public void setCategory(Category category) {
		this.category = category;
	}


	public Priority getPriority() {
		return priority;
	}


	public void setPriority(Priority priority) {
		this.priority = priority;
	}
	
	
	
}
