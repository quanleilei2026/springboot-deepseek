package com.qll.deepseek.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * 首页控制器
 *
 * @author quanleilei
 * @date 2025-03-22
 */
@Controller
public class HomeController {

    /**
     * 首页 - 重定向到聊天页面
     */
    @GetMapping("/")
    public String home() {
        return "redirect:/chat";
    }

    /**
     * 健康检查接口
     */
    @GetMapping("/health")
    public String health() {
        return "redirect:/chat";
    }
}
