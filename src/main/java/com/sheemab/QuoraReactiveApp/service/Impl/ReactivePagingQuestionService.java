package com.sheemab.QuoraReactiveApp.service.Impl;

import com.sheemab.QuoraReactiveApp.Repository.QuestionRepository;
import com.sheemab.QuoraReactiveApp.dto.QuestionResponseDto;
import com.sheemab.QuoraReactiveApp.models.PageResponse;
import com.sheemab.QuoraReactiveApp.utils.Cursor_Utils;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class ReactivePagingQuestionService {

    private final QuestionRepository questionRepository;
    private final ModelMapper modelMapper;

    // ✅ Offset-based pagination
    public Mono<PageResponse<QuestionResponseDto>> getAllOffsetBased(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);

        Mono<Long> totalItemsMono = questionRepository.count();
        Flux<QuestionResponseDto> dataFlux = questionRepository.findAllBy(pageable)
                .map(q -> modelMapper.map(q, QuestionResponseDto.class)); // ✅ Entity → DTO

        return dataFlux.collectList()  //  // Mono<List<Question>>
                .zipWith(totalItemsMono, (data, totalItems) -> {
                    int totalPages = (int) Math.ceil((double) totalItems / size);

                    PageResponse.PaginationMeta meta = new PageResponse.PaginationMeta();
                    meta.setCurrentPage(page);
                    meta.setPageSize(size);
                    meta.setTotalItems(totalItems);
                    meta.setTotalPages(totalPages);
                    meta.setNextPage(page < totalPages - 1 ? "/api/questions/offset?page=" + (page + 1) + "&size=" + size : null);
//                    1. NextPage
//                    👉 page < totalPages - 1
//                    This condition checks: kya current page last page se pehle hai?
//                    Agar tum last page par nahi ho → Next Page ka link generate hoga.
//                    Agar tum already last page par ho → null (no next page).
                    meta.setPreviousPage(page > 0 ? "/api/questions/offset?page=" + (page - 1) + "&size=" + size : null);
//                    2. PreviousPage
//                       👉 page > 0
//                    Ye check karta hai: kya current page first page se aage hai?
//                    Agar tum first page (0) par ho → koi previous nahi, so null.
//                    Agar tum 1,2,3,... par ho → previous ka link banega.

                    return new PageResponse<>(data, meta);
                });

        /*

        return dataFlux.collectList()   // Mono<List<Question>>
        .zipWith(totalItemsMono) // combine with Mono<Long>
        .map(tuple -> {
            List<QuestionResponseDto> data = tuple.getT1(); // pehla wala (list of questions)
            long totalItems = tuple.getT2();     // doosra wala (total count)

            // yahan se response bana raha hai
            return new PageResponse<>(data, ...);
        });


    🔹 Example of zipWith (Tuple2 usage)

    Mono<String> name = Mono.just("PtaKro");
    Mono<Integer> age = Mono.just(22);

    name.zipWith(age)
        .map(tuple -> {
            String n = tuple.getT1(); // "PtaKro"
            Integer a = tuple.getT2(); // 22
            return n + " is " + a + " years old.";
        });

    👉 zipWith combines results into Tuple2<T1, T2>
       getT1() = first, getT2() = second
    */


    }

    // ✅ Cursor-based pagination (using createdAt)
    public Mono<PageResponse<QuestionResponseDto>> getAllCursorBased(String cursor, int size) {
        PageRequest pageable = PageRequest.of(0, size);

        Flux<QuestionResponseDto> dataFlux;

        if (!Cursor_Utils.isValidCursor(cursor)) {
            // First page → no cursor
            dataFlux = questionRepository.findAllByOrderByCreatedAtAsc(pageable)
                    .map(q -> modelMapper.map(q, QuestionResponseDto.class)); // Entity → DTO
        } else {
            // Next page → valid cursor
            LocalDateTime cursorTimeStamp = Cursor_Utils.parseCursor(cursor);
            dataFlux = questionRepository.findByCreatedAtGreaterThanOrderByCreatedAtAsc(cursorTimeStamp, pageable)
                    .map(q -> modelMapper.map(q, QuestionResponseDto.class)); // Entity → DTO
        }


        return dataFlux.collectList() // Mono<List<Question>>
                .map(data -> {

                    PageResponse.PaginationMeta meta = new PageResponse.PaginationMeta();
//                    meta.setCurrentPage(!data.isEmpty() ? null : 0);
//                    meta.setTotalItems();
                    meta.setPageSize(size);
                    meta.setNextCursor(data.isEmpty() ? null : data.get(data.size() - 1).getCreatedAt().toString());

                    return new PageResponse<>(data, meta);
                });
    }

}
