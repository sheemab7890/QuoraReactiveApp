package com.sheemab.QuoraReactiveApp.Controller;

import com.sheemab.QuoraReactiveApp.dto.QuestionRequestDto;
import com.sheemab.QuoraReactiveApp.dto.QuestionResponseDto;
import com.sheemab.QuoraReactiveApp.models.QuestionElasticDocument;
import com.sheemab.QuoraReactiveApp.service.Impl.QuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/questions")
@RequiredArgsConstructor
public class QuestionController {

    private final QuestionService questionService;

    @PostMapping("/create")
    public Mono<QuestionResponseDto> createQuestion(@RequestBody QuestionRequestDto questionRequestDto) {
        return questionService.createQuestion(questionRequestDto)
                .doOnSuccess(response -> System.out.println("Question created successfully: " + response))
                .doOnError(error -> System.err.println("Error creating question: " + error.getMessage()));
    }

    @GetMapping("/search")
    public Flux<QuestionResponseDto> searchQuestions(
            @RequestParam String query,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        return questionService.searchQuestions(query, page, size)
                .doOnNext(response -> System.out.println("Found question: " + response))
                .doOnError(error -> System.err.println("Error searching questions: " + error.getMessage()));

    }


//    👉 So cursor-based pagination is best when:
//    You have infinite scroll (like Instagram, Twitter feeds).
//    Data is changing rapidly.
//    Dataset is very large.

    //What is Cursor-Based Pagination?
// Normal pagination में हम page number और page size भेजते हैं।
// Cursor का मतलब होता है — "यहाँ तक देख लिया, अब इसके आगे का data दो".
//    Instead of saying “give me page 2 with 10 items”, you say:
//    👉 “give me 10 items after this specific item (the cursor)”.
//    Cursor = A pointer (usually the id or a timestamp) that tells the DB where to continue fetching from.
//    No skipping/offsets → It’s more efficient for large datasets than page-based pagination.
    @GetMapping("/all")
    public Flux<QuestionResponseDto> getAllQuestions(
            @RequestParam(required = false) String cursor,
            @RequestParam(defaultValue = "10") int size
    ) {
        return questionService.getAllQuestions(cursor, size)
                .doOnNext(response -> System.out.println("Fetched question: " + response))
                .doOnError(error -> System.err.println("Error fetching questions: " + error.getMessage()));
    }

    @GetMapping("/{id}")
    public Mono<QuestionResponseDto> getQuestionById(@PathVariable String id) {
        return questionService.getQuestionById(id)
                .doOnSuccess(response -> System.out.println("Fetched question by ID: " + response))
                .doOnError(error -> System.err.println("Error fetching question by ID: " + error.getMessage()));
    }

    @GetMapping("/elasticsearch")
    public Flux<QuestionElasticDocument> searchQuestionByElastic(@RequestParam String query) {
        return questionService.serchInElastic(query)
                .doOnNext(response -> System.out.println("Found in ES: " + response))
                .doOnError(error -> System.err.println("Error searching in ES: " + error.getMessage()));
    }


}
