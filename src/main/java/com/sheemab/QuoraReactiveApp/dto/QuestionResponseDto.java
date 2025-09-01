package com.sheemab.QuoraReactiveApp.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class QuestionResponseDto {

    private String id;

    private String tittle;

    private String authorId;

    private Integer views;

    private String content;

    private LocalDateTime createdAt;

}
