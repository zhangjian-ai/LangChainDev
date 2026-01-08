package com.seeker.langchaindev.rag;

import lombok.Data;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;


@Data
@Configuration
@ConfigurationProperties("langchain4j.common")
@EnableConfigurationProperties(CommonConfig.class)
public class CommonConfig {
    private int dimension;
    private String modelName;
    private int searchMaxResults;
    private double recallThreshold;
}
