package com.sheemab.QuoraReactiveApp.adapter;

import com.sheemab.QuoraReactiveApp.dto.QuestionResponseDto;
import com.sheemab.QuoraReactiveApp.models.Question;

public class QuestionAdapter {

    public static QuestionResponseDto toResponseDto(Question question) {
        return QuestionResponseDto.builder()
                .id(question.getId())
                .tittle(question.getTittle())
                .authorId(question.getAuthorId())
                .content(question.getContent())
                .createdAt(question.getCreatedAt())
                .build();
    }
}
