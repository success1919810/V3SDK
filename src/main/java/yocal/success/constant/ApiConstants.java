package yocal.success.constant;

/**
 * @author: success
 * @date: 2025/9/12 14:21
 * @version: v1.0.0
 * @description: 常量枚举类
 **/
public enum ApiConstants {
    /**
     * 签名算法
     */
    SIGM_ALG_RSA2("RSA2"),
    /**
     * 响应内容类型
     */
    CONTENT_TYPE_JSON("application/json"),
    /**
     * 签名认证
     */
    HEADER_AUTHORIZATION("Authorization"),
    /**
     * 相应类型
     */
    HEADER_CONTENT_TYPE("Content-Type"),
    /**
     * 加密算法
     */
    ENCRYPTION_ALF_AES("AES");

    private final String value;

    ApiConstants(String value){
        this.value = value;
    }
    public String getValue(){
        return value;
    }
}
