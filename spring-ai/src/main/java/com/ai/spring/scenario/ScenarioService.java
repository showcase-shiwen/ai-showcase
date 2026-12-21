package com.ai.spring.scenario;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.InMemoryChatMemoryRepository;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.stereotype.Service;

/** 使用 Spring AI ChatClient 演示提示词、结构化输出、记忆和工具调用。 */
@Service
public class ScenarioService {
    private final ChatClient client;
    private final MessageChatMemoryAdvisor memoryAdvisor;
    private final InventoryTools inventory = new InventoryTools();

    public ScenarioService(OpenAiChatModel model) {
        this.client = ChatClient.builder(model).build();
        // 使用内存仓库保存消息，窗口大小按消息条数计算。
        ChatMemory memory = MessageWindowChatMemory.builder()
                .chatMemoryRepository(new InMemoryChatMemoryRepository())
                .maxMessages(20)
                .build();
        // Advisor 在模型调用前后读取和保存会话消息。
        this.memoryAdvisor = MessageChatMemoryAdvisor.builder(memory).build();
    }

    /** 将受众填入系统提示词模板，将问题作为用户消息发送。 */
    public String explain(String audience, String question) {
        return client.prompt()
                .system(s -> s.text("你是面向{audience}的中文讲师。用简洁的语言解释，并给出一个例子。")
                        .param("audience", audience))
                .user(question)
                .call().content();
    }

    /**
     * 根据返回类型生成结构化输出要求，并将响应映射为订单对象。
     * 模型输出仍需按业务规则校验。
     */
    public OrderDetails extract(String text) {
        return client.prompt()
                .system("从用户文本提取订单信息。缺失的文本字段返回空字符串，数量未知时返回 0。")
                .user(text)
                .call().entity(OrderDetails.class);
    }

    /**
     * 使用会话编号选择历史记录。相同编号共享历史，进程重启后内存记录会丢失。
     */
    public String chat(String sessionId, String message) {
        return client.prompt()
                .system("你是一位中文学习助手，结合当前会话历史回答。")
                .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, sessionId))
                .advisors(memoryAdvisor)
                .user(message)
                .call().content();
    }

    /** 注册库存工具；模型请求调用时，框架执行方法并将结果交回模型。 */
    public String tools(String question) {
        return client.prompt()
                .system("你是商品助手。查询库存时调用 stock 工具，依据工具结果回答。")
                .user(question)
                .tools(inventory)
                .call().content();
    }

    /** 订单提取结果。quantity 为 0 表示提示词约定的未知数量。 */
    public record OrderDetails(String product, int quantity, String deliveryCity) {}
}
