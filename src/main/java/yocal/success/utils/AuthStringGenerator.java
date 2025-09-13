// AuthStringGenerator.java
package yocal.success.utils;

import java.util.Objects;
/**
 * @author: success
 * @date: 2025/9/11 17:14
 * @version: v1.0.0
 * @description: TODO
 **/
public class AuthStringGenerator {
    
    public static String buildAuthString(String algorithmTag, String appId, String nonce, long timestampMillis) {
        String alg = Objects.requireNonNull(algorithmTag, "algorithmTag");
        String app = Objects.requireNonNull(appId, "appId");
        String nonceVal = Objects.requireNonNull(nonce, "nonce");
        return alg + " " +
                "app_id=" + app +
                ",nonce=" + nonceVal +
                ",timestamp=" + timestampMillis;
    }

    public static String buildContentToSign(String authString, String httpMethod, String httpRequestUrl, String httpRequestBody) {
        StringBuilder sb = new StringBuilder();
        sb.append(authString == null ? "" : authString).append('\n');
        sb.append(httpMethod == null ? "" : httpMethod).append('\n');
        sb.append(httpRequestUrl == null ? "" : httpRequestUrl).append('\n');
        
        // 根据财资云文档，即使body为空也要添加换行符
        if (httpRequestBody != null) {
            sb.append(httpRequestBody).append('\n');
        } else {
            sb.append('\n'); // 空body也要添加换行符
        }

        return sb.toString();
    }
    
    public static String buildAuthorizationHeader(String authString, String signatureBase64) {
        return authString + ",sign=" + signatureBase64;
    }
}
