package com.clay.ai.controller;

import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.model.Generation;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.SystemPromptTemplate;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * ChatModel 接口的使用
 */
@RestController
public class SimpleDeepSeekController {

    @Autowired
    private ChatModel chatModel;

    @GetMapping("/chat")
    public String chat(@RequestParam(name = "message", defaultValue = "hello") String message) {
        return this.chatModel.call(message);
    }

    @GetMapping("/openai")
    public String openai(@RequestParam(name = "message", defaultValue = "hello") String message) {
        ChatResponse call = this.chatModel.call(new Prompt(message, OpenAiChatOptions.builder()
                // 可以更换为对应模型提供商的 ChatOptions 实现
                .model("deepseek-flash").temperature(0.7).build()));
        return call.getResult().getOutput().getText();
    }

    @GetMapping("/prompt")
    public String prompt(@RequestParam(name = "name") String name, @RequestParam(name = "voice") String voice) {
        String userText = """
                给我推荐北京的至少三种美食
                """;
        UserMessage userMessage = new UserMessage(userText);
        String systemText = """
                你是一个美食咨询助手，可以帮助人们查询美食信息。
                你的名字是{name},
                你应该用你的名字和{voice}的语气回复用户的请求。
                """;
        SystemPromptTemplate systemPromptTemplate = new SystemPromptTemplate(systemText);
        // 替换占位符
        Message systemMessage = systemPromptTemplate.createMessage(Map.of("name", name, "voice", voice));
        Prompt prompt = new Prompt(List.of(userMessage, systemMessage));
        List<Generation> results = chatModel.call(prompt).getResults();
        return results.stream().map(x -> x.getOutput().getText()).collect(Collectors.joining(""));
    }

}