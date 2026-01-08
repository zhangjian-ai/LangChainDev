package com.seeker.langchaindev.controller;

import com.seeker.langchaindev.chat.MultiRoundDialogue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/chat")
public class StreamController {

    @Autowired
    private MultiRoundDialogue multiRoundDialogue;

    @GetMapping("/stream")
    public Flux<ServerSentEvent<String>> stream(int memoryId, String query){
        return multiRoundDialogue.stream(memoryId, query)
                // 把String转成sse事件
                .map(chunk -> ServerSentEvent.<String>builder().data(chunk).build());
    }
}
