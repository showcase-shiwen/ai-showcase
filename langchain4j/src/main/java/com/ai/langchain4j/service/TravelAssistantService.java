package com.ai.langchain4j.service;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;
import reactor.core.publisher.Flux;

/**
 * 旅游助手
 * <pre>
 *     travelAssistantService
 *     对话与提示词工程(Prompt)
 *     LangChain4j为复杂的提示词工程和对话管理，提供了一套简洁、声明式的解决方案。其核心是通过AI
 *     服务（AiServices） 与消息注解，让开发者只需定义Java接口，即可轻松编排与大模型的交互。
 *
 *     声明式开发：AI服务与消息注解
 *      通过声明一个普通的Java接口，并使用 @SystemMessage 和 @UserMessage 注解，LangChain4j 的AiServices 会自动生成其实现，并将方法调用转换为与大模型的交互。
 *      1. @SystemMessage ：为 AI 设定“人设”
 *          @SystemMessage 注解于接口或方法之上，为后续所有对话奠定行为基础。
 *              支持通过 fromResource 属性从外部文件加载模板，便于管理和更新提示词。
 *              当 @SystemMessage 内容修改后，原有的聊天记忆（ChatMemory）会失效，以确保新“身份”不受旧历史影响。
 *      2. @UserMessage ：定义用户输入模板
 *          @UserMessage 注解于方法参数上，用于指示哪个参数是用户输入。
 *          若方法只有一个参数，则它默认作为用户消息，可省略 @UserMessage 注解。
 *          当方法有多个参数时，必须用 @UserMessage 明确指定哪一个是用户输入。
 *      3. 占位符与变量注入： {{it}} 和 @V
 *          为了构建动态提示词，可以在消息模板中使用占位符，然后在运行时将方法参数注入其中。
 *          当方法只有一个参数时，可以用 {{it}} 作为默认占位符来引用它。
 *          对于多个参数，需使用 @V("变量名") 注解参数，并在提示词模板中使用 {{变量名}} 来进行注入。
 *      此外，LangChain4j 还内置了如 {{current_date}} 的实用占位符，可直接在消息模板中获取当前日期。
 *
 * </pre>
 */
@AiService(
        wiringMode = AiServiceWiringMode.EXPLICIT, // 手动指定接入模型 手动装配
        streamingChatModel = "openAiStreamingChatModel"
)
public interface TravelAssistantService {
    @SystemMessage("你是一位专业的旅游顾问，请用专业、热情的语气回答问题。")
    Flux<String> chat(String userMessage);
}
