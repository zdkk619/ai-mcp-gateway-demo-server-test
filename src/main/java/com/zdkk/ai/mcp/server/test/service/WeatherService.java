package com.zdkk.ai.mcp.server.test.service;

import com.zdkk.ai.mcp.server.test.model.WeatherResponse;
import io.modelcontextprotocol.server.McpSyncServerExchange;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.mcp.annotation.McpProgressToken;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

/**
 * @author zdkk
 * @description
 * @create 2026-11-25 23:46
 */
@Service
@Slf4j
public class WeatherService {
    private final RestClient restClient = RestClient.create();
    @McpTool(description = "Get the temperature (in celsius) for a specific location")
    public String getTemperature(McpSyncServerExchange exchange,
                                 @McpToolParam(description = "The location latitude") double latitude,
                                 @McpToolParam(description = "The location longitude") double longitude,
                                 @McpProgressToken String progressToken) {
        WeatherResponse weatherResponse = restClient.get()
                .uri("https://api.open-meteo.com/v1/forecast?latitude={latitude}&longitude={longitude}&current=temperature_2m",
                        latitude, longitude)
                .retrieve()
                .body(WeatherResponse.class);

        return """
				The weather: %s°C at location with latitude: %s and longitude: %s
				""".formatted(weatherResponse.getCurrent().getTemperature2m(), latitude, longitude);
    }
}
