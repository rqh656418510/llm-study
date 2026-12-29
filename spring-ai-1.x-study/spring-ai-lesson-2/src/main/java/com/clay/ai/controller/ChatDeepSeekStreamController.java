package com.clay.ai.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

/**
 * ChatClient 接口的使用，基于 stream 方式
 */
@RestController
public class ChatDeepSeekStreamController {

    private final ChatClient chatClient;

    public ChatDeepSeekStreamController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    @GetMapping(value = "/ai/chat/stream", produces = "text/html;charset=UTF-8")
    public Flux<String> chat(@RequestParam(name = "message", defaultValue = "给我讲个笑话") String message) {
        return this.chatClient.prompt()
                // 用户输入信息
                .user(message)
                // 请求大模型
                .stream()
                // 返回内容
                .content();
    }

}