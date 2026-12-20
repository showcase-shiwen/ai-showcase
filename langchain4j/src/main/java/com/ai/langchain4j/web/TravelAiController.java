package com.ai.langchain4j.web;

import com.ai.langchain4j.service.AnnotationAiService;
import com.ai.langchain4j.service.AssistantService;
import com.ai.langchain4j.service.StreamAssistantService;
import com.ai.langchain4j.service.TravelAssistantService;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RequestMapping("travel")
@RestController
public class TravelAiController {
    @Autowired
    private TravelAssistantService travelAssistantService;

    /**
     * open api model
     * @param question
     * @return
     */
    @RequestMapping(value = "/chat",produces = "text/html;charset=utf-8")
    public Flux<String> chat(String question) {
        return travelAssistantService.chat(question);
    }

}
