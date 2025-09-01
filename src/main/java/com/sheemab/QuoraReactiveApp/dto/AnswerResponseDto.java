package com.sheemab.QuoraReactiveApp.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class AnswerResponseDto {

    private String id;

    private String questionId;

    private String content;

    private Integer views;

    private LocalDateTime createdAt;
}
