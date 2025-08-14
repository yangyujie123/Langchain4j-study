package com.ityyj.aicoderhelper.ai;

import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.service.AiServices;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AICodeHelperServiceFactory {

    @Resource
    private ChatModel qwenChatModel;

    @Resource
    private ContentRetriever contentRetriever;


    /*
        AiServices.create()方法可以创建出AI Service 的实现类，
        利用Java反射机制创建了一个实现接口的代理对象，
        代理对象负责输入和输出的转换，比如将String类型的用户消息转换为UserMessage类型并调用
        ChatModel，再将返回的AiMessage类型转换为String类型并返回给用户。
    */
    @Bean
    public AICodeHelperService createAICodeHelperService() {

        // 创建一个会话记忆
        ChatMemory chatMemory = MessageWindowChatMemory.withMaxMessages(10);

        //return AiServices.create(AICodeHelperService.class, qwenChatModel);
        return AiServices.builder(AICodeHelperService.class)
                .chatModel(qwenChatModel)
                .chatMemory(chatMemory) //会话记忆
                .chatMemoryProvider(memoryId -> MessageWindowChatMemory.withMaxMessages(10)) // 根据memoryId创建会话记忆
                .contentRetriever(contentRetriever) // RAG增强检索
                .build();
    }

}
