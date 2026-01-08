package com.seeker.langchaindev.chat;

import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.StreamingChatModel;
import dev.langchain4j.service.AiServices;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 使用工厂类来返回某个对话服务的实例
 * <p>
 * 我们还可以直接通过在接口上添加 @AiService 注解，那么本工厂类都可以省去。但这其中也牺牲掉了很多灵活性。
 * 使用@AiService需要添加如下依赖：
 * <dependency>
 * <groupId>dev.langchain4j</groupId>
 * <artifactId>langchain4j-spring-boot-starter</artifactId>
 * <version>1.1.0-beta7</version>
 * </dependency>
 */
@Configuration
public class AiServiceFactory {

    @Resource
    private ChatModel chatModel;

    @Resource
    private StreamingChatModel streamingChatModel;

//    @Bean
//    public MultiRoundDialogue chatAIService() {
//        // 这里在创建ChatAIService的实现类时，同步实现了其内部的方法，统一的逻辑就是将其输入都给大模型，然后处理好结果并返回
//        return AiServices.create(MultiRoundDialogue.class, chatModel);
//    }

    @Bean
    public MultiRoundDialogue chatAIServiceWithMemory() {
        return AiServices.builder(MultiRoundDialogue.class)
                // 不同memoryId单独构建一个记忆组件
                .chatMemoryProvider(memoryId -> MessageWindowChatMemory.withMaxMessages(10))
                .chatModel(chatModel)
                .streamingChatModel(streamingChatModel)  // 调用流式接口时会根据返回类型自动使用流式响应模型
                .build();
    }
}
