package com.portfolio.llm.bot.controller;

import com.portfolio.llm.bot.service.ChatService;
import com.portfolio.llm.bot.serviceImpl.ChatServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

@RestController
@Validated
@RequestMapping("api/v1/chat")
@Slf4j
public class ChatController {

    private final ChatService chatService;

    @Autowired
    ChatController(ChatService chatService){
        this.chatService = chatService;
    }

    @GetMapping(value = "/chatStream", produces = {MediaType.TEXT_EVENT_STREAM_VALUE})
    public Flux<String> streamChat(
            @RequestParam("prompt") String prompt,
            @RequestHeader(value = "conversation-id") String conversationId
    ){
        log.info(conversationId);
        return this.chatService.chatStream(prompt, conversationId);
    }

}
