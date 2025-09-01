package com.sheemab.QuoraReactiveApp.Repository;

import com.sheemab.QuoraReactiveApp.models.QuestionElasticDocument;
import org.springframework.data.elasticsearch.repository.ReactiveElasticsearchRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
public interface QuestionDocumentRepository extends ReactiveElasticsearchRepository<QuestionElasticDocument, String> {

    Flux<QuestionElasticDocument> findByTittleContainingOrContentContaining(String tittle, String content);
}
