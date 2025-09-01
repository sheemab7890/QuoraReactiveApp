package com.sheemab.QuoraReactiveApp.Producer;

import com.sheemab.QuoraReactiveApp.config.KafkaConfig;
import com.sheemab.QuoraReactiveApp.events.ViewCountEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KafkaViewEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publishViewCountEvent(ViewCountEvent event) {
        kafkaTemplate.send(KafkaConfig.TOPIC_NAME, event.getTargetId(), event) //(TOPIC, KEY, VALUE)
                .whenComplete((result, err) -> {
                    if (err != null) {
                        System.out.println("Failed to send event to Kafka: " + err.getMessage());
                    } else {
                        System.out.println("Event sent to Kafka successfully, offset: " + result.getRecordMetadata().offset());
                    }
                });
    }
}
