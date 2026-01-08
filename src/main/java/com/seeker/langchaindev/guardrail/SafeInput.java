package com.seeker.langchaindev.guardrail;

import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.guardrail.InputGuardrail;
import dev.langchain4j.guardrail.InputGuardrailResult;

import java.util.Set;

/**
 * 护轨
 * 类似于拦截器，下面实现的是一个简单的输入护轨，也有输出护轨
 */
public class SafeInput implements InputGuardrail {

    @Override
    public InputGuardrailResult validate(UserMessage userMessage) {
        // 敏感词
        Set<String> sensitiveWords = Set.of("你妈", "傻逼");

        String text = userMessage.singleText();

        for (String word : sensitiveWords){
            if (text.contains(word)){
                // 该方法将终止后续流程，不再调用大模型
                return fatal("Sensitive word detected: " + word);
            }
        }

        // 验证通过，返回成功结果
        return success();
    }
}
