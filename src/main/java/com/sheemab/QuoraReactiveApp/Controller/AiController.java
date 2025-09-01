package com.sheemab.QuoraReactiveApp.Controller;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@RestController
@RequiredArgsConstructor
@RequestMapping("/ai")
public class AiController {

    private final ChatClient chatClient;

    // Define your endpoints here to interact with the ChatClient
    @GetMapping("/test")
    public Mono<String> testAi(@RequestParam(required = true, value = "question") String question) {
        // Example interaction with the ChatClient
//       chatClient
//                .prompt("You are a helpful assistant. Answer the following question: " + question)
//                .call()
//                .content();
        return Mono.fromCallable(() ->
                chatClient.prompt()
                        .user(question)
                        .call()
                        .content()
        ).subscribeOn(Schedulers.boundedElastic());


    }
}
