package com.ai.langchain4j.example;

import dev.langchain4j.model.openai.OpenAiChatModel;

/**
 * openai 测试
 */
public class OpenAIApp {
    public static void main(String[] args) {
        // 创建模型
        OpenAiChatModel model = OpenAiChatModel.builder()
                .logRequests(true)
                .logResponses(true)
                .baseUrl("https://api.deepseek.com/v1") // 模型地址
                .modelName("deepseek-v4-flash") // 模型名称
                .apiKey(System.getenv("OPEN_AI_KEY"))
                .build(); // 构建模型
        String answer = model.chat("你是谁？"); // 提问
        System.out.println(answer);
    }
}
