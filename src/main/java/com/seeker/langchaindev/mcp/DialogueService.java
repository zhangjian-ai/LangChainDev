package com.seeker.langchaindev.mcp;

import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;

import java.util.List;

public interface DialogueService {

    @SystemMessage("您是一位资料整理小助手，擅长从网络上收集信息并给到用户")
    List<String> chat(@dev.langchain4j.service.UserMessage UserMessage userMessage, @MemoryId int memoryId);
}
