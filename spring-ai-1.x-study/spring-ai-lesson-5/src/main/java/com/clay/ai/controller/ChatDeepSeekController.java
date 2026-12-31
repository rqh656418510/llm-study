package com.clay.ai.controller;

import com.alibaba.cloud.ai.dashscope.chat.DashScopeChatOptions;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.memory.InMemoryChatMemory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatDeepSeekController {

    private static final String DEFAULT_PROMPT = "你是一个博学的智能聊天助手，请根据用户提问回答！";

    private final ChatClient dashScopeChatClient;

    public ChatDeepSeekController(ChatClient.Builder chatClientBuilder) {
        this.dashScopeChatClient = chatClientBuilder.defaultSystem(DEFAULT_PROMPT)
                // 实现 Chat Memory 的 Advisor；本示例使用默认会话，实际业务中应指定会话 ID 区分用户上下文
                .defaultAdvisors(new MessageChatMemoryAdvisor(new InMemoryChatMemory()))
                // 实现 Logger 的 Advisor
                .defaultAdvisors(new SimpleLoggerAdvisor())
                // 设置 ChatClient 中 ChatModel 的 Options 参数，默认使用 qwen-plus 模型
                .defaultOptions(DashScopeChatOptions.builder().withTopP(0.7).build()).build();
    }

    @GetMapping(value = "/ai/chat")
    public String chat(@RequestParam(name = "message", defaultValue = "hello") String message) {
        return dashScopeChatClient.prompt().user(message).call().content();
    }

}