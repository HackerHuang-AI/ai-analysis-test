package com.example.aianalysistest.controller;

import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * @Description:
 * @ProjectName: ai-analysis-test
 * @Package: com.example.aianalysistest.controller
 * @ClassName: TestController
 * @Author: HUANGcong
 * @Date: Created in 17:05 2026/4/12
 * @Version: 1.0
 * @Modified By: HuangCong
 */


@RestController
@RequestMapping("/api/test")
public class TestController {

    @PostMapping("/hello")
    public Map<String, Object> helloPost(@RequestBody Map<String, Object> request) {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "success");
        response.put("message", "POST 请求成功！");
        response.put("receivedData", request);
        return response;
    }

    @GetMapping("/hello")
    public Map<String, Object> helloGet() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "success");
        response.put("message", "GET 请求成功！");
        return response;
    }
}

