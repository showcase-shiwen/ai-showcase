package com.ai.langchain4j.service;


import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;

/**
 * <dependency>
 *             <groupId>dev.langchain4j</groupId>
 *             <artifactId>langchain4j-spring-boot-starter</artifactId>
 *             <version>1.25.0-beta35</version>
 *         </dependency>
 *
 */
@AiService(
        wiringMode = AiServiceWiringMode.EXPLICIT, // 手动指定接入模型 手动装配
//        chatModel = "openAiChatModel" // 指定模型 openAiChatModel
        chatModel = "ollamaChatModel" // 指定模型 ollamaChatModel
)
public interface AnnotationAiService {
    String chat(String question);
}
