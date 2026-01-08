package com.seeker.langchaindev.rag;

import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.store.embedding.EmbeddingSearchResult;
import dev.langchain4j.store.embedding.IngestionResult;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;

@SpringBootTest
class RagUtilTest {

    @Resource
    private RagUtil ragUtil;

    @Test
    public void testEmbed(){
        Embedding result = ragUtil.embed("我好想你");
        System.out.println(Arrays.toString(result.vector()));
        System.out.println(result.dimension());
    }


    @Test
    public void testStore(){
        String addId = ragUtil.store("曹雪芹编写了中国四大名著之一的红楼梦");
        System.out.println(addId);
    }

    @Test
    public void testSearch(){
        EmbeddingSearchResult<TextSegment> searchResult = ragUtil.search("RNN 循环神经网络");
        System.out.println(searchResult.matches());
    }

    @Test
    public void testDocStore(){
        String filePath = "src/main/resources/static/尚硅谷大模型技术之NLP1.0.3.docx";

        IngestionResult ingestionResult = ragUtil.docStore(filePath);
        System.out.println(ingestionResult.tokenUsage());
    }
}