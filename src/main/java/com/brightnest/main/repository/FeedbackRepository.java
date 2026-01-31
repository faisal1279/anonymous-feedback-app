package com.brightnest.main.repository;

import com.brightnest.main.model.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface  FeedbackRepository extends JpaRepository<Feedback, UUID> {
    List<Feedback> findByFeedbackForContainingIgnoreCase(String feedbackFor);
    List<Feedback> findByFeedbackBy(String feedbackBy);
    List<Feedback> findByFeedbackByIgnoreCaseAndFeedbackForContainingIgnoreCase(String feedbackBy, String username);
    Feedback findFeedbackByFeedbackId(UUID feedbackId);
}
