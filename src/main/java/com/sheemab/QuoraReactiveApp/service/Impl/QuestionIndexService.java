package com.sheemab.QuoraReactiveApp.service.Impl;

import com.sheemab.QuoraReactiveApp.Repository.QuestionDocumentRepository;
import com.sheemab.QuoraReactiveApp.models.Question;
import com.sheemab.QuoraReactiveApp.models.QuestionElasticDocument;
import com.sheemab.QuoraReactiveApp.service.IQuestionIndexService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class QuestionIndexService implements IQuestionIndexService {
    private final QuestionDocumentRepository questionDocumentRepository;

    @Override
    public void createQuestionIndex(Question Question) {
        QuestionElasticDocument questionElasticDocument = QuestionElasticDocument.builder()
                .id(Question.getId())
                .tittle(Question.getTittle())
                .content(Question.getContent())
                .build();
        questionDocumentRepository.save(questionElasticDocument);

    }
}
