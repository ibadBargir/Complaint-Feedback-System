package com.complaintfeedback.entity;

import java.time.Instant;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;


@Entity
public class Feedback {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@ManyToOne(optional = false)
	private Complaint complaint;
	
	@ManyToOne(optional = false)
	private User createdBy;
	
	@Column(nullable = false)
	private int rating; //for exampel 1 to 5
	
	@Column(length = 1000)
	private String comments;
	
	
	private Instant createdAt;
	
	@PrePersist
	void pre() {
		createdAt = Instant.now();
	}

	public Feedback() {
		
	}

	public Feedback(long id, Complaint complaint, User createdBy, int rating, String comments, Instant createdAt) {
		super();
		this.id = id;
		this.complaint = complaint;
		this.createdBy = createdBy;
		this.rating = rating;
		this.comments = comments;
		this.createdAt = createdAt;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public Complaint getComplaint() {
		return complaint;
	}

	public void setComplaint(Complaint complaint) {
		this.complaint = complaint;
	}

	public User getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(User createdBy) {
		this.createdBy = createdBy;
	}

	public int getRating() {
		return rating;
	}

	public void setRating(int rating) {
		this.rating = rating;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public Instant getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Instant createdAt) {
		this.createdAt = createdAt;
	}

	@Override
	public String toString() {
		return "Feedback [id=" + id + ", complaint=" + complaint + ", createdBy=" + createdBy + ", rating=" + rating
				+ ", comments=" + comments + ", createdAt=" + createdAt + "]";
	}
	
	
}
