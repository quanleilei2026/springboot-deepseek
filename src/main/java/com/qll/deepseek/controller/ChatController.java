package com.qll.deepseek.controller;

import com.qll.deepseek.model.ChatRequest;
import com.qll.deepseek.model.ChatResponse;
import com.qll.deepseek.service.DeepSeekService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 聊天控制器
 * 处理聊天相关的HTTP请求
 *
 * @author quanleilei
 * @date 2025-03-22
 */
@Slf4j
@Controller
@RequestMapping("/chat")
public class ChatController {

    private final DeepSeekService deepSeekService;

    public ChatController(DeepSeekService deepSeekService) {
        this.deepSeekService = deepSeekService;
    }

    /**
     * 显示聊天页面
     */
    @GetMapping
    public String chatPage(Model model) {
        model.addAttribute("chatRequest", new ChatRequest());
        return "chat";
    }

    /**
     * 处理聊天消息（API接口）
     */
    @PostMapping("/api")
    @ResponseBody
    public ChatResponse chat(@RequestBody ChatRequest request) {
        log.info("收到聊天请求: {}", request.getMessage());

        try {
            String response = deepSeekService.chat(request.getMessage());
            return ChatResponse.builder()
                    .success(true)
                    .message(response)
                    .build();
        } catch (Exception e) {
            log.error("处理聊天请求失败", e);
            return ChatResponse.builder()
                    .success(false)
                    .message("处理请求时出现错误: " + e.getMessage())
                    .build();
        }
    }

    /**
     * 获取对话历史
     */
    @GetMapping("/history")
    @ResponseBody
    public List<String> getHistory() {
        return deepSeekService.getConversationHistory();
    }

    /**
     * 清空对话历史
     */
    @PostMapping("/clear")
    @ResponseBody
    public ChatResponse clearHistory() {
        deepSeekService.clearHistory();
        return ChatResponse.builder()
                .success(true)
                .message("对话历史已清空")
                .build();
    }

    /**
     * 流式聊天接口
     */
    @PostMapping("/stream")
    @ResponseBody
    public ChatResponse streamChat(@RequestBody ChatRequest request) {
        log.info("收到流式聊天请求: {}", request.getMessage());

        try {
            String response = deepSeekService.streamChat(request.getMessage());
            return ChatResponse.builder()
                    .success(true)
                    .message(response)
                    .build();
        } catch (Exception e) {
            log.error("处理流式聊天请求失败", e);
            return ChatResponse.builder()
                    .success(false)
                    .message("处理请求时出现错误: " + e.getMessage())
                    .build();
        }
    }
}
