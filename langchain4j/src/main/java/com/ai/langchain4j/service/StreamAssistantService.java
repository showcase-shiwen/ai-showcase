package com.ai.langchain4j.service;

import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;
import reactor.core.publisher.Flux;

@AiService(
        wiringMode = AiServiceWiringMode.EXPLICIT, // 手动指定接入模型 手动装配
//        streamingChatModel = "openAiChatModel" // 指定模型 openAiChatModel 这样是不行的
        streamingChatModel = "openAiStreamingChatModel" // 指定模型 ollamaChatModel
)
public interface StreamAssistantService {
    Flux<String> chat(String userMessage);
}
