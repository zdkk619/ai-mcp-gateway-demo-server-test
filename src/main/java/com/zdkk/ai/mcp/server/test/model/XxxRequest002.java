package com.zdkk.ai.mcp.server.test.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import lombok.Data;

/**
 * @author zdkk
 * @description
 * @create 2026-11-25 21:01
 */
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class XxxRequest002 {
    @JsonProperty(required = true, value = "employeeName")
    @JsonPropertyDescription("员工名称")
    private String employeeName;
}
