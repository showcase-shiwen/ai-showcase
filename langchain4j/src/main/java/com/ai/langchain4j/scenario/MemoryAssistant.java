package com.ai.langchain4j.scenario;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;

/** 按会话编号读取和更新历史的学习助手。 */
public interface MemoryAssistant {
    @SystemMessage("你是一位中文学习助手，结合当前会话历史回答。")
    /**
     * @param sessionId 会话标识，供框架选择对应的聊天记忆
     * @param message 本轮用户消息
     * @return 模型结合当前会话历史生成的回复
     */
    String chat(@MemoryId String sessionId, @UserMessage String message);
}
