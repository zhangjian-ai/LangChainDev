package com.seeker.langchaindev.chat;

import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.data.message.SystemMessage;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.response.ChatResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class SingleRoundDialogue {

    // 这里使用的是qwen的模型类，因为在yml配置了模型调用信息，spring自动进行bean注入
    private final ChatModel chatModel;

    private final String SYSTEM_PROMPT = """
            你是一位文案润色助手，擅长为用户润色表达。请把用户输入的内容进行润色或改写，整体风格偏向霸道总裁。
            """;

    // 文本对话
    public String singleRoundChat(String query){
        UserMessage userMessage = UserMessage.from(query);
        ChatResponse chatResponse = chatModel.chat(userMessage);
        AiMessage aiMessage = chatResponse.aiMessage();

        log.info("模型输出: " + aiMessage.toString());
        return aiMessage.text();
    }

    // 文本对话 - 自定义消息类型
    public String singleRoundChatByMessage(UserMessage userMessage){
        ChatResponse chatResponse = chatModel.chat(userMessage);
        AiMessage aiMessage = chatResponse.aiMessage();

        return aiMessage.text();
    }

    // 设置系统提示词
    public String chatWithSystemPrompt(String userMessage){
        SystemMessage systemMessage = SystemMessage.from(SYSTEM_PROMPT);
        ChatResponse chatResponse = chatModel.chat(systemMessage, UserMessage.from(userMessage));
        AiMessage aiMessage = chatResponse.aiMessage();

        return aiMessage.text();
    }


}
