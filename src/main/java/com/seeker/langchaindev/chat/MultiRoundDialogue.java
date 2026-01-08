package com.seeker.langchaindev.chat;

import com.seeker.langchaindev.guardrail.SafeInput;
import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.guardrail.InputGuardrails;
import reactor.core.publisher.Flux;

/**
 * 需引入依赖
 *         <dependency>
 *             <groupId>dev.langchain4j</groupId>
 *             <artifactId>langchain4j</artifactId>
 *             <version>1.1.0</version>
 *         </dependency>
 */

@InputGuardrails({SafeInput.class})  // 使用护轨，接收一个数组，便于多个护轨的校验
public interface MultiRoundDialogue {

    // 系统提示词可以直接给文本串，更优雅的方式是像下面这样提供提示此文件
//    @SystemMessage(fromResource = "prompts/codeAssistSysPrompt.txt")
//    String chat(UserMessage userMessage);

    // 携带记忆组件的对话方法，并通过memoryId隔离不同的会话记录
    @SystemMessage(fromResource = "prompts/codeAssistSysPrompt.txt")
    String chat(@MemoryId int memoryId, @UserMessage String userMessage);

    // 流式输出对话接口
    @SystemMessage(fromResource = "prompts/codeAssistSysPrompt.txt")
    Flux<String> stream(@MemoryId int memoryId, @UserMessage String userMessage);

}
