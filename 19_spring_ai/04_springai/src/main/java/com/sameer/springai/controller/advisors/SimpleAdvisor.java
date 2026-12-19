package com.sameer.springai.controller.advisors;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/chat")
public class SimpleAdvisor {
    private final ChatClient chatClient;

    public SimpleAdvisor(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @GetMapping("logging")
    public String loggingAdvisor() {
        SimpleLoggerAdvisor advisor = SimpleLoggerAdvisor.builder()
                .requestToString(request -> "Request: " + request.prompt())
                .responseToString(response -> "Response: " + response.getResult())
                .build();

        return chatClient.prompt()
                .user("Tell me a fun fact about this in 2 lines: " + "java")
                .advisors(advisor)
                .call()
                .content();
    }
}
