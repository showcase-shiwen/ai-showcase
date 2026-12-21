package com.ai.langchain4j.scenario;

import dev.langchain4j.service.SystemMessage;

/**
 * 商品助手。配置类为此接口注册库存工具，模型可请求调用该工具获取库存。
 */
public interface InventoryAssistant {
    /** 工具调用由 AiServices 执行，结果会传回模型用于生成回复。 */
    @SystemMessage("你是商品助手。查询库存时调用 stock 工具，依据工具结果回答。")
    String chat(String question);
}
