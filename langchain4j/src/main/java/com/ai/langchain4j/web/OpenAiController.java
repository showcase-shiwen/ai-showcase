package com.ai.langchain4j.web;

import com.ai.langchain4j.service.AnnotationAiService;
import com.ai.langchain4j.service.AssistantService;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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

    @RequestMapping("/chat")
    public String chat(String question) {
        return chatModel.chat(question);
    }

    @RequestMapping("/chat2")
    public String chat2(String question) {
        return ollamaChatModel.chat(question);
    }

    @RequestMapping("/chat3")
    public String chat3(String question) {
        return assistantService.chat(question);
    }
    @RequestMapping("/chat4")
    public String chat4(String question) {
        return annotationAiService.chat(question);
    }
}
