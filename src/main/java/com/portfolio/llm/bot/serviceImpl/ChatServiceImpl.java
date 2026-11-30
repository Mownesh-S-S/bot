package com.portfolio.llm.bot.serviceImpl;

import com.portfolio.llm.bot.service.ChatService;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public class ChatServiceImpl implements ChatService {

    private final ChatClient chatClient;

    @Autowired
    ChatServiceImpl(ChatClient chatClient){
        this.chatClient = chatClient;
    }

    @Override
    public Flux<String> chatStream(String prompt) {
        return chatClient.prompt().user(prompt).stream().content();
    }
}
