package com.ai.langchain4j.scenario;

import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** 创建场景所需的 AI 服务，并复用 Spring 中配置的 OpenAI 兼容模型。 */
@Configuration(proxyBeanMethods = false)
public class ScenarioConfiguration {
    /** 创建提示词和结构化提取代理。 */
    @Bean
    ScenarioAssistant scenarioAssistant(OpenAiChatModel model) {
        return AiServices.create(ScenarioAssistant.class, model);
    }

    /**
     * 为不同会话创建独立的消息窗口，每个窗口最多保留 20 条消息。
     * 默认记忆存储在进程内，重启后历史会丢失。
     */
    @Bean
    MemoryAssistant memoryAssistant(OpenAiChatModel model) {
        return AiServices.builder(MemoryAssistant.class)
                .chatModel(model)
                .chatMemoryProvider(id -> MessageWindowChatMemory.builder().id(id).maxMessages(20).build())
                .build();
    }

    /** 将库存查询方法注册到商品助手，供模型按需调用。 */
    @Bean
    InventoryAssistant inventoryAssistant(OpenAiChatModel model) {
        return AiServices.builder(InventoryAssistant.class)
                .chatModel(model)
                .tools(new InventoryTools())
                .build();
    }
}
