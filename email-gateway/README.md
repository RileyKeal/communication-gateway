# Communication Gateway

统一的通信网关，支持 Email (AWS SES) 和 SMS (Twilio)。

## 功能特性

- ✉️ **Email 发送** - 通过 AWS SES v2
- 📱 **SMS 发送** - 通过 Twilio
- 🔌 **统一 API** - 单一接口支持多种通信方式
- 🎯 **独立 API** - 每种服务也有专用端点

## 快速开始

### 1. 配置

编辑 `src/main/resources/application.properties`：

```properties
# AWS SES 配置
aws.ses.region=us-east-1
aws.access.key.id=YOUR_AWS_ACCESS_KEY
aws.secret.access.key=YOUR_AWS_SECRET_KEY

# Twilio 配置
twilio.account.sid=YOUR_TWILIO_ACCOUNT_SID
twilio.auth.token=YOUR_TWILIO_AUTH_TOKEN
```

### 2. 运行

```bash
JAVA_HOME=/opt/java21 java -jar target/email-gateway-1.0.0.jar
```

应用将在 `http://localhost:8080` 启动。

## API 使用

### 统一消息 API

**端点**: `POST /api/message/send`

发送 Email：
```bash
curl -X POST http://localhost:8080/api/message/send \
  -H "Content-Type: application/json" \
  -d '{
    "type": "email",
    "from": "sender@example.com",
    "to": "recipient@example.com",
    "subject": "Test Email",
    "body": "Hello from Communication Gateway!"
  }'
```

发送 SMS：
```bash
curl -X POST http://localhost:8080/api/message/send \
  -H "Content-Type: application/json" \
  -d '{
    "type": "sms",
    "from": "+1234567890",
    "to": "+0987654321",
    "body": "Hello from Communication Gateway!"
  }'
```

### Email 专用 API

**端点**: `POST /api/email/send`

```bash
curl -X POST http://localhost:8080/api/email/send \
  -H "Content-Type: application/json" \
  -d '{
    "from": "sender@example.com",
    "to": ["recipient@example.com"],
    "subject": "Test Email",
    "body": "Hello World!",
    "isHtml": false
  }'
```

### SMS 专用 API

**端点**: `POST /api/sms/send`

```bash
curl -X POST http://localhost:8080/api/sms/send \
  -H "Content-Type: application/json" \
  -d '{
    "from": "+1234567890",
    "to": "+0987654321",
    "body": "Hello World!"
  }'
```

### 健康检查

```bash
# 统一健康检查
curl http://localhost:8080/api/message/health

# Email 服务健康检查
curl http://localhost:8080/api/email/health

# SMS 服务健康检查
curl http://localhost:8080/api/sms/health
```

## 响应格式

### 统一消息响应

```json
{
  "success": true,
  "messageId": "abc123...",
  "message": "Email/SMS sent successfully",
  "type": "email"
}
```

### Email 响应

```json
{
  "success": true,
  "messageId": "abc123...",
  "message": "Email sent successfully"
}
```

### SMS 响应

```json
{
  "success": true,
  "messageId": "SM123...",
  "message": "SMS sent successfully"
}
```

## 项目结构

```
email-gateway/
├── src/main/java/com/emailgateway/
│   ├── config/
│   │   ├── AwsConfig.java          # AWS SES 配置
│   │   └── TwilioConfig.java       # Twilio 配置
│   ├── controller/
│   │   ├── CommunicationController.java  # 统一 API
│   │   ├── EmailController.java          # Email API
│   │   └── SmsController.java            # SMS API
│   ├── model/
│   │   ├── MessageRequest.java     # 统一请求模型
│   │   ├── MessageResponse.java    # 统一响应模型
│   │   ├── EmailRequest.java       # Email 请求
│   │   ├── EmailResponse.java      # Email 响应
│   │   ├── SmsRequest.java         # SMS 请求
│   │   └── SmsResponse.java        # SMS 响应
│   ├── service/
│   │   ├── CommunicationService.java  # 统一服务层
│   │   ├── EmailService.java          # Email 接口
│   │   ├── SesEmailService.java       # AWS SES 实现
│   │   ├── SmsService.java            # SMS 接口
│   │   └── TwilioSmsService.java      # Twilio 实现
│   └── EmailGatewayApplication.java
└── pom.xml
```

## 技术栈

- Java 21
- Spring Boot 3.2.0
- AWS SDK v2 (SES)
- Twilio SDK 10.0.0
- Maven

## 获取凭证

### AWS SES

1. 登录 [AWS Console](https://console.aws.amazon.com/)
2. 进入 IAM → Users → Create User
3. 添加权限：`AmazonSESFullAccess`
4. 创建 Access Key

### Twilio

1. 注册 [Twilio](https://www.twilio.com/)
2. 进入 Console Dashboard
3. 获取 Account SID 和 Auth Token
4. 购买一个电话号码用于发送

## 注意事项

- AWS SES 新账号默认在沙盒模式，需要验证收件人邮箱
- Twilio 试用账号有限制，需要升级才能发送到未验证号码
- 电话号码格式必须是 E.164 格式（如 +8613800138000）

## License

MIT
