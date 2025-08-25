package com.complaintfeedback.entity;

import java.time.Instant;
import java.util.Locale.Category;
import org.apache.tomcat.util.http.parser.Priority;
import com.complaintfeedback.enums.Status;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;


@Entity
public class Complaint {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	
	@Column(nullable = false)
	private String title;
	
	
	@Column(nullable = false , length = 2000 ) 
	private String descrption;
	
	
	@Enumerated(EnumType.STRING)
	private Category category;
	
	
	@Enumerated(EnumType.STRING)
	private Priority priority;
	
	
	@Enumerated(EnumType.STRING)
	private Status status;
	
	
	
	private String resolutionNotes;
	
	
	@ManyToOne(optional = false)
	private User customer;
	
	
	
	private Instant createdAt;
	
	
	
	private Instant updatedAt;
	
	
	@PrePersist 
	void prePersist() {
		createdAt= Instant.now();
		status = Status.PENDING;
	}
	
	void preUpdate() {
		updatedAt = Instant.now();
	}

	public Complaint() {
		
	}

	public Complaint(long id, String title, String descrption, Category category, Priority priority, Status status,
			String resolutionNotes, User customer, Instant createdAt, Instant updatedAt) {
		super();
		this.id = id;
		this.title = title;
		this.descrption = descrption;
		this.category = category;
		this.priority = priority;
		this.status = status;
		this.resolutionNotes = resolutionNotes;
		this.customer = customer;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescrption() {
		return descrption;
	}

	public void setDescrption(String descrption) {
		this.descrption = descrption;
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

	public User getCustomer() {
		return customer;
	}

	public void setCustomer(User customer) {
		this.customer = customer;
	}

	public Instant getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Instant createdAt) {
		this.createdAt = createdAt;
	}

	public Instant getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(Instant updatedAt) {
		this.updatedAt = updatedAt;
	}

	@Override
	public String toString() {
		return "Complaint [id=" + id + ", title=" + title + ", descrption=" + descrption + ", category=" + category
				+ ", priority=" + priority + ", status=" + status + ", resolutionNotes=" + resolutionNotes
				+ ", customer=" + customer + ", createdAt=" + createdAt + ", updatedAt=" + updatedAt + "]";
	}
	
	
}
