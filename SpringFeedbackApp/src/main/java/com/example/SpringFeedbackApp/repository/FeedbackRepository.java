package com.example.SpringFeedbackApp.repository;

import com.example.SpringFeedbackApp.model.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
    boolean existsByNameAndBookName(String name, String bookName);
}

