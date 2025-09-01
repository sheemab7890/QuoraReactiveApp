package com.sheemab.QuoraReactiveApp.Controller;

import com.sheemab.QuoraReactiveApp.dto.QuestionResponseDto;
import com.sheemab.QuoraReactiveApp.models.PageResponse;
import com.sheemab.QuoraReactiveApp.service.Impl.ReactivePagingQuestionService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

//Flux<T> → ek stream of many items (0…N).
//Mono<T> → ek single item ya empty (0…1).

@RestController
@RequestMapping("/api/question")
@AllArgsConstructor
public class ReactivePagingQuestionController {

    private final ReactivePagingQuestionService reactivePagingQuestionService;


    // ==============================
    // ✅ OFFSET-BASED PAGINATION
    // Example: /questions/offset?page=2&size=5
    // - Uses page number + size (like SQL LIMIT + OFFSET)
    // - Easy, but becomes slow on huge data (because skips rows internally)
    // ==============================
    @GetMapping("/offset")
    public Mono<ResponseEntity<PageResponse<QuestionResponseDto>>> getAllOffset(
            @RequestParam(defaultValue = "0") int page,   // page number (0-based index)
            @RequestParam(defaultValue = "10") int size) { // page size (how many items per page)

        return reactivePagingQuestionService.getAllOffsetBased(page, size)
                // Wrap result in ResponseEntity.ok() if data found
                .map(ResponseEntity::ok)
                // If no data, return 204 NO CONTENT
                .defaultIfEmpty(ResponseEntity.noContent().build());
    }

    // ==============================
    // ✅ CURSOR-BASED PAGINATION
    // Example: /questions/cursor?cursor=2025-08-23T11:00:00&size=5
    // - Uses "cursor" (timestamp/ID) instead of page number
    // - Very efficient for infinite scrolling, feeds, chats
    // - Avoids performance issues of OFFSET
    // ==============================
    @GetMapping("/cursor")
    public Mono<ResponseEntity<PageResponse<QuestionResponseDto>>> getAllCursor(
            @RequestParam(required = false) String cursor, // timestamp/ID of last seen item
            @RequestParam(defaultValue = "10") int size) { // how many items to fetch

        return reactivePagingQuestionService.getAllCursorBased(cursor, size)
                // Wrap result in ResponseEntity.ok() if data found
                .map(ResponseEntity::ok)
                // If no data, return 204 NO CONTENT
                .defaultIfEmpty(ResponseEntity.noContent().build());
    }
}
