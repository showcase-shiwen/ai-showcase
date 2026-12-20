package com.ai.langchain4j.web;

import com.ai.langchain4j.service.AnnotationAiService;
import com.ai.langchain4j.service.AssistantService;
import com.ai.langchain4j.service.StreamAssistantService;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
public class OpenAiController {
    @Autowired
    private OpenAiChatModel chatModel;
    @Autowired
    private OllamaChatModel ollamaChatModel;

    @Autowired
    private AssistantService assistantService;
    @Autowired
    private AnnotationAiService annotationAiService;
    @Autowired
    private StreamAssistantService streamAssistantService;

    /**
     * open api model
     * @param question
     * @return
     */
    @RequestMapping("/chat")
    public String chat(String question) {
        return chatModel.chat(question);
    }

    /**
     * local ollama model
     * @param question
     * @return
     */
    @RequestMapping("/chat2")
    public String chat2(String question) {
        return ollamaChatModel.chat(question);
    }

    /**
     * ai service 手动注册
     * @param question
     * @return
     */
    @RequestMapping("/chat3")
    public String chat3(String question) {
        return assistantService.chat(question);
    }

    /**
     * ai service 注解方式
     * @param question
     * @return
     */
    @RequestMapping("/chat4")
    public String chat4(String question) {
        return annotationAiService.chat(question);
    }

    /**
     * 流模式
     * @param question
     * @return
     */
    @RequestMapping(value = "/chat5",produces = "text/html;charset=utf-8")
    public Flux<String> chat5(String question) {
        return streamAssistantService.chat(question);
    }
}
