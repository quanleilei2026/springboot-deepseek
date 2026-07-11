package com.qll.deepseek;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * SpringBoot DeepSeek集成应用主启动类
 *
 * @author quanleilei
 * @date 2025-03-22
 */
@SpringBootApplication
public class DeepSeekApplication {

    public static void main(String[] args) {
        SpringApplication.run(DeepSeekApplication.class, args);
        System.out.println("==========================================");
        System.out.println("SpringBoot DeepSeek应用启动成功！");
        System.out.println("访问地址: http://localhost:8080");
        System.out.println("聊天界面: http://localhost:8080");
        System.out.println("==========================================");
    }
}
