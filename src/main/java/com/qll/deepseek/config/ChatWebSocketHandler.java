package com.qll.deepseek.config;

import com.qll.deepseek.service.DeepSeekService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;

/**
 * WebSocket聊天处理器
 * 处理实时聊天消息
 *
 * @author quanleilei
 * @date 2025-03-22
 */
@Slf4j
@Component
public class ChatWebSocketHandler extends TextWebSocketHandler {

    private final DeepSeekService deepSeekService;
    private final ConcurrentHashMap<String, WebSocketSession> sessions = new ConcurrentHashMap<>();

    public ChatWebSocketHandler(DeepSeekService deepSeekService) {
        this.deepSeekService = deepSeekService;
    }

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        sessions.put(session.getId(), session);
        log.info("WebSocket连接建立: {}", session.getId());
    }

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        String userMessage = message.getPayload();
        log.info("收到WebSocket消息: {}", userMessage);

        // 发送用户消息确认
        sendMessage(session, "正在处理您的消息...");

        // 异步处理AI回复
        new Thread(() -> {
            try {
                String aiResponse = deepSeekService.chat(userMessage);
                sendMessage(session, aiResponse);
            } catch (Exception e) {
                log.error("处理消息失败", e);
                try {
                    sendMessage(session, "抱歉，处理消息时出现错误: " + e.getMessage());
                } catch (IOException ioException) {
                    log.error("发送错误消息失败", ioException);
                }
            }
        }).start();
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) throws Exception {
        sessions.remove(session.getId());
        log.info("WebSocket连接关闭: {}", session.getId());
    }

    @Override
    public void handleTransportError(WebSocketSession session, Throwable exception) throws Exception {
        log.error("WebSocket传输错误: {}", session.getId(), exception);
        sessions.remove(session.getId());
    }

    private void sendMessage(WebSocketSession session, String message) throws IOException {
        if (session != null && session.isOpen()) {
            session.sendMessage(new TextMessage(message));
        }
    }
}
