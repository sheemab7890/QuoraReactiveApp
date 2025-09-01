package com.sheemab.QuoraReactiveApp.service;

import com.sheemab.QuoraReactiveApp.dto.QuestionRequestDto;
import com.sheemab.QuoraReactiveApp.dto.QuestionResponseDto;
import com.sheemab.QuoraReactiveApp.models.QuestionElasticDocument;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface IQuestionService {

    Mono<QuestionResponseDto> createQuestion(QuestionRequestDto questionRequestDto);

    Flux<QuestionResponseDto> searchQuestions(String query, int page, int offset);

    Flux<QuestionResponseDto> getAllQuestions(String cursor, int size);

    Mono<QuestionResponseDto> getQuestionById(String id);

    Flux<QuestionElasticDocument> serchInElastic(String query);
}
