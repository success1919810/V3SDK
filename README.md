# Yocal V3 SDK

一个基于微信支付V3模式设计的Java SDK，提供加签、解签、加密、解密等安全功能。

## 特性

- 🔐 **安全认证**: 支持RSA2签名算法
- 🔒 **数据加密**: 支持AES加密传输
- 🚀 **易于使用**: 简洁的API设计
- 📦 **模块化**: 清晰的代码结构
- ⚡ **高性能**: 优化的HTTP客户端
- 🛡️ **异常处理**: 完善的错误处理机制

## 快速开始

### 1. 添加依赖

```xml
<dependency>
    <groupId>com.google.code.gson</groupId>
    <artifactId>gson</artifactId>
    <version>2.8.9</version>
</dependency>
```

### 2. 创建配置

```java
YocalV3Config config = new YocalV3Config.Builder(
        "your_app_id",           // 应用ID
        "your_private_key",      // 私钥
        "https://api.example.com" // 基础URL
)
.aesKey("your_aes_key")          // AES密钥（可选）
.encryptionEnabled(true)         // 启用加密（可选）
.connectTimeout(15000)           // 连接超时时间（可选）
.readTimeout(60000)              // 读取超时时间（可选）
.build();
```

### 3. 创建客户端

```java
YocalV3Client client = new YocalV3Client(config);
```

### 4. 执行请求

```java
// 创建请求对象
AccountTransQuery request = new AccountTransQuery();
request.setStartDate("2024-01-01");
request.setEndDate("2024-01-31");
request.setPageNo(1);
request.setPageSize(20);

// 执行请求
BaseResponse response = client.execute(request);

// 处理响应
if (response.isSuccess()) {
    System.out.println("请求成功！");
    System.out.println("响应数据: " + response.getRawJson());
} else {
    System.out.println("请求失败: " + response.getErrorMessage());
}
```

## 配置说明

### YocalV3Config 配置项

| 参数 | 类型 | 必填 | 默认值 | 说明 |
|------|------|------|--------|------|
| appId | String | 是 | - | 应用ID |
| privateKey | String | 是 | - | RSA私钥 |
| baseUrl | String | 是 | - | API基础URL |
| aesKey | String | 否 | null | AES加密密钥 |
| encryptionEnabled | boolean | 否 | false | 是否启用加密 |
| signatureAlgorithm | String | 否 | "RSA2" | 签名算法 |
| connectTimeout | int | 否 | 10000 | 连接超时时间（毫秒） |
| readTimeout | int | 否 | 30000 | 读取超时时间（毫秒） |

## 请求和响应

### 创建自定义请求

```java
public class YourCustomRequest extends BaseRequest<YourCustomResponse> {
    
    private String yourField;
    
    @Override
    public void buildBizContent() {
        Gson gson = new Gson();
        Map<String, Object> bizMap = new HashMap<>();
        if (yourField != null) {
            bizMap.put("your_field", yourField);
        }
        this.bizContent = gson.toJson(bizMap);
    }
    
    @Override
    public Class<YourCustomResponse> getResponseClass() {
        return YourCustomResponse.class;
    }
    
    @Override
    public String getAddress() {
        return "your.api.endpoint";
    }
    
    @Override
    public String getMethod() {
        return "POST";
    }
    
    // getter and setter methods
}
```

### 响应处理

```java
BaseResponse response = client.execute(request);

// 检查是否成功
if (response.isSuccess()) {
    // 解析数据到指定类型
    YourDataType data = response.parseData(YourDataType.class);
    
    // 获取原始JSON
    String rawJson = response.getRawJson();
    
    // 获取请求ID
    String requestId = response.getRequestId();
} else {
    // 获取错误信息
    String errorMessage = response.getErrorMessage();
}
```

## 异常处理

SDK提供了完善的异常处理机制：

```java
try {
    BaseResponse response = client.execute(request);
    // 处理成功响应
} catch (YocalApiException e) {
    // API异常
    System.err.println("错误码: " + e.getErrorCode());
    System.err.println("错误信息: " + e.getErrorMsg());
    System.err.println("请求ID: " + e.getRequestId());
} catch (Exception e) {
    // 其他异常
    System.err.println("异常: " + e.getMessage());
}
```

## 安全说明

1. **私钥安全**: 请妥善保管您的RSA私钥，不要将其硬编码在代码中
2. **HTTPS**: 生产环境请使用HTTPS协议
3. **密钥轮换**: 定期更换您的加密密钥
4. **日志安全**: 避免在日志中输出敏感信息

## 项目结构

```
src/main/java/yocal/success/
├── client/           # 客户端实现
├── config/           # 配置类
├── constant/         # 常量定义
├── exception/        # 异常类
├── request/          # 请求类
├── response/         # 响应类
├── utils/            # 工具类
└── example/          # 使用示例
```

## 版本历史

- v1.0.0: 初始版本，支持基本的加签解签和加密解密功能

## 许可证

MIT License
