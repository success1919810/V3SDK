package yocal.success.utils;

import yocal.success.constant.ApiConstants;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class HttpClientUtil {

    /**
     * 执行HTTP请求
     * @param url 完整请求URL
     * @param method HTTP方法
     * @param requestBody 请求体
     * @param authorizationHeader 认证头
     * @param isEncrypted 是否加密
     * @param encryptionAlgorithm 加密算法
     * @param requestId 请求ID
     * @param connectTimeout 连接超时时间（毫秒）
     * @param readTimeout 读取超时时间（毫秒）
     * @return 响应体
     */
    public static String execute(String url, String method, String requestBody,
                                String authorizationHeader, boolean isEncrypted,
                                String encryptionAlgorithm, String requestId,
                                int connectTimeout, int readTimeout) {
        try {
            URL urlObj = new URL(url);
            HttpURLConnection connection = (HttpURLConnection) urlObj.openConnection();

            // 设置超时时间
            connection.setConnectTimeout(connectTimeout);
            connection.setReadTimeout(readTimeout);

            // 设置请求方法
            connection.setRequestMethod(method != null ? method : "GET");

            // 设置基础请求头
            if (isEncrypted) {
                // 加密请求使用 text/plain
                connection.setRequestProperty("Content-Type", "text/plain;charset=utf-8");
                connection.setRequestProperty("x-uf-encrypt-alg", encryptionAlgorithm);
            } else {
                // 普通请求使用 application/json
                connection.setRequestProperty("Content-Type", "application/json;charset=utf-8");
            }
            
            // 设置请求ID头
            if (requestId != null) {
                connection.setRequestProperty("yocyl-request-id", requestId);
            }
            
            if (authorizationHeader != null) {
                // 财资云要求使用小写的 authorization
                connection.setRequestProperty("authorization", authorizationHeader);
            }

            connection.setDoOutput(true);

            // 如果是POST/PUT等需要请求体的方法，写入请求体
            if (requestBody != null &&
                    ("POST".equalsIgnoreCase(method) || "PUT".equalsIgnoreCase(method))) {
                try (OutputStream os = connection.getOutputStream()) {
                    byte[] input = requestBody.getBytes(StandardCharsets.UTF_8);
                    os.write(input, 0, input.length);
                }
            }

            // 读取响应
            int responseCode = connection.getResponseCode();
            StringBuilder response = new StringBuilder();

            try (BufferedReader br = new BufferedReader(
                    new InputStreamReader(
                            responseCode >= 200 && responseCode < 300 ?
                                    connection.getInputStream() :
                                    connection.getErrorStream(),
                            StandardCharsets.UTF_8))) {
                String responseLine;
                while ((responseLine = br.readLine()) != null) {
                    response.append(responseLine.trim());
                }
            }

            // 检查响应头中的加密算法标识
            String responseEncryptionAlg = connection.getHeaderField("x-uf-encrypt-alg");
            
            // 返回响应体和加密算法信息
            return response.toString() + "|ENCRYPTION_ALG:" + (responseEncryptionAlg != null ? responseEncryptionAlg : "");
        } catch (Exception e) {
            throw new RuntimeException("发送HTTP请求失败: " + e.getMessage(), e);
        }
    }

    // 保持原有的方法以保证向后兼容性
    public static String excute(String gateway, String requestUrl, String requestBody) {
        return execute(gateway + requestUrl, "GET", requestBody, null, false, "AES", null, 10000, 30000);
    }
}
