@echo off
echo ===============================================
echo SpringBoot DeepSeek AI 集成项目
echo ===============================================
echo.
echo 正在检查环境...
echo.

REM 检查Java环境
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo [错误] 未找到Java环境，请安装JDK 1.8或更高版本
    pause
    exit /b 1
)

echo [成功] Java环境检查通过
echo.

REM 检查Maven环境
call mvn -version >nul 2>&1
if %errorlevel% neq 0 (
    echo [错误] 未找到Maven环境，请安装Maven
    pause
    exit /b 1
)

echo [成功] Maven环境检查通过
echo.

REM 检查API密钥配置
echo [提示] 请确保已在 application.yml 中配置 DeepSeek API 密钥
echo.
echo 开始编译和运行项目...
echo.

REM 清理并编译
call mvn clean compile
if %errorlevel% neq 0 (
    echo [错误] 项目编译失败
    pause
    exit /b 1
)

echo.
echo [成功] 项目编译成功
echo.
echo 正在启动应用...
echo.

REM 启动应用
call mvn spring-boot:run

pause
