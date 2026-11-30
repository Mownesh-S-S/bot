package com.portfolio.llm.bot.configuration;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatConfig {

    @Bean
    ChatClient llmClient(ChatClient.Builder builder){
        return builder
                .defaultSystem("You are a clear, concise customer support assistant")
                .build();
    }


}
