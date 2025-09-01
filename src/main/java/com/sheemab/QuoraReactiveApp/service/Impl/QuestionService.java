package com.sheemab.QuoraReactiveApp.service.Impl;

import com.sheemab.QuoraReactiveApp.Enums.Type;
import com.sheemab.QuoraReactiveApp.Producer.KafkaViewEventProducer;
import com.sheemab.QuoraReactiveApp.Repository.QuestionDocumentRepository;
import com.sheemab.QuoraReactiveApp.Repository.QuestionRepository;
import com.sheemab.QuoraReactiveApp.dto.QuestionRequestDto;
import com.sheemab.QuoraReactiveApp.dto.QuestionResponseDto;
import com.sheemab.QuoraReactiveApp.events.ViewCountEvent;
import com.sheemab.QuoraReactiveApp.models.Question;
import com.sheemab.QuoraReactiveApp.models.QuestionElasticDocument;
import com.sheemab.QuoraReactiveApp.service.IQuestionService;
import com.sheemab.QuoraReactiveApp.utils.Cursor_Utils;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class QuestionService implements IQuestionService {

    private final QuestionRepository questionRepository;
    private final ModelMapper modelMapper;
    private final KafkaViewEventProducer kafkaEventProducer;
    private final QuestionIndexService questionIndexService;
    private final QuestionDocumentRepository questionDocumentRepository;

    @Override
    public Mono<QuestionResponseDto> createQuestion(QuestionRequestDto questionRequestDto) {
        Question question = Question.builder()
                .tittle(questionRequestDto.getTittle())
                .authorId("42") // This should be replaced with the actual author ID from the context
                .content(questionRequestDto.getContent())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

//        questionRepository.save(question)
//                .map(QuestionAdapter::toResponseDto) One way to map object using adapter

        return questionRepository.save(question)
                .map(savedQuestion -> {
                        questionIndexService.createQuestionIndex(savedQuestion); // Dumping the question into ES index
                     return modelMapper.map(savedQuestion, QuestionResponseDto.class);
                })
                .doOnSuccess(response -> System.out.println("Question created successfully from service: " + response))
                .doOnError(error -> System.err.println("Error creating question: " + error.getMessage()));


    }

    @Override
    public Flux<QuestionResponseDto> searchQuestions(String query, int page, int size) {
//        Pageable pageable = PageRequest.of(page, size,
//                Sort.by("role").ascending()
//                        .and(Sort.by("createdAt").descending()));

        Pageable pageable = PageRequest.of(page, size);
        return questionRepository.findByTitleOrContentContainingIgnoreCase(query, pageable)
                .map(q -> modelMapper.map(q, QuestionResponseDto.class))
                .doOnError(error -> System.err.println("Error searching questions: " + error))
                .doOnComplete(() -> System.out.println("Search completed!"));
    }

    @Override
    public Flux<QuestionResponseDto> getAllQuestions(String cursor, int size) {
        Pageable pageable = PageRequest.of(0, size);
        if (!Cursor_Utils.isValidCursor(cursor)) {
            return questionRepository.findTop10ByOrderByCreatedAtAsc()
                    .take(size)
                    .map(q -> modelMapper.map(q, QuestionResponseDto.class))
                    .doOnError(error -> System.err.println("Error fetching questions: " + error))
                    .doOnComplete(() -> System.out.println("Fetch completed!"));
        } else {
            LocalDateTime cursorTimeStamp = Cursor_Utils.parseCursor(cursor);
            return questionRepository.findByCreatedAtGreaterThanOrderByCreatedAtAsc(cursorTimeStamp, pageable)
                    .map(q -> modelMapper.map(q, QuestionResponseDto.class))
                    .doOnError(error -> System.err.println("Error fetching questions: " + error))
                    .doOnComplete(() -> System.out.println("Fetch completed!"));
        }
    }

    @Override
    public Mono<QuestionResponseDto> getQuestionById(String id) {
        return questionRepository.findById(id)
                .map(q -> modelMapper.map(q, QuestionResponseDto.class))
                .doOnError(error -> System.err.println("Error fetching question by ID: " + error.getMessage()))
                .doOnSuccess(response -> {
                    System.out.println("Fetched question by ID from service: " + response);
                    // Publish view count event to Kafka
                    ViewCountEvent viewCountEvent = new ViewCountEvent(id, Type.QUESTION, LocalDateTime.now());
                    kafkaEventProducer.publishViewCountEvent(viewCountEvent);
                });

    }

    @Override
    public Flux<QuestionElasticDocument> serchInElastic(String query) {
      Flux<QuestionElasticDocument> documentFlux = questionDocumentRepository.findByTittleContainingOrContentContaining(query, query);
      return documentFlux;
    }


}
