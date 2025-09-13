// YocalV3Client.java
package yocal.success.client;

import yocal.success.config.YocalV3Config;
import yocal.success.constant.ApiConstants;
import yocal.success.exception.YocalApiException;
import yocal.success.request.BaseRequest;
import yocal.success.response.BaseResponse;
import yocal.success.utils.AuthStringGenerator;
import yocal.success.utils.EncryptionUtil;
import yocal.success.utils.HttpClientUtil;
import yocal.success.utils.SignatureUtil;

import java.util.UUID;

/**
 * @author: success
 * @date: 2025/9/10 15:05
 * @version: v1.0.0
 * @description: Yocal V3 API客户端，负责构建安全的API请求
 **/
public class YocalV3Client {
    private final YocalV3Config config;

    public YocalV3Client(YocalV3Config config){
        if (config == null) {
            throw new IllegalArgumentException("配置不能为空");
        }
        this.config = config;
    }

    /**
     * 执行API请求
     * @param request 请求对象
     * @param <T> 响应类型
     * @return 响应对象
     * @throws YocalApiException API异常
     */
    public <T extends BaseResponse> T execute(BaseRequest<T> request) throws YocalApiException {
        try {
            // 1. 构建请求体
            request.buildBizContent();
            String requestBody = request.getBizContent();

            // 2. 生成 nonce 和 timestamp
            String nonce = UUID.randomUUID().toString();
            long timestamp = System.currentTimeMillis();

            // 3. 构建 authString
            String authString = AuthStringGenerator.buildAuthString(
                    config.getSignatureAlgorithm(),
                    config.getAppId(),
                    nonce,
                    timestamp
            );

            // 4. 加密请求体（如启用）
            if (config.isEncryptionEnabled() && requestBody != null) {
                System.out.println("原始请求体: " + requestBody);
                requestBody = EncryptionUtil.encryptWithAlgorithm(requestBody, config.getAesKey(), "SM4");
                System.out.println("加密后请求体: " + requestBody);
            }

            // 5. 构建完整的请求URL和签名用的相对路径
            String baseUrl = config.getBaseUrl();
            String requestPath = request.getAddress();
            
            // 确保baseUrl不以/结尾，requestPath以/开头
            if (baseUrl.endsWith("/")) {
                baseUrl = baseUrl.substring(0, baseUrl.length() - 1);
            }
            if (!requestPath.startsWith("/")) {
                requestPath = "/" + requestPath;
            }
            
            String fullUrl = baseUrl + requestPath;

            // 6. 构建待签名内容 - 使用相对路径进行签名
            String contentToSign = AuthStringGenerator.buildContentToSign(
                    authString,
                    request.getMethod(),
                    requestPath, // 使用相对路径进行签名，不包括域名
                    requestBody
            );

            // 7. 生成签名
            String javaSignatureAlgorithm = SignatureUtil.getJavaSignatureAlgorithm(config.getSignatureAlgorithm());
            String signature = SignatureUtil.signContentWithAlgorithm(contentToSign, config.getPrivateKey(), javaSignatureAlgorithm);

            // 8. 构建 Authorization header
            String authorizationHeader = AuthStringGenerator.buildAuthorizationHeader(authString, signature);

            // 9. 生成请求ID
            String requestId = UUID.randomUUID().toString().replace("-", "");

            // 10. 发送 HTTP 请求
            String encryptionAlgorithm = config.isEncryptionEnabled() ? "SM4" : null;
            String responseBody = HttpClientUtil.execute(
                    fullUrl,
                    request.getMethod(),
                    requestBody,
                    authorizationHeader,
                    config.isEncryptionEnabled(),
                    encryptionAlgorithm,
                    requestId,
                    config.getConnectTimeout(),
                    config.getReadTimeout()
            );

            // 11. 处理响应解密
            String actualResponseBody = responseBody;
            if (responseBody != null && responseBody.contains("|ENCRYPTION_ALG:")) {
                String[] parts = responseBody.split("\\|ENCRYPTION_ALG:");
                actualResponseBody = parts[0];
                String responseEncryptionAlg = parts.length > 1 ? parts[1] : "";
                
                // 根据响应头判断是否需要解密
                if (!responseEncryptionAlg.isEmpty()) {
                    actualResponseBody = decryptResponseWithAlgorithm(actualResponseBody, responseEncryptionAlg);
                }
            }

            // 12. 解析响应
            BaseResponse response = BaseResponse.fromJson(actualResponseBody);
            
            // 12. 检查响应是否成功
            if (response.isFailure()) {
                throw new YocalApiException(response.getCode(), response.getMsg(), response.getRequestId());
            }

            return (T) response;

        } catch (YocalApiException e) {
            throw e;
        } catch (Exception e) {
            throw new YocalApiException("REQUEST_ERROR", "请求执行失败: " + e.getMessage(), null, e);
        }
    }

    /**
     * 根据算法解密响应
     */
    private String decryptResponseWithAlgorithm(String responseBody, String encryptionAlgorithm) {
        try {
            // 首先尝试解析响应，看是否是JSON格式
            if (responseBody.trim().startsWith("{") && responseBody.trim().endsWith("}")) {
                // 如果是JSON格式，可能是非加密响应，直接返回
                System.out.println("检测到JSON格式响应，跳过解密");
                return responseBody;
            }
            
            // 根据算法进行解密
            System.out.println("尝试使用" + encryptionAlgorithm + "解密响应内容");
            String javaAlgorithm = EncryptionUtil.getJavaEncryptionAlgorithm(encryptionAlgorithm);
            return EncryptionUtil.decryptWithAlgorithm(responseBody, config.getAesKey(), javaAlgorithm);
        } catch (Exception e) {
            // 解密失败，返回原始响应
            System.out.println("响应解密失败，使用原始响应: " + e.getMessage());
            return responseBody;
        }
    }

    /**
     * 获取配置信息
     */
    public YocalV3Config getConfig() {
        return config;
    }
}
