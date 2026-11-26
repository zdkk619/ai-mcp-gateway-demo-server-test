package com.zdkk.ai.mcp.server.test.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.Getter;

import java.time.LocalDateTime;

/**
 * @author zdkk
 * @description
 * @create 2026-11-25 23:47
 */
@Data
@Getter
public class WeatherResponse {
    @JsonProperty("current")
    private Current current;

    @Data
    @Getter
    public static class Current {
        private LocalDateTime time;
        private int interval;
        @JsonProperty("temperature_2m")
        private double temperature2m;
    }
}
