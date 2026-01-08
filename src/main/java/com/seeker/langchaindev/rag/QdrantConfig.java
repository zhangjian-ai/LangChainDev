package com.seeker.langchaindev.rag;

import dev.langchain4j.store.embedding.qdrant.QdrantEmbeddingStore;
import io.qdrant.client.QdrantClient;
import io.qdrant.client.QdrantGrpcClient;
import io.qdrant.client.grpc.Collections;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.ExecutionException;

@Data
@Configuration
@ConfigurationProperties("langchain4j.qdrant")
@EnableConfigurationProperties(QdrantConfig.class)
public class QdrantConfig {

    private String host;
    private Integer port;
    private String collectionName;
    private Integer dimension;


    @Bean
    public QdrantClient qdrantClient() throws ExecutionException, InterruptedException {
        QdrantGrpcClient.Builder builder = QdrantGrpcClient.newBuilder(host, port, false);
        QdrantClient qdrantClient = new QdrantClient(builder.build());

        if (!qdrantClient.collectionExistsAsync(collectionName).get()) {
            Collections.VectorParams params = Collections.VectorParams.newBuilder()
                    .setSize(dimension)  // 向量维度
                    .setDistance(Collections.Distance.Cosine)  // 向量相似度计算的方向
                    .setOnDisk(false)  // 数据存到磁盘上而非内存，数据量大时用于节省内存空间
//                    .setHnswConfig()  // HNSW 索引参数（影响搜索速度/精度）
//                    .setQuantizationConfig()  // 向量量化压缩（节省内存，略降精度）
                    .build();
            // 等待集合创建完成
            qdrantClient.createCollectionAsync(collectionName, params).get();
        }

        return qdrantClient;
    }

    @Bean
    public QdrantEmbeddingStore qdrantEmbeddingStore(QdrantClient qdrantClient) {
        // 通过传入qdrantClient，来确保集合已创建，控制Bean的加载顺序
        return QdrantEmbeddingStore.builder()
                .host(host)
                .port(port)
                .collectionName(collectionName)
                .build();
    }

}
