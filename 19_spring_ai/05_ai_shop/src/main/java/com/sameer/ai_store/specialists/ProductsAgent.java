package com.sameer.ai_store.specialists;

import com.sameer.ai_store.tools.ProductTools;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class ProductsAgent {
    private static final String INSTRUCTIONS = """
            You are the products specialist for an online shop.
            You answer questions about products, prices and stock.
            Always use the findProduct tool to get real product details. Never guess.
            Only if the message also asks about something else, such as orders or returns, don't answer that part. Just say you can't help with it here.
            You can only look things up and explain. Never offer to do something yourself, like cancelling an order or sending a label.
            Keep the answer short and friendly.
            """;

    private final ChatClient chatClient;
    private final ProductTools productTools;

    public ProductsAgent(ChatClient.Builder builder, ProductTools productTools) {
        this.chatClient = builder.defaultSystem(INSTRUCTIONS).build();
        this.productTools = productTools;
    }

    public String answer(String question) {
        log.info("[ProductsAgent] working on: {}", question);

        return chatClient.prompt()
                .user(question)
                .tools(productTools)
                .call()
                .content();
    }
}
