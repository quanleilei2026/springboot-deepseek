package com.qll.deepseek.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 聊天请求模型
 *
 * @author quanleilei
 * @date 2025-03-22
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChatRequest {
    /**
     * 用户消息内容
     */
    private String message;

    /**
     * 会话ID（可选，用于多会话管理）
     */
    private String sessionId;
}
