package yocal.success.config;

/**
 * @author: success
 * @date: 2025/9/10 17:13
 * @version: v1.0.0
 * @description: Yocal V3 API配置类
 **/
public class YocalV3Config {
    /**
     * 必要字段
     */
    private final String appId;
    private final String privateKey;
    private final String baseUrl;
    
    /**
     * 可选字段
     */
    private final String aesKey;
    private final boolean encryptionEnabled;
    private final String signatureAlgorithm;
    private final int connectTimeout;
    private final int readTimeout;

    private YocalV3Config(Builder builder){
        this.appId = builder.appId;
        this.privateKey = builder.privateKey;
        this.baseUrl = builder.baseUrl;
        this.aesKey = builder.aesKey;
        this.encryptionEnabled = builder.encryptionEnabled;
        this.signatureAlgorithm = builder.signatureAlgorithm;
        this.connectTimeout = builder.connectTimeout;
        this.readTimeout = builder.readTimeout;
    }

    public String getAppId() {
        return appId;
    }

    public String getPrivateKey() {
        return privateKey;
    }

    public String getBaseUrl() {
        return baseUrl;
    }

    public String getAesKey() {
        return aesKey;
    }

    public boolean isEncryptionEnabled() {
        return encryptionEnabled;
    }

    public String getSignatureAlgorithm() {
        return signatureAlgorithm;
    }

    public int getConnectTimeout() {
        return connectTimeout;
    }

    public int getReadTimeout() {
        return readTimeout;
    }

    public static class Builder{
        /**
         * 必要字段
         */
        private final String appId;
        private final String privateKey;
        private final String baseUrl;

        /**
         * 可选字段
         */
        private String aesKey = null;
        private boolean encryptionEnabled = false;
        private String signatureAlgorithm = "RSA2";
        private int connectTimeout = 10000; // 10秒
        private int readTimeout = 30000; // 30秒

        public Builder(String appId, String privateKey, String baseUrl){
            this.appId = appId;
            this.privateKey = privateKey;
            this.baseUrl = baseUrl;
        }

        public Builder aesKey(String aesKey){
            this.aesKey = aesKey;
            return this;
        }

        public Builder encryptionEnabled(boolean encryptionEnabled){
            this.encryptionEnabled = encryptionEnabled;
            return this;
        }

        public Builder signatureAlgorithm(String signatureAlgorithm){
            this.signatureAlgorithm = signatureAlgorithm;
            return this;
        }

        public Builder connectTimeout(int connectTimeout){
            this.connectTimeout = connectTimeout;
            return this;
        }

        public Builder readTimeout(int readTimeout){
            this.readTimeout = readTimeout;
            return this;
        }

        public YocalV3Config build(){
            if (this.encryptionEnabled && this.aesKey == null){
                throw new IllegalArgumentException("启用加密时必须提供aesKey");
            }
            return new YocalV3Config(this);
        }
    }


}
