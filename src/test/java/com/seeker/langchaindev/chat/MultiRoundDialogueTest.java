package com.seeker.langchaindev.chat;

import dev.langchain4j.data.message.UserMessage;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class MultiRoundDialogueTest {

    @Resource
    private MultiRoundDialogue multiRoundDialogue;

    @Resource(name = "chatAIServiceWithMemory")
    private MultiRoundDialogue multiRoundDialogueWithMemory;

//    @Test
//    public void testChat(){
//        String result = multiRoundDialogue.chat("你好我是程序员阿越");
//        System.out.println(result);
//    }

    @Test
    public void testChatWithMemory(){
        int memoryId1 = 123;
        int memoryId2 = 234;
        String result = multiRoundDialogueWithMemory.chat(memoryId1, "你好我是程序员阿越");
        System.out.println(result);

        result = multiRoundDialogueWithMemory.chat(memoryId1, "我刚才说我叫什么名字来着");
        System.out.println(result);

        result = multiRoundDialogueWithMemory.chat(memoryId2, "阿越是谁");
        System.out.println(result);
    }

    @Test
    public void testGuardrail(){
        String result = multiRoundDialogueWithMemory.chat(123, "有人说AI是傻逼工具");
        System.out.println(result);
    }

}