package com.seeker.langchaindev.mcp;

import dev.langchain4j.data.message.UserMessage;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;
import java.util.List;

@SpringBootTest
class DialogueServiceTest {

    @Autowired
    private DialogueService dialogueService;

    @Test
    public void testChat(){
        List<String> result = dialogueService.chat(UserMessage.from("请帮我收集一下近期国际战争要闻，收集三条即可"), 123);
        System.out.println(Arrays.toString(result.toArray()));
    }
}