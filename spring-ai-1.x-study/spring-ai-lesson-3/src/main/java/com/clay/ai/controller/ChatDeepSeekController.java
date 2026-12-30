package com.clay.ai.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatDeepSeekController {

    private final ChatClient chatClient;

    public ChatDeepSeekController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    @GetMapping(value = "/ai/chat", produces = MediaType.APPLICATION_STREAM_JSON_VALUE)
    public String chat(@RequestParam(name = "message") String message) {
        return chatClient.prompt()
                // 系统信息
                .system("""
                        你是算术计算器的代理。
                        你能够支持加法运算、乘法运算等操作，其余功能将在后续版本中添加，如果用户问的问题不支持请告知详情。
                        在提供加法运算、乘法运算等操作之前，你必须从用户处获取如下信息：两个数字，运算类型。
                        请调用自定义函数执行加法运算、乘法运算。
                        请讲中文。
                        """)
                // 用户信息
                .user(message)
                // 函数信息
                .functions("addOpeartion", "mulOpeartion")
                // 请求大模型
                .call()
                // 返回文本
                .content();
    }

}