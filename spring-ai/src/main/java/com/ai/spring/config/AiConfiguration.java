package com.ai.spring.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
public class AiConfiguration {

    @Bean
    public ChatClient chatClient1(OpenAiChatModel model){
        return ChatClient
                .builder(model) // 创建 ChatClient 对象，并设置模型为 model
                .build(); // 构建 ChatClient 对象
    }
    @Bean
    public ChatClient chatClient2(OllamaChatModel model){
        return ChatClient
                .builder(model) // 创建 ChatClient 对象，并设置模型为 model
                .build(); // 构建 ChatClient 对象
    }
}
