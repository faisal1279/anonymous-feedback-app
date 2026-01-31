package com.brightnest.main.service;

import com.brightnest.main.model.Feedback;
import com.brightnest.main.repository.FeedbackRepository;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@Service
public class FeedbackService {

    private final FeedbackRepository feedbackRepository;

    public Page<Feedback> getFeedbacks(Pageable pageable) {
        Page<Feedback> feedbacks = feedbackRepository.findAll(pageable);

        for (Feedback feedback : feedbacks) {
//            String message = feedback.getMessage();
//            message = truncateMessage(message);
//            feedback.setMessage(message);

            feedback.setMessage(truncateMessage(feedback.getMessage()));
        }
        return feedbacks;
    }
    public List<Feedback> searchFeedbackByName(String feedbackFor) {
        List<Feedback> feedbacks = feedbackRepository.findByFeedbackForContainingIgnoreCase(feedbackFor);

        for (Feedback feedback : feedbacks) {
            feedback.setMessage(truncateMessage(feedback.getMessage()));
        }
        return feedbacks;
    }
    public List<Feedback> searchFeedbackByUser(String feedbackBy) {
        List<Feedback> feedbacks = feedbackRepository.findByFeedbackBy(feedbackBy);

        for (Feedback feedback : feedbacks) {
            feedback.setMessage(truncateMessage(feedback.getMessage()));
        }
        return feedbacks;
    }
    public List<Feedback> searchFeedbackByUserAndFeedback(String feedbackBy, String feedbackFor) {
        List<Feedback> feedbacks = feedbackRepository.findByFeedbackByIgnoreCaseAndFeedbackForContainingIgnoreCase(feedbackBy, feedbackFor);
        for (Feedback feedback : feedbacks) {
            feedback.setMessage(truncateMessage(feedback.getMessage()));
        }
        return feedbacks;
    }
    public Feedback getFeedbackById(UUID feedbackId) {
        return feedbackRepository.findFeedbackByFeedbackId(feedbackId);
    }

    public void saveFeedback(Feedback feedback) {
        feedbackRepository.save(feedback);
    }

    public void deleteFeedbackById(UUID feedbackId) {
        feedbackRepository.deleteById(feedbackId);
    }

    private String truncateMessage(String message) {
        if(message != null && message.length() > 200) {
            return message.substring(0, 200) + "...";
        }else {
            return message;
        }
    }
}
