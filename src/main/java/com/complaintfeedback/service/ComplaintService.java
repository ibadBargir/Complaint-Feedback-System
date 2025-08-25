package com.complaintfeedback.service;

import java.util.List;

import com.complaintfeedback.entity.Complaint;
import com.complaintfeedback.repository.ComplaintRepository;

public class ComplaintService {

	 private ComplaintRepository complaintRepository;

	    // Constructor injection (recommended)
	    public ComplaintService(ComplaintRepository complaintRepository) {
	        this.complaintRepository = complaintRepository;
	    }

	    // Save complaint
	    public Complaint saveComplaint(Complaint complaint) {
	        return complaintRepository.save(complaint);
	    }

	    // Get all complaints
	    public List<Complaint> getAllComplaints() {
	        return complaintRepository.findAll();
	    }

	    // Get complaint by id
	    public Complaint getComplaintById(Long id) {
	        return complaintRepository.findById(id).orElse(null);
	    }

	    // Delete complaint
	    public void deleteComplaint(Long id) {
	        complaintRepository.deleteById(id);
	    }
	}