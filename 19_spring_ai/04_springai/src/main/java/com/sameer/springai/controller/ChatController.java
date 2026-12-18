package com.sameer.springai.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/chat")
public class ChatController {
    private final ChatClient chatClient;
    private final ChatClient chatClientWithDefaultPersona;

    public ChatController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
        this.chatClientWithDefaultPersona = builder
                .defaultSystem("You are a strick technical interview conduction a java backend interview" +
                        "ask probing follow-up question in your response")
                .build();
    }

    @GetMapping
    public String chat(@RequestParam String followUpQuestion){
        Message systemMessage = new SystemMessage("You are a helpful Java Tutor");
        Message userMessage = new UserMessage("What is a Java Record?");
        Message prioryReply = new AssistantMessage("A record is a compact way to declare an immutable class e.g." +
                "`record Point(int x, int y){}`.");
        Message newUserMessage = new UserMessage(followUpQuestion);

        Prompt prompt = new Prompt(List.of(systemMessage, userMessage, prioryReply, newUserMessage));

        return chatClient.prompt(prompt)
                .call()
                .content();
    }
}
