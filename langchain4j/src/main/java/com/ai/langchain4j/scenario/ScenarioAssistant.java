package com.ai.langchain4j.scenario;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

/**
 * 声明式 AI 服务。AiServices 根据接口和消息注解生成代理，将方法调用转换为模型请求。
 */
public interface ScenarioAssistant {
    /**
     * {@code @V} 将参数绑定到提示词中的同名变量。系统消息设定讲师角色，
     * 用户消息提供本次问题。
     */
    @SystemMessage("你是面向{{audience}}的中文讲师。用简洁的语言解释，并给出一个例子。")
    @UserMessage("{{question}}")
    String explain(@V("audience") String audience, @V("question") String question);

    /**
     * 将用户文本提取为 Java 对象。框架根据返回类型生成格式要求并解析模型响应。
     * 模型可能遗漏或误填字段，调用方应按业务要求校验。
     */
    @SystemMessage("从用户文本提取订单信息。缺失的文本字段返回空字符串，数量未知时返回 0。")
    OrderDetails extract(String text);

    /** 订单提取结果。quantity 为 0 表示提示词约定的未知数量。 */
    record OrderDetails(String product, int quantity, String deliveryCity) {}
}
