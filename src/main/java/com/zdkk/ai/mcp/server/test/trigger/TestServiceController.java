package com.zdkk.ai.mcp.server.test.trigger;

import com.zdkk.ai.mcp.server.test.model.WeatherResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

/**
 * @author zdkk
 * @description
 * @create 2026-12-02 21:10
 */
@RestController("/api/v1/mcp/")
@CrossOrigin(origins = "*")
@Slf4j
@ResponseBody
public class TestServiceController {
    private final RestClient restClient = RestClient.create();
    @PostMapping("getTemperature")
    public String getTemperature(@RequestBody double latitude,
                                 @RequestBody double longitude) {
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
