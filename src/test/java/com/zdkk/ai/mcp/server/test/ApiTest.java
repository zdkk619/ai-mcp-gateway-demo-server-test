package com.zdkk.ai.mcp.server.test;

import io.modelcontextprotocol.client.McpClient;
import io.modelcontextprotocol.client.McpSyncClient;
import io.modelcontextprotocol.client.transport.HttpClientStreamableHttpTransport;
import io.modelcontextprotocol.spec.McpSchema;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Map;

/**
 * @author zdkk
 * @description
 * @create 2026-11-25 20:25
 */
@SpringBootTest
public class ApiTest {

    @Test
    public void testApi() {

        McpSyncClient client = McpClient.sync(
                        HttpClientStreamableHttpTransport
                                .builder("http://localhost:8080").build())
                .build();

        client.initialize();

        McpSchema.CallToolResult weather = client.callTool(
                McpSchema.CallToolRequest.builder("getTemperature")
                        .arguments(Map.of("latitude", 47.6062, "longitude", -122.3321))
                        .build()
        );
        System.out.println(weather);
    }


}
