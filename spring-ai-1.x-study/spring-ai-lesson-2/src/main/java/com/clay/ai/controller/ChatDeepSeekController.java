package com.clay.ai.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * ChatClient 接口的使用，基于 call 方式
 */
@RestController
public class ChatDeepSeekController {

    private final ChatClient chatClient;

    public ChatDeepSeekController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    @GetMapping("/ai/chat")
    public String chat(@RequestParam(name = "message", defaultValue = "给我讲个笑话") String message) {
        return this.chatClient.prompt()
                // 用户输入信息
                .user(message)
                // 请求大模型
                .call()
                // 返回文本
                .content();
    }

}