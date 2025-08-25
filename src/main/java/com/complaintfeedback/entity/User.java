package com.complaintfeedback.entity;

import java.time.Instant;
import com.complaintfeedback.enums.Role;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity @Table (name ="users", uniqueConstraints = @UniqueConstraint(columnNames = "email"))
public class User {
	
	@Id 
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	
	private String name;
	
	@Column(nullable = false , unique = true)
	private String email;
	
	@Column(nullable = false , length = 200)
	private String passwordHash;
	
	@Enumerated(EnumType.STRING ) @Column(nullable = false)
	private Role role;
	
	
	private Instant createdAt;
	
	@PrePersist
	void pre () {
		if (createdAt == null) createdAt= Instant.now(); {
			
		}
	}

	// 🔹 Default Constructor (JPA ke liye zaroori hota hai)
	public User() {
		
	}

	public User( String name, String email, String passwordHash, Role role, Instant createdAt) {
		super();
		
		this.name = name;
		this.email = email;
		this.passwordHash = passwordHash;
		this.role = role;
		this.createdAt = createdAt;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPasswordHash() {
		return passwordHash;
	}

	public void setPasswordHash(String passwordHash) {
		this.passwordHash = passwordHash;
	}

	public Role getRole() {
		return role;
	}

	public void setRole(Role role) {
		this.role = role;
	}

	public Instant getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Instant createdAt) {
		this.createdAt = createdAt;
	}

	@Override
	public String toString() {
		return "User [id=" + id + ", name=" + name + ", email=" + email + ", passwordHash=" + passwordHash + ", role="
				+ role + ", createdAt=" + createdAt + "]";
	}
	
		

}
