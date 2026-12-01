package com.portfolio.llm.bot.service;

import reactor.core.publisher.Flux;

public interface ChatService {

    Flux<String> chatStream(String prompt);

    Flux<String> chatStream(String prompt , String conversationId);

}
