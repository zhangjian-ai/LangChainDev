package com.seeker.langchaindev.rag;

import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.DocumentParser;
import dev.langchain4j.data.document.DocumentSplitter;
import dev.langchain4j.data.document.Metadata;
import dev.langchain4j.data.document.loader.FileSystemDocumentLoader;
import dev.langchain4j.data.document.parser.TextDocumentParser;
import dev.langchain4j.data.document.parser.apache.tika.ApacheTikaDocumentParser;
import dev.langchain4j.data.document.splitter.DocumentSplitters;

import dev.langchain4j.store.embedding.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.output.Response;
import dev.langchain4j.store.embedding.qdrant.QdrantEmbeddingStore;
import io.qdrant.client.QdrantClient;
import jakarta.annotation.Resource;
import lombok.Data;
import org.springframework.stereotype.Component;


@Data
@Component
public class RagUtil {

    @Resource
    private CommonConfig commonConfig;

    @Resource
    private EmbeddingModel embeddingModel;

    @Resource
    private QdrantClient qdrantClient;

    @Resource
    private QdrantEmbeddingStore qdrantEmbeddingStore;


    public Embedding embed(String text) {
        Response<Embedding> embeddingResponse = embeddingModel.embed(text);
        return embeddingResponse.content();
    }

    public String store(String text) {
        return qdrantEmbeddingStore.add(embed(text), TextSegment.from(text));
    }

    public EmbeddingSearchResult<TextSegment> search(String text) {
        return qdrantEmbeddingStore.search(EmbeddingSearchRequest.builder()
                .queryEmbedding(embed(text))
                .maxResults(commonConfig.getSearchMaxResults())
                .minScore(commonConfig.getRecallThreshold())
                .build());
    }

    public IngestionResult docStore(String file) {
        // 文档加载
        Document document = FileSystemDocumentLoader.loadDocument(file);
        return storeFile(embeddingModel, qdrantEmbeddingStore, document, null);
    }


    public IngestionResult docStore(MultipartFile file) throws IOException {
        String fileName = file.getOriginalFilename();

        // 文档解析器
        DocumentParser documentParser;
        String lowerName = fileName.toLowerCase();
        if (lowerName.endsWith(".txt") || lowerName.endsWith(".md")) {
            documentParser =  new TextDocumentParser();
        }else {
            // PDF, Word, Excel, PPT 等复杂格式使用 Apache Tika
            documentParser =  new ApacheTikaDocumentParser();
        }

        // 从流中解析文档
        Document document = documentParser.parse(file.getInputStream());

        // 添加文件名到元数据
        Metadata metadata = document.metadata();
        metadata.put("file_name", fileName);
        document = Document.from(document.text(), metadata);

        return storeFile(embeddingModel, qdrantEmbeddingStore, document, null);
    }

    private IngestionResult storeFile(EmbeddingModel embeddingModel, EmbeddingStore<TextSegment> embeddingStore,
                                      Document document, DocumentSplitter splitter){

        if (splitter == null){
            splitter = DocumentSplitters.recursive(500, 50);
        }

        // 将文档切割分段，并转换成向量进行存储
        EmbeddingStoreIngestor storeIngestor = EmbeddingStoreIngestor.builder()
                .documentSplitter(splitter)
                // 把文档名称拼到每一个文本分段上面
                .textSegmentTransformer(textSegment -> TextSegment.from(
                        textSegment.metadata().getString("file_name") + "\n" + textSegment.text(),
                        textSegment.metadata()))
                .embeddingModel(embeddingModel)
                .embeddingStore(embeddingStore)
                .build();

        return storeIngestor.ingest(document);
    }

}
