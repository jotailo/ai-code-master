package com.liuxuanhui.aicodemaster.controller;

import com.liuxuanhui.aicodemaster.common.BaseResponse;
import com.liuxuanhui.aicodemaster.common.ResultUtils;
import org.apache.catalina.util.RequestUtil;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Author:Liu Xuanhui
 * @Description: 测试类
 * @DateTime: 2026/4/9 16:43
 * @Component:
 */

@RestController
@RequestMapping("/health")
public class HealthController {

    @GetMapping("/")
    public BaseResponse<String> healthCheck(){
        return ResultUtils.success("ok");
    }
}
