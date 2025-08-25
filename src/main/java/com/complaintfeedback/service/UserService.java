package com.complaintfeedback.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.complaintfeedback.entity.User;
import com.complaintfeedback.enums.Role;
import com.complaintfeedback.repository.UserRepository;
import com.complaintfeedback.util.PasswordUtil;


@Service
public class UserService {
	
	  private final UserRepository repo;

	    public UserService(UserRepository repo) {
	        this.repo = repo;
	    }

	    public Optional<User> findByEmail(String email){
	        return repo.findByEmail(email);
	    }

	    public User register(String name, String email, String rawPassword, Role role){
	        User u = new User(
	            name,
	            email,
	            PasswordUtil.hash(rawPassword),
	            role, null
	        );
	        return repo.save(u);
	    }
	}


