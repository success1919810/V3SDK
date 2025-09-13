package yocal.success.utils;

import java.nio.charset.StandardCharsets;
import java.security.*;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

public class SignatureUtil {

    public static final String JAVA_SIGN_ALG_SHA256WITHRSA = "SHA256withRSA";
    public static final String JAVA_SIGN_ALG_SHA1WITHRSA = "SHA1withRSA";
    public static final String JAVA_SIGN_ALG_SM3WITHSM2 = "SM3WithSM2";

    // ==================== 私钥签名 ====================

    /**
     * 使用 PEM 格式 PKCS#8 私钥进行签名
     */
    public static String signContentWithSHA256RSAFromPem(String content, String pemPrivateKey) {
        try {
            PrivateKey privateKey = loadPrivateKeyFromPem(pemPrivateKey);
            return signContentWithPrivateKey(content, privateKey, JAVA_SIGN_ALG_SHA256WITHRSA);
        } catch (Exception e) {
            throw new RuntimeException("签名失败: " + e.getMessage(), e);
        }
    }

    /**
     * 使用指定算法进行签名
     */
    public static String signContentWithAlgorithm(String content, String pemPrivateKey, String algorithm) {
        try {
            PrivateKey privateKey = loadPrivateKeyFromPem(pemPrivateKey);
            return signContentWithPrivateKey(content, privateKey, algorithm);
        } catch (Exception e) {
            throw new RuntimeException("签名失败: " + e.getMessage(), e);
        }
    }

    /**
     * 使用 Base64 PKCS#8 私钥进行签名（无需 PEM 包装）
     */
    public static String signContentWithSHA256RSAFromBase64(String content, String base64PrivateKey) {
        try {
            PrivateKey privateKey = loadPrivateKeyFromBase64(base64PrivateKey);
            return signContentWithPrivateKey(content, privateKey, JAVA_SIGN_ALG_SHA256WITHRSA);
        } catch (Exception e) {
            throw new RuntimeException("签名失败: " + e.getMessage(), e);
        }
    }

    /**
     * 公共私钥签名方法
     */
    private static String signContentWithPrivateKey(String content, PrivateKey privateKey, String algorithm) throws Exception {
        Signature signature = Signature.getInstance(algorithm);
        signature.initSign(privateKey);
        signature.update(content.getBytes(StandardCharsets.UTF_8));
        byte[] sigBytes = signature.sign();
        return Base64.getEncoder().encodeToString(sigBytes);
    }

    /**
     * 从 PEM 字符串加载 PKCS#8 私钥
     */
    public static PrivateKey loadPrivateKeyFromPem(String pem) {
        try {
            String normalized = pem.replace("-----BEGIN PRIVATE KEY-----", "")
                    .replace("-----END PRIVATE KEY-----", "")
                    .replaceAll("\\s", "");
            return loadPrivateKeyFromBase64(normalized);
        } catch (Exception e) {
            throw new RuntimeException("加载私钥失败，请确认是 PKCS#8 PEM 格式: " + e.getMessage(), e);
        }
    }

    /**
     * 从 Base64 字符串加载 PKCS#8 私钥
     */
    public static PrivateKey loadPrivateKeyFromBase64(String base64PrivateKey) {
        try {
            byte[] keyBytes = Base64.getDecoder().decode(base64PrivateKey.replaceAll("\\s", ""));
            PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(keyBytes);
            KeyFactory keyFactory = KeyFactory.getInstance("RSA");
            return keyFactory.generatePrivate(keySpec);
        } catch (Exception e) {
            throw new RuntimeException("加载私钥失败，请确认是 Base64 PKCS#8 格式: " + e.getMessage(), e);
        }
    }

    // ==================== 公钥验签 ====================

    /**
     * 使用 PEM 格式 X509 公钥进行验签
     */
    public static boolean verifyContentWithSHA256RSAFromPem(String content, String signatureBase64, String pemPublicKey) {
        try {
            PublicKey publicKey = loadPublicKeyFromPem(pemPublicKey);
            return verifyContentWithPublicKey(content, signatureBase64, publicKey);
        } catch (Exception e) {
            throw new RuntimeException("验签失败: " + e.getMessage(), e);
        }
    }

    /**
     * 使用 Base64 X509 公钥进行验签（无需 PEM 包装）
     */
    public static boolean verifyContentWithSHA256RSAFromBase64(String content, String signatureBase64, String base64PublicKey) {
        try {
            PublicKey publicKey = loadPublicKeyFromBase64(base64PublicKey);
            return verifyContentWithPublicKey(content, signatureBase64, publicKey);
        } catch (Exception e) {
            throw new RuntimeException("验签失败: " + e.getMessage(), e);
        }
    }

    /**
     * 公共验签方法
     */
    private static boolean verifyContentWithPublicKey(String content, String signatureBase64, PublicKey publicKey) throws Exception {
        Signature signature = Signature.getInstance(JAVA_SIGN_ALG_SHA256WITHRSA);
        signature.initVerify(publicKey);
        signature.update(content.getBytes(StandardCharsets.UTF_8));
        return signature.verify(Base64.getDecoder().decode(signatureBase64));
    }

    /**
     * 从 PEM 字符串加载 X509 公钥
     */
    public static PublicKey loadPublicKeyFromPem(String pem) {
        try {
            String normalized = pem.replace("-----BEGIN PUBLIC KEY-----", "")
                    .replace("-----END PUBLIC KEY-----", "")
                    .replaceAll("\\s", "");
            return loadPublicKeyFromBase64(normalized);
        } catch (Exception e) {
            throw new RuntimeException("加载公钥失败，请确认是 X509 PEM 格式: " + e.getMessage(), e);
        }
    }

    /**
     * 从 Base64 字符串加载 X509 公钥
     */
    public static PublicKey loadPublicKeyFromBase64(String base64PublicKey) {
        try {
            byte[] keyBytes = Base64.getDecoder().decode(base64PublicKey.replaceAll("\\s", ""));
            X509EncodedKeySpec keySpec = new X509EncodedKeySpec(keyBytes);
            KeyFactory keyFactory = KeyFactory.getInstance("RSA");
            return keyFactory.generatePublic(keySpec);
        } catch (Exception e) {
            throw new RuntimeException("加载公钥失败，请确认是 Base64 X509 格式: " + e.getMessage(), e);
        }
    }

    /**
     * 根据财资云算法标识获取Java签名算法
     */
    public static String getJavaSignatureAlgorithm(String yocalAlgorithm) {
        switch (yocalAlgorithm.toUpperCase()) {
            case "RSA2":
                return JAVA_SIGN_ALG_SHA256WITHRSA;
            case "RSA":
                return JAVA_SIGN_ALG_SHA1WITHRSA;
            case "SM2":
                return JAVA_SIGN_ALG_SM3WITHSM2;
            default:
                throw new IllegalArgumentException("不支持的签名算法: " + yocalAlgorithm);
        }
    }
}
