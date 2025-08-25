package com.complaintfeedback.service;

import org.springframework.stereotype.Service;

import com.complaintfeedback.entity.User;
import com.complaintfeedback.repository.UserRepository;
import com.complaintfeedback.util.PasswordUtil;

@Service
public class AuthService {
	
	private final UserRepository users;
	
	public AuthService(UserRepository usrs) {
		this.users=usrs;
		
	}

	  public User login(String email, String rawPassword){
	    User u = users.findByEmail(email).orElse(null);
	    if(u!=null && PasswordUtil.matches(rawPassword, u.getPasswordHash())) return u;
	    return null;
	  }
	}