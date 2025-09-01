package com.sheemab.QuoraReactiveApp.service;

import com.sheemab.QuoraReactiveApp.dto.AnswerRequestDto;
import com.sheemab.QuoraReactiveApp.dto.AnswerResponseDto;
import reactor.core.publisher.Mono;

public interface IAnswerService {

    Mono<AnswerResponseDto> createAnswer(AnswerRequestDto answerRequestDto);

    Mono<AnswerResponseDto> getAnswerById(String id);
}
