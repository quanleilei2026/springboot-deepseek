# SpringBoot DeepSeek AI 集成项目

一个基于Spring Boot和DeepSeek AI的完整对话系统集成项目。

## 📋 项目信息

- **项目名称**: springboot-deepseek
- **作者**: quanleilei
- **创建日期**: 2025-03-22
- **开发环境**: JDK 1.8
- **构建工具**: Maven
- **Group ID**: com.qll
- **仓库**: https://github.com/quanleilei2026/springboot-deepseek.git

## ✨ 功能特性

- 🤖 **实时AI对话** - 与DeepSeek AI进行实时对话交互
- 🌊 **流式响应** - 支持流式AI回复
- 🔌 **WebSocket支持** - 实时双向通信
- 📜 **对话历史** - 自动保存对话历史
- 📱 **响应式设计** - 美观的聊天界面，支持移动端
- ☕ **Java 8兼容** - 完全兼容JDK 1.8

## 🚀 快速开始

### 1. 获取API密钥

访问 [DeepSeek开放平台](https://platform.deepseek.com/) 注册并获取API密钥。

### 2. 配置项目

**推荐方式：使用环境变量**

```bash
# Windows
set DEEPSEEK_API_KEY=your-deepseek-api-key-here

# Linux/macOS
export DEEPSEEK_API_KEY=your-deepseek-api-key-here
```

**或者修改配置文件：**

编辑 `src/main/resources/application.yml`：

```yaml
deepseek:
  api:
    api-key: your-deepseek-api-key-here  # 替换为你的API密钥
```

详细配置说明请查看：[CONFIG_GUIDE.md](CONFIG_GUIDE.md)

### 3. 运行项目

```bash
# 使用Maven
mvn spring-boot:run

# 或使用批处理脚本（Windows）
run.bat
```

### 4. 访问应用

打开浏览器访问：`http://localhost:8080`

## 🛠️ 技术栈

- **Spring Boot 2.7.18** - 核心框架
- **OkHttp 4.10.0** - HTTP客户端
- **Gson** - JSON处理
- **WebSocket** - 实时通信
- **Thymeleaf** - 模板引擎
- **DeepSeek API** - AI对话服务

## 📁 项目结构

```
springboot-deepseek/
├── src/main/
│   ├── java/com/qll/deepseek/
│   │   ├── DeepSeekApplication.java          # 主启动类
│   │   ├── config/
│   │   │   ├── DeepSeekProperties.java       # DeepSeek配置属性类（新增）
│   │   │   ├── WebSocketConfig.java          # WebSocket配置
│   │   │   └── ChatWebSocketHandler.java     # WebSocket处理器
│   │   ├── controller/
│   │   │   ├── ChatController.java           # 聊天控制器
│   │   │   └── HomeController.java          # 首页控制器
│   │   ├── service/
│   │   │   └── DeepSeekService.java          # DeepSeek服务（使用集中配置）
│   │   └── model/
│   │       ├── ChatRequest.java              # 请求模型
│   │       └── ChatResponse.java             # 响应模型
│   └── resources/
│       ├── application.yml                    # 应用配置（使用集中配置结构）
│       ├── application-example.yml          # 配置示例
│       └── templates/
│           └── chat.html                     # 聊天界面
├── pom.xml                                   # Maven配置
├── README.md                                 # 项目说明
├── 使用指南.md                               # 详细使用指南
├── CONFIG_GUIDE.md                           # 配置指南（新增）
├── run.bat                                   # 启动脚本
├── test.bat                                  # 测试脚本
└── .gitignore                                # Git忽略配置（保护敏感信息）
```

## 🌐 API接口

| 接口 | 方法 | 描述 |
|------|------|------|
| `/chat` | GET | 聊天页面 |
| `/chat/api` | POST | 发送聊天消息 |
| `/chat/stream` | POST | 流式聊天 |
| `/chat/history` | GET | 获取对话历史 |
| `/chat/clear` | POST | 清空对话历史 |
| `/ws/chat` | WebSocket | WebSocket端点 |

## 📖 使用示例

### 发送聊天消息

```bash
curl -X POST http://localhost:8080/chat/api \
  -H "Content-Type: application/json" \
  -d '{"message": "你好，请介绍一下你自己"}'
```

### 响应示例

```json
{
  "success": true,
  "message": "你好！我是DeepSeek AI助手..."
}
```

## ⚙️ 配置说明

### 环境变量配置（推荐）

```bash
# 设置 API 密钥环境变量
export DEEPSEEK_API_KEY=your-deepseek-api-key-here
```

### 配置文件说明

所有 DeepSeek 相关配置现在集中在 `deepseek` 命名空间下：

```yaml
deepseek:
  api:
    api-key: ${DEEPSEEK_API_KEY:your-api-key}  # 推荐使用环境变量
    base-url: https://api.deepseek.com
    connect-timeout: 30
    read-timeout: 60
    write-timeout: 30
  chat:
    model: deepseek-chat    # 或 deepseek-coder
    temperature: 0.7         # 0.0-2.0
    context-rounds: 5       # 对话上下文轮数

server:
  port: 8080
```

**详细配置说明**：请查看 [CONFIG_GUIDE.md](CONFIG_GUIDE.md) 获取完整的配置指南。

## 🤖 DeepSeek模型

- **deepseek-chat** - 通用对话模型
- **deepseek-coder** - 代码生成模型

## 🔧 开发指南

### 编译项目

```bash
mvn clean install
```

### 运行测试

```bash
mvn test
```

### 打包部署

```bash
mvn clean package
java -jar target/springboot-deepseek-1.0.0.jar
```

## ❓ 常见问题

### Q: 如何修改端口？

A: 在 `application.yml` 中修改 `server.port` 配置。

### Q: API调用失败怎么办？

A: 检查API密钥是否正确，网络连接是否正常。

### Q: 如何使用环境变量配置？

A: 设置环境变量 `DEEPSEEK_API_KEY`。

## 📚 详细文档

查看 [使用指南.md](使用指南.md) 获取完整的使用说明和开发指南。

## 🔒 安全建议

1. 不要将API密钥提交到代码仓库
2. 使用环境变量存储敏感信息
3. 定期更换API密钥

## 📞 联系方式

- **作者**: quanleilei
- **GitHub**: https://github.com/quanleilei2026/springboot-deepseek

## 📄 许可证

本项目仅供学习和参考使用。

---

**注意**: 请妥善保管你的API密钥，不要将其提交到公开的代码仓库中。
