package com.qll.deepseek.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * DeepSeek API配置属性类
 * 集中管理所有DeepSeek相关的配置
 *
 * @author quanleilei
 * @date 2025-03-22
 */
@Data
@Configuration
@ConfigurationProperties(prefix = "deepseek")
public class DeepSeekProperties {

    /**
     * API配置
     */
    private Api api = new Api();

    /**
     * 聊天配置
     */
    private Chat chat = new Chat();

    /**
     * API配置类
     */
    @Data
    public static class Api {
        /**
         * DeepSeek API密钥（必需）
         * 推荐通过环境变量设置：DEEPSEEK_API_KEY
         */
        private String apiKey;

        /**
         * API基础URL（可选）
         * 默认：https://api.deepseek.com
         */
        private String baseUrl = "https://api.deepseek.com";

        /**
         * 连接超时时间（秒）
         * 默认：30
         */
        private Integer connectTimeout = 30;

        /**
         * 读取超时时间（秒）
         * 默认：60
         */
        private Integer readTimeout = 60;

        /**
         * 写入超时时间（秒）
         * 默认：30
         */
        private Integer writeTimeout = 30;
    }

    /**
     * 聊天配置类
     */
    @Data
    public static class Chat {
        /**
         * 使用的模型
         * 默认：deepseek-chat
         * 可选：deepseek-coder
         */
        private String model = "deepseek-chat";

        /**
         * 温度参数（0.0-2.0）
         * 默认：0.7
         */
        private Double temperature = 0.7;

        /**
         * 最大token数（可选）
         */
        private Integer maxTokens;

        /**
         * 对话上下文轮数
         * 默认：5轮
         */
        private Integer contextRounds = 5;
    }
}
