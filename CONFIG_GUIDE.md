# DeepSeek API 配置指南

## 📋 概述

本项目采用集中化配置管理，所有 DeepSeek API 相关的配置都统一在 `application.yml` 中管理，便于维护和替换。

## 🔑 配置说明

### 环境变量配置（推荐）

为了安全起见，**强烈推荐**使用环境变量来设置 API 密钥：

#### Windows 系统
```cmd
# 临时设置（当前会话有效）
set DEEPSEEK_API_KEY=your-api-key-here

# 永久设置（需要管理员权限）
setx DEEPSEEK_API_KEY "your-api-key-here"
```

#### Linux/macOS 系统
```bash
# 临时设置（当前会话有效）
export DEEPSEEK_API_KEY=your-api-key-here

# 永久设置（添加到 ~/.bashrc 或 ~/.zshrc）
echo 'export DEEPSEEK_API_KEY="your-api-key-here"' >> ~/.bashrc
source ~/.bashrc
```

### 配置文件设置

如果不想使用环境变量，可以直接修改 `application.yml` 文件：

```yaml
deepseek:
  api:
    api-key: your-deepseek-api-key-here  # 替换为你的实际API密钥
```

## ⚙️ 完整配置项说明

### 基础配置

```yaml
deepseek:
  api:
    # API密钥（必需）
    api-key: ${DEEPSEEK_API_KEY:your-api-key-here}
    
    # API基础URL（可选，默认：https://api.deepseek.com）
    base-url: https://api.deepseek.com
    
    # 连接超时时间，单位：秒（可选，默认：30）
    connect-timeout: 30
    
    # 读取超时时间，单位：秒（可选，默认：60）
    read-timeout: 60
    
    # 写入超时时间，单位：秒（可选，默认：30）
    write-timeout: 30
```

### 聊天配置

```yaml
deepseek:
  chat:
    # 使用的模型（可选，默认：deepseek-chat）
    # 可选值：deepseek-chat（通用模型）、deepseek-coder（代码模型）
    model: deepseek-chat
    
    # 温度参数（可选，默认：0.7，范围：0.0-2.0）
    # 值越低输出越确定，值越高输出越随机
    temperature: 0.7
    
    # 最大token数（可选）
    # max-tokens: 2000
    
    # 对话上下文轮数（可选，默认：5）
    # 控制保持多少轮对话历史作为上下文
    context-rounds: 5
```

## 🚀 快速开始

### 1. 获取 API 密钥

访问 [DeepSeek 开放平台](https://platform.deepseek.com/) 注册账号并获取 API 密钥。

### 2. 配置 API 密钥

选择以下方式之一配置：

**方式一：环境变量（推荐）**
```bash
export DEEPSEEK_API_KEY=your-api-key-here
```

**方式二：配置文件**
```yaml
deepseek:
  api:
    api-key: your-api-key-here
```

### 3. 启动应用

```bash
# Maven 方式
mvn spring-boot:run

# 或批处理方式（Windows）
run.bat
```

### 4. 访问应用

打开浏览器访问：`http://localhost:8080`

## 🔐 安全建议

### ✅ 推荐做法

1. **使用环境变量**：不要在代码中硬编码 API 密钥
2. **使用 .gitignore**：确保 `application.yml` 被忽略，不会提交到代码仓库
3. **定期更换密钥**：定期更新 API 密钥以提高安全性
4. **使用示例配置**：使用 `application-example.yml` 作为配置模板

### ❌ 避免做法

1. 不要将包含真实 API 密钥的 `application.yml` 提交到 Git 仓库
2. 不要在代码中硬编码 API 密钥
3. 不要在公开场合分享 API 密钥

## 📝 配置优先级

配置的优先级从高到低：

1. **环境变量**：`DEEPSEEK_API_KEY`
2. **配置文件**：`application.yml` 中的配置
3. **默认值**：代码中的默认配置

## 🛠️ 常见问题

### Q: 如何修改 API 请求超时时间？

A: 在 `application.yml` 中修改以下配置：

```yaml
deepseek:
  api:
    connect-timeout: 30  # 连接超时
    read-timeout: 60     # 读取超时
    write-timeout: 30    # 写入超时
```

### Q: 如何切换不同的模型？

A: 修改 `model` 配置：

```yaml
deepseek:
  chat:
    model: deepseek-coder  # 代码专用模型
```

### Q: 如何调整对话上下文长度？

A: 修改 `context-rounds` 配置：

```yaml
deepseek:
  chat:
    context-rounds: 10  # 保持10轮对话历史
```

### Q: API 调用失败怎么办？

A: 检查以下几点：
1. API 密钥是否正确配置
2. 网络连接是否正常
3. API 服务是否可用
4. 查看应用日志获取详细错误信息

## 📚 相关文档

- [项目 README](README.md)
- [使用指南](使用指南.md)
- [DeepSeek 官方文档](https://platform.deepseek.com/docs)

---

**最后更新**: 2025-03-22  
**作者**: quanleilei
