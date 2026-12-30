package com.clay.ai.controller;

import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatDeepSeekController {

    /**
     * 注入 Ollama 的 ChatModel
     */
    @Autowired
    private OllamaChatModel ollamaChatModel;

    @GetMapping(value = "/ai/chat")
    public String chat(@RequestParam(name = "message", defaultValue = "hello") String message) {
        String reponse = this.ollamaChatModel.call(message);
        System.out.println(reponse);
        return reponse;
    }

}