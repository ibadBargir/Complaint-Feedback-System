package com.complaintfeedback.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.complaintfeedback.entity.Feedback;
import com.complaintfeedback.repository.FeedbackRepository;

@Service
public class FeedbackService {


private FeedbackRepository feedbackRepository;

// Constructor injection
public FeedbackService(FeedbackRepository feedbackRepository) {
    this.feedbackRepository = feedbackRepository;
}

// Save feedback
public Feedback saveFeedback(Feedback feedback) {
    return feedbackRepository.save(feedback);
}

// Get all feedbacks
public List<Feedback> getAllFeedbacks() {
    return feedbackRepository.findAll();
}

// Get feedback by id
public Feedback getFeedbackById(Long id) {
    return feedbackRepository.findById(id).orElse(null);
}

// Delete feedback
public void deleteFeedback(Long id) {
    feedbackRepository.deleteById(id);
}
}