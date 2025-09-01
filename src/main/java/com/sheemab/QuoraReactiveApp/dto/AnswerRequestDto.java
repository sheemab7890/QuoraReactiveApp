package com.sheemab.QuoraReactiveApp.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AnswerRequestDto {

    @NotBlank(message = "Question ID cannot be blank")
    private String questionId;

    @NotBlank(message = "Content cannot be blank")
    private String content;
}
