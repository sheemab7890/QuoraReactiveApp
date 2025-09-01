package com.sheemab.QuoraReactiveApp.Consumer;

import com.sheemab.QuoraReactiveApp.Repository.QuestionRepository;
import com.sheemab.QuoraReactiveApp.config.KafkaConfig;
import com.sheemab.QuoraReactiveApp.events.ViewCountEvent;
import lombok.AllArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class KafkaViewEventConsumer {

    private final QuestionRepository questionRepository;

    @KafkaListener(
            topics = KafkaConfig.TOPIC_NAME,
            groupId = "view-count-consumer",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void consumeViewCountEvent(ViewCountEvent viewCountEvent){
      questionRepository.findById(viewCountEvent.getTargetId())
              .flatMap(question -> {  //We use flatMap because we are returning a Mono<Question> from  return questionRepository.save(question);
                  Integer view = question.getViews();
                  question.setViews(view == null ? 1 : view + 1); //Agar view null hai to 1 set krdo otherwise view+1
                  return questionRepository.save(question);
              }) //flatmap use kiya hah ku ki questionRepository.save(question) hme MONO milega flatmap isko flat kr deega
              .subscribe(updatedQuestion -> {
                  System.out.println("Updated question view count: " + updatedQuestion.getViews());
              }, error -> {
                  System.err.println("Error updating question view count: " + error.getMessage());
              });
    }

}
