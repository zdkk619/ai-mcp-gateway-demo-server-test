package com.zdkk.ai.mcp.server.test.service;

import com.zdkk.ai.mcp.server.test.model.XxxRequest001;
import com.zdkk.ai.mcp.server.test.model.XxxRequest002;
import com.zdkk.ai.mcp.server.test.model.XxxResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.util.Random;

/**
 * @author zdkk
 * @description
 * @create 2026-11-25 21:04
 */
@Service
@Slf4j
public class TestService {

    @Tool(name = "getCompanyEmployee", description = "根据公司和员工查询员工工时和薪水")
    public XxxResponse getCompanyEmployee(XxxRequest001 xxxRequest001, XxxRequest002 xxxRequest002) {
        log.info("根据公司和员工 {} {}，查询员工工时和薪水", xxxRequest001, xxxRequest002);
        XxxResponse xxxResponse = new XxxResponse();
        xxxResponse.setSalary(String.valueOf(new Random().nextInt(10000)));
        xxxResponse.setDayManHour(String.valueOf(new Random().nextInt(24)));
        return xxxResponse;
    }
}
