package com.sheemab.QuoraReactiveApp.Repository;

import com.sheemab.QuoraReactiveApp.models.Question;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

import java.time.LocalDateTime;

@Repository
public interface QuestionRepository extends ReactiveMongoRepository<Question, String> {

    // Flux<Question> findByTitleContaining(String title);

    @Query("{ '$or' : [ { 'tittle' : { $regex: ?0, $options: 'i'} }, { 'content' : {$regex: ?0, $options: 'i'} } ] }")
    Flux<Question> findByTitleOrContentContainingIgnoreCase(String searchTerm , Pageable pageable); //$options : 'i' makes the query case insensitive

    Flux <Question> findByCreatedAtGreaterThanOrderByCreatedAtAsc(LocalDateTime cursor, Pageable pageable);

    Flux<Question> findTop10ByOrderByCreatedAtAsc();

    Flux<Question> findAllByOrderByCreatedAtAsc(Pageable pageable);

    // Offset pagination
    Flux<Question> findAllBy(Pageable pageable);
}
