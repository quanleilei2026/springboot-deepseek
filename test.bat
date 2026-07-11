@echo off
echo ===============================================
echo 测试DeepSeek API连接
echo ===============================================
echo.

echo 正在测试应用状态...
echo.

REM 等待应用启动
echo 请确保应用已经启动 (运行 run.bat 或 mvn spring-boot:run)
echo.
pause

echo.
echo 测试聊天接口...
echo.

REM 测试聊天接口
curl -X POST http://localhost:8080/chat/api ^
  -H "Content-Type: application/json" ^
  -d "{\"message\": \"你好，请介绍一下你自己\"}"

echo.
echo.
echo 测试完成！
echo.
echo 如果看到AI回复，说明API连接成功！
echo 请在浏览器中访问: http://localhost:8080
echo.
pause
