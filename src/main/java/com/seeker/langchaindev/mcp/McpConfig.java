package com.seeker.langchaindev.mcp;

import dev.langchain4j.mcp.McpToolProvider;
import dev.langchain4j.mcp.client.DefaultMcpClient;
import dev.langchain4j.mcp.client.transport.http.HttpMcpTransport;
import dev.langchain4j.mcp.client.transport.stdio.StdioMcpTransport;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Data
@Configuration
@ConfigurationProperties("langchain4j.mcp")
@EnableConfigurationProperties(McpConfig.class)
public class McpConfig {

    private String zpApiKey;
    private String zpSearchUrl;

    @Bean
    public McpToolProvider mcpToolProvider() {
        // mcp 数据传输及客户端
        // 这个客户端是直接调用已有的 mcp服务，所以只需要通过http调用即可
        HttpMcpTransport mcpTransport = new HttpMcpTransport.Builder()
                .sseUrl(zpSearchUrl + zpApiKey)
                .logRequests(true)
                .logResponses(true)
                .build();
        DefaultMcpClient zpSearch = new DefaultMcpClient.Builder()
                .key("mcp")
                .transport(mcpTransport)
                .build();

        // 如果mcp没提供在线服务，那么就需要在本地启动mcp的服务，下面的代码作为示例
        // 下面是https://mcp.so/上的Howtocook Mcp
        // 下面mcp服务要成功运行，需要先安装npx工具
//        StdioMcpTransport stdioMcpTransport = new StdioMcpTransport.Builder()
//                .command(List.of("npx", "-y", "howtocook-mcp"))
//                .build();

        // 这里可以添加多个 mcp 客户端来实现多个 mcp 服务的调用
        return McpToolProvider.builder()
                .mcpClients(zpSearch)
                .build();
    }
}
