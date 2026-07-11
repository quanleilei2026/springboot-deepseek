package com.qll.deepseek.service;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.qll.deepseek.config.DeepSeekProperties;
import lombok.extern.slf4j.Slf4j;
import okhttp3.*;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * DeepSeek AI服务类
 * 提供与DeepSeek AI的交互功能
 *
 * @author quanleilei
 * @date 2025-03-22
 */
@Slf4j
@Service
public class DeepSeekService {

    private final DeepSeekProperties properties;
    private final OkHttpClient httpClient;
    private final Gson gson;
    private final List<String> conversationHistory = new ArrayList<>();

    public DeepSeekService(DeepSeekProperties properties) {
        this.properties = properties;
        // 配置OkHttp客户端
        this.httpClient = new OkHttpClient.Builder()
                .connectTimeout(properties.getApi().getConnectTimeout(), TimeUnit.SECONDS)
                .readTimeout(properties.getApi().getReadTimeout(), TimeUnit.SECONDS)
                .writeTimeout(properties.getApi().getWriteTimeout(), TimeUnit.SECONDS)
                .build();
        this.gson = new Gson();
    }

    /**
     * 发送消息到DeepSeek AI并获取回复
     *
     * @param userMessage 用户消息
     * @return AI回复
     */
    public String chat(String userMessage) {
        log.info("发送消息到DeepSeek: {}", userMessage);

        try {
            // 构建请求体
            JsonObject requestBody = buildRequestBody(userMessage);

            // 创建HTTP请求
            Request request = new Request.Builder()
                    .url(properties.getApi().getBaseUrl() + "/v1/chat/completions")
                    .addHeader("Authorization", "Bearer " + properties.getApi().getApiKey())
                    .addHeader("Content-Type", "application/json")
                    .post(RequestBody.create(requestBody.toString(), MediaType.parse("application/json")))
                    .build();

            // 发送请求
            try (Response response = httpClient.newCall(request).execute()) {
                if (!response.isSuccessful()) {
                    throw new IOException("Unexpected code " + response);
                }

                // 解析响应
                String responseBody = response.body().string();
                JsonObject jsonResponse = gson.fromJson(responseBody, JsonObject.class);

                // 提取AI回复
                String aiResponse = extractMessageFromResponse(jsonResponse);

                // 保存对话历史
                conversationHistory.add("User: " + userMessage);
                conversationHistory.add("AI: " + aiResponse);

                log.info("DeepSeek回复: {}", aiResponse);
                return aiResponse;
            }

        } catch (Exception e) {
            log.error("调用DeepSeek API失败", e);
            return "抱歉，调用AI服务时出现错误: " + e.getMessage();
        }
    }

    /**
     * 构建请求体
     */
    private JsonObject buildRequestBody(String userMessage) {
        JsonObject requestBody = new JsonObject();

        // 添加消息数组
        JsonArray messages = new JsonArray();

        // 如果有对话历史，添加上下文
        int contextSize = Math.min(properties.getChat().getContextRounds(), conversationHistory.size() / 2);
        for (int i = conversationHistory.size() - contextSize * 2; i < conversationHistory.size(); i++) {
            if (i >= 0) {
                String entry = conversationHistory.get(i);
                JsonObject message = new JsonObject();

                if (entry.startsWith("User: ")) {
                    message.addProperty("role", "user");
                    message.addProperty("content", entry.substring(6));
                } else if (entry.startsWith("AI: ")) {
                    message.addProperty("role", "assistant");
                    message.addProperty("content", entry.substring(4));
                }

                messages.add(message);
            }
        }

        // 添加当前用户消息
        JsonObject userMessageObj = new JsonObject();
        userMessageObj.addProperty("role", "user");
        userMessageObj.addProperty("content", userMessage);
        messages.add(userMessageObj);

        requestBody.add("messages", messages);
        requestBody.addProperty("model", properties.getChat().getModel());
        requestBody.addProperty("temperature", properties.getChat().getTemperature());

        return requestBody;
    }

    /**
     * 从响应中提取消息内容
     */
    private String extractMessageFromResponse(JsonObject response) {
        try {
            return response.getAsJsonArray("choices")
                    .get(0).getAsJsonObject()
                    .getAsJsonObject("message")
                    .get("content").getAsString();
        } catch (Exception e) {
            log.error("解析响应失败", e);
            return "抱歉，解析AI回复时出现错误。";
        }
    }

    /**
     * 获取对话历史记录
     *
     * @return 对话历史
     */
    public List<String> getConversationHistory() {
        return new ArrayList<>(conversationHistory);
    }

    /**
     * 清空对话历史
     */
    public void clearHistory() {
        conversationHistory.clear();
        log.info("对话历史已清空");
    }

    /**
     * 流式聊天（简化版本，暂不支持）
     *
     * @param userMessage 用户消息
     * @return AI回复
     */
    public String streamChat(String userMessage) {
        log.info("发送流式消息到DeepSeek: {}", userMessage);

        // 简化版本：直接调用普通聊天
        // 完整的流式支持需要处理Server-Sent Events
        return chat(userMessage);
    }

    /**
     * 检查API连接状态
     *
     * @return 连接是否正常
     */
    public boolean checkConnection() {
        try {
            // 发送一个简单的测试请求
            Request request = new Request.Builder()
                    .url(properties.getApi().getBaseUrl() + "/v1/models")
                    .addHeader("Authorization", "Bearer " + properties.getApi().getApiKey())
                    .get()
                    .build();

            try (Response response = httpClient.newCall(request).execute()) {
                return response.isSuccessful();
            }
        } catch (Exception e) {
            log.error("检查连接失败", e);
            return false;
        }
    }
}
