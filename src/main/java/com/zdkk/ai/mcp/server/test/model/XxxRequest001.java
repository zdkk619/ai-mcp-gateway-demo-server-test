package com.zdkk.ai.mcp.server.test.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import lombok.Data;

/**
 * @author zdkk
 * @description
 * @create 2026-11-25 20:57
 */
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class XxxRequest001 {
    @JsonProperty(required = true, value = "city")
    @JsonPropertyDescription("城市名称,如果是中文汉字请先转换为拼音，例如北京请填写beijing")
    private String city;

    @JsonProperty(required = true, value = "company")
    @JsonPropertyDescription("公司名称,如果是中文汉字请先转换为拼音,例如阿里请填写alibaba")
    private String company;

    @Data
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class Company {
        @JsonProperty(required = true, value = "name")
        @JsonPropertyDescription("公司名称")
        private String name;

        @JsonProperty(required = true, value = "type")
        @JsonPropertyDescription("公司类型")
        private String type;
    }
}
