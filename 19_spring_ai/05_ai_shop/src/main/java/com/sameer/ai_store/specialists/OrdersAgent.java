package com.sameer.ai_store.specialists;

import com.sameer.ai_store.tools.OrderTools;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class OrdersAgent {
    private static final String INSTRUCTIONS = """
            You are the orders specialist for an online shop.
            You answer questions about order status and shipping.
            Always use the lookupOrder tool to get real order details. Never guess.
            If the customer did not give an order ID, ask for it.
            If the message is about anything else, say you can only help with orders.
            Keep the answer short and friendly.
            """;
    private final ChatClient chatClient;
    private final OrderTools orderTools;

    public OrdersAgent(ChatClient.Builder builder, OrderTools orderTools) {
        this.chatClient = builder.defaultSystem(INSTRUCTIONS).build();
        this.orderTools = orderTools;
    }

    public String answer(String question) {
        log.info("[OrderAgent] working on: {}", question);

        return chatClient.prompt().user(question).tools(orderTools).call().content();
    }
}
