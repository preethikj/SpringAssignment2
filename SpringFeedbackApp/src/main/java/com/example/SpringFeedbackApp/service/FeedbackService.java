package com.example.SpringFeedbackApp.service;

import com.example.SpringFeedbackApp.dto.FeedbackDto;
import com.example.SpringFeedbackApp.model.Feedback;
import com.example.SpringFeedbackApp.repository.FeedbackRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class FeedbackService {

    private final FeedbackRepository feedbackRepository;

    public boolean save(FeedbackDto feedbackDto) {

        // CHECK DUPLICATE
        boolean alreadyExists =
                feedbackRepository.existsByNameAndBookName(
                        feedbackDto.getName(),
                        feedbackDto.getBookName()
                );

        if (alreadyExists) {

            return false;
        }

        Feedback feedback = Feedback.builder()
                .name(feedbackDto.getName())
                .bookName(feedbackDto.getBookName())
                .feedback(feedbackDto.getFeedback())
                .build();

        feedbackRepository.save(feedback);

        return true;
    }
}