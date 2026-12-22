package com.sameer.springai.controller.advisors;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClientRequest;
import org.springframework.ai.chat.client.ChatClientResponse;
import org.springframework.ai.chat.client.advisor.api.CallAdvisor;
import org.springframework.ai.chat.client.advisor.api.CallAdvisorChain;

@Slf4j
public class TimingAdvisor implements CallAdvisor {
    private final int order;

    public TimingAdvisor(int order) {
        this.order = order;
    }

    @Override
    public ChatClientResponse adviseCall(ChatClientRequest chatClientRequest, CallAdvisorChain callAdvisorChain) {

        long start = System.currentTimeMillis();

        ChatClientResponse response = callAdvisorChain.nextCall(chatClientRequest);
        log.info("[TimingAdvisor] call took {} ms", (System.currentTimeMillis() - start));

        return response;
    }

    @Override
    public String getName() {
        return "TimingAdvisor";
    }

    @Override
    public int getOrder() {
        return order;
    }
}
