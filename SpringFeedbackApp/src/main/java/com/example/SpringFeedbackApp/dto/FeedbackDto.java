package com.example.SpringFeedbackApp.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FeedbackDto {

    private Long id;

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Book Name is required")
    private String bookName;

    @NotBlank(message = "Feedback is required")
    private String feedback;
}