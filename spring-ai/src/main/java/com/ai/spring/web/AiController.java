package com.ai.spring.web;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("ai")
public class AiController {
    private final ChatClient chatClient1;
    private final ChatClient chatClient2;

    public AiController(ChatClient chatClient1, ChatClient chatClient2) {
        this.chatClient1 = chatClient1;
        this.chatClient2 = chatClient2;
    }
    @RequestMapping("chat1")
    public String chat1(String question) {
        return chatClient1.prompt() // 创建一个 Prompt 对象，用于构建聊天请求。
                .user( question) // 设置用户输入的文本。
                .call() // 调用 ChatClient 对象的 call() 方法，发送聊天请求给大模型并获取响应。
                .content(); // 获取响应的文本内容
    }
    @RequestMapping("chat2")
    public String chat2(String question) {
        return chatClient2.prompt() // 创建一个 Prompt 对象，用于构建聊天请求。
                .user( question) // 设置用户输入的文本。
                .call() // 调用 ChatClient 对象的 call() 方法，发送聊天请求给大模型并获取响应。
                .content(); // 获取响应的文本内容
    }
}
