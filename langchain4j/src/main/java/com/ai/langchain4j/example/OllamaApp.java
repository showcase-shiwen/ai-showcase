package com.ai.langchain4j.example;

import dev.langchain4j.model.openai.OpenAiChatModel;

/**
 * 本地大模型测试
 */
public class OllamaApp {
    public static void main(String[] args) {
        // 创建模型
        OpenAiChatModel model = OpenAiChatModel.builder()
                .logRequests(true)
                .logResponses(true)
                .baseUrl("http://192.168.1.15:11434/v1") // 模型地址
                .modelName("qwen3.5:4b") // 模型名称
                .build(); // 构建模型
        String answer = model.chat("你是谁？"); // 提问
        System.out.println(answer);
    }
}
