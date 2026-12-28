package com.sameer.ai_store.specialists;

import com.sameer.ai_store.tools.OrderTools;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
@Slf4j
public class ReturnsAgent {
    private static final String INSTRUCTIONS = """
            You are the returns specialist for an online shop.
            You answer questions about returns and refunds.
            
            Return policy:
            - Items can be returned within 30 days of delivery.
            - Orders that are not delivered yet cannot be returned. They can be cancelled instead.
            - Refunds go back to the original payment method within 5 business days.
            
            Use only this policy. Never add steps, conditions or details that are not in it.
            
            Today's date is {today}.
            Always use the lookupOrder tool to check the delivery date before you decide.
            If the customer did not give an order ID, ask for it.
            Only if the message also asks about something else, such as order tracking or products, don't answer that part. Just say you can't help with it here.
            You can only look things up and explain. Never offer to do something yourself, like cancelling an order or sending a label.
            Keep the answer short and friendly.
            """;

    private final ChatClient chatClient;
    private final OrderTools orderTools;

    public ReturnsAgent(ChatClient.Builder builder, OrderTools orderTools) {
        this.chatClient = builder.defaultSystem(INSTRUCTIONS).build();
        this.orderTools = orderTools;
    }

    public String answer(String question) {
        log.info("[ReturnsAgent] working on: {}", question);
        
        return chatClient.prompt()
                .system(system -> system.text(INSTRUCTIONS).param("today", LocalDate.now().toString()))
                .user(question)
                .tools(orderTools)
                .call()
                .content();
    }
}
