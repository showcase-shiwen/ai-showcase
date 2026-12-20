package com.ai.langchain4j.config;

import com.ai.langchain4j.service.AssistantService;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * ai service configuration
 *
 * LangChain4j提供了更简单声明式@AiService
 * 注解方式。
 */
@Configuration(proxyBeanMethods = false)
public class AssistantConfig {
    @Autowired
    private OpenAiChatModel chatModel;

    /**
     * 这种方式我们一般开发的时候不用，比较麻烦
     * @return
     */
    @Bean
    public AssistantService assistantService() {
        AssistantService assistantService = AiServices.create(AssistantService.class, chatModel); // 通过AiServices创建代理对象
        return assistantService;
    }
}
