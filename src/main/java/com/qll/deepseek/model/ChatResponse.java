package com.qll.deepseek.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 聊天响应模型
 *
 * @author quanleilei
 * @date 2025-03-22
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChatResponse {
    /**
     * 是否成功
     */
    private boolean success;

    /**
     * AI回复消息
     */
    private String message;

    /**
     * 错误信息（如果有）
     */
    private String error;

    /**
     * 时间戳
     */
    private long timestamp;
}
