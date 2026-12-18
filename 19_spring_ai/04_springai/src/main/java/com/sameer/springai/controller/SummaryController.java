package com.sameer.springai.controller;

import com.sameer.springai.dto.Summary;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/summary")
public class SummaryController {
    private final ChatClient chatClient;

    public SummaryController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @GetMapping
    public Summary generateSummary() {
        return chatClient.prompt()
                .system("""
                        You are an expert text summarizer.
                        
                        Analyze the given text and generate:
                        1. A short and meaningful title.
                        2. A concise summary.
                        3. Important key points.
                        4. The category of the given text.
                        
                        Return the result in the requested structured format.
                        """)
                .user("Spring Boot is a Java framework used to build standalone and production-ready applications. It simplifies Spring application development by providing auto-configuration, embedded servers, and starter dependencies. Developers can build REST APIs, microservices, and enterprise applications with less configuration.")
                .call()
                .entity(Summary.class);
    }
}