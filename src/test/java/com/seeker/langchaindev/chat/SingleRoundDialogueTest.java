package com.seeker.langchaindev.chat;

import dev.langchain4j.data.message.ImageContent;
import dev.langchain4j.data.message.TextContent;
import dev.langchain4j.data.message.UserMessage;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.ClassPathResource;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.util.Base64;


@SpringBootTest
class SingleRoundDialogueTest {

    @Resource
    private SingleRoundDialogue singleRoundDialogue;

    @Test
    void testSingleRoundChat() {
        String result  = singleRoundDialogue.singleRoundChat("你好，我是华山派掌门岳不群");
        System.out.println(result);
    }

    @Test
    void testSingleRoundChatByMessage() throws IOException {
        // 此处加载本地图片，也可以直接使用网络图片
        // resource目录下的文件可用下面的类读取
        ClassPathResource resource = new ClassPathResource("static/simplechain.png");
        byte[] imageBytes;
        try(InputStream inputStream = resource.getInputStream()){
            imageBytes = inputStream.readAllBytes();
        }

        String base64Image = Base64.getEncoder().encodeToString(imageBytes);
        String mimeType = Files.probeContentType(resource.getFile().toPath());
        if (mimeType == null){
            mimeType = "image/png";
        }

        UserMessage userMessage = UserMessage.from(
                TextContent.from("请识别图片内容"),
                ImageContent.from(base64Image, mimeType)
        );

        // 识别图片需要模型本身就支持多模态
        String result  = singleRoundDialogue.singleRoundChatByMessage(userMessage);
        System.out.println(result);
    }

    @Test
    void testChatWithSystemMessage() {
        String result  = singleRoundDialogue.chatWithSystemPrompt("有一点想他了");
        System.out.println(result);
    }

}