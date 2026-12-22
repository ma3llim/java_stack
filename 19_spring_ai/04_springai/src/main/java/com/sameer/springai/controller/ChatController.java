package com.sameer.springai.controller;

import com.sameer.springai.controller.advisors.DisclaimerAdvisor;
import com.sameer.springai.controller.advisors.PersonaAdvisor;
import com.sameer.springai.controller.advisors.TimingAdvisor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SafeGuardAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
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

    public ChatController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @GetMapping
    public String chat(@RequestParam String followUpQuestion) {
        Message systemMessage = new SystemMessage("You are a helpful Java Tutor");
        Message userMessage = new UserMessage("What is a Java Record?");
        Message prioryReply = new AssistantMessage("A record is a compact way to declare an immutable class e.g." +
                "`record Point(int x, int y){}`.");
        Message newUserMessage = new UserMessage(followUpQuestion);

        Prompt prompt = new Prompt(List.of(systemMessage, userMessage));

        return chatClient.prompt(prompt)
                .call()
                .content();
    }

    @GetMapping("logging")
    public String loggingAdvisor(
            @RequestParam String persona,
            @RequestParam String question) {
        SimpleLoggerAdvisor advisor = SimpleLoggerAdvisor.builder()
                .requestToString(request -> "Request: " + request.prompt())
                .responseToString(response -> "Response: " + response.getResult())
                .build();

        SafeGuardAdvisor safeGuardAdvisor = SafeGuardAdvisor.builder()
                .sensitiveWords(List.of("password", "credit card"))
                .failureResponse("I'm sorry, can't help you with that")
                .build();

        return chatClient.prompt()
                .user(question)
                .advisors(
                        advisor,
                        safeGuardAdvisor,
                        new PersonaAdvisor(persona, 0),
                        new DisclaimerAdvisor(1),
                        new TimingAdvisor(2)
                ).call()
                .content();
    }
}
