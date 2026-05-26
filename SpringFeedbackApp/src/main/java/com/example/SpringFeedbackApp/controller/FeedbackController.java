package com.example.SpringFeedbackApp.controller;

import com.example.SpringFeedbackApp.dto.FeedbackDto;
import com.example.SpringFeedbackApp.service.FeedbackService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@AllArgsConstructor
public class FeedbackController {

    private final FeedbackService feedbackService;

    @GetMapping("/feedback")
    public String showForm(Model model) {

        model.addAttribute("feedback", new FeedbackDto());

        return "feedback-form";
    }

    @PostMapping("/saveFeedback")
    public String saveFeedback(
            @Valid @ModelAttribute("feedback") FeedbackDto feedbackDto,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            return "feedback-form";
        }
        boolean saved = feedbackService.save(feedbackDto);
        // DUPLICATE CHECK
        if (!saved) {
            model.addAttribute("duplicateError",
                    "You already submitted feedback for this book.");
            return "feedback-form";
        }

        model.addAttribute("message",
                "Feedback Saved Successfully!");
        return "success";
    }
}