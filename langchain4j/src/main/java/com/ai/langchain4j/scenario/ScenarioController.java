package com.ai.langchain4j.scenario;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/scenarios")
/** 场景演示入口，接收 JSON 请求并交给 AI 服务处理。 */
public class ScenarioController {
    private final ScenarioAssistant assistant;
    private final MemoryAssistant memory;
    private final InventoryAssistant inventory;

    public ScenarioController(ScenarioAssistant assistant, MemoryAssistant memory, InventoryAssistant inventory) {
        this.assistant = assistant;
        this.memory = memory;
        this.inventory = inventory;
    }

    /** 根据受众和问题生成解释。 */
    @PostMapping("/prompt")
    public String prompt(@RequestBody PromptRequest request) {
        return assistant.explain(request.audience(), request.question());
    }

    /** 从消息中提取订单字段，返回 JSON 对象。 */
    @PostMapping("/extract")
    public ScenarioAssistant.OrderDetails extract(@RequestBody MessageRequest request) {
        return assistant.extract(request.message());
    }

    /** 使用路径中的 sessionId 区分会话历史。 */
    @PostMapping("/memory/{sessionId}")
    public String memory(@PathVariable String sessionId, @RequestBody MessageRequest request) {
        return memory.chat(sessionId, request.message());
    }

    /** 让助手按需调用库存查询工具。 */
    @PostMapping("/tools")
    public String tools(@RequestBody MessageRequest request) {
        return inventory.chat(request.message());
    }

    /** 提示词场景的受众和问题。 */
    public record PromptRequest(String audience, String question) {}
    /** 提取、记忆和工具场景共用的消息体。 */
    public record MessageRequest(String message) {}
}
