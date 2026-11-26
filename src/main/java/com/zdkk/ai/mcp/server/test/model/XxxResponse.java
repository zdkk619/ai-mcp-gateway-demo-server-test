package com.zdkk.ai.mcp.server.test.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import lombok.Data;

/**
 * @author zdkk
 * @description
 * @create 2026-11-25 21:02
 */
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class XxxResponse {
    @JsonProperty(required = true, value = "salary")
    @JsonPropertyDescription("薪水")
    private String salary;

    @JsonProperty(required = true, value = "dayManHour")
    @JsonPropertyDescription("工时")
    private String dayManHour;
}
