// EncryptionUtil.java
package yocal.success.utils;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class EncryptionUtil {
    
    public static final String AES_ALGORITHM = "AES";
    public static final String SM4_ALGORITHM = "SM4";
    
    private static byte[] zeroIv16() {
        byte[] iv = new byte[16];
        for (int i = 0; i < 16; i++) {
            iv[i] = 0;
        }
        return iv;
    }
    
    public static String encryptAesCbcBase64(String plainText, String base64AesKey) {
        try {
            byte[] keyBytes = Base64.getDecoder().decode(base64AesKey);
            SecretKeySpec key = new SecretKeySpec(keyBytes, "AES");
            IvParameterSpec iv = new IvParameterSpec(zeroIv16());
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(Cipher.ENCRYPT_MODE, key, iv);
            byte[] encrypted = cipher.doFinal(plainText.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(encrypted);
        } catch (Exception e) {
            throw new RuntimeException("AES 加密失败: " + e.getMessage(), e);
        }
    }
    
    public static String decryptAesCbcBase64(String base64Cipher, String base64AesKey) {
        return decryptWithAlgorithm(base64Cipher, base64AesKey, AES_ALGORITHM);
    }
    
    /**
     * 通用加密方法，支持AES和SM4
     */
    public static String encryptWithAlgorithm(String plainText, String key, String algorithm) {
        try {
            byte[] keyBytes;
            // 判断密钥格式：如果是Base64格式则解码，否则直接使用字符串
            if (isBase64Key(key)) {
                keyBytes = Base64.getDecoder().decode(key);
            } else {
                keyBytes = key.getBytes(StandardCharsets.UTF_8);
            }
            
            SecretKeySpec keySpec = new SecretKeySpec(keyBytes, algorithm);
            IvParameterSpec iv = new IvParameterSpec(zeroIv16());
            
            String transformation;
            if (AES_ALGORITHM.equals(algorithm)) {
                transformation = "AES/CBC/PKCS5Padding";
            } else if (SM4_ALGORITHM.equals(algorithm)) {
                transformation = "SM4/CBC/PKCS5Padding";
            } else {
                throw new IllegalArgumentException("不支持的加密算法: " + algorithm);
            }
            
            Cipher cipher = Cipher.getInstance(transformation);
            cipher.init(Cipher.ENCRYPT_MODE, keySpec, iv);
            byte[] encrypted = cipher.doFinal(plainText.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(encrypted);
        } catch (Exception e) {
            throw new RuntimeException(algorithm + " 加密失败: " + e.getMessage(), e);
        }
    }
    
    /**
     * 通用解密方法，支持AES和SM4
     */
    public static String decryptWithAlgorithm(String base64Cipher, String key, String algorithm) {
        try {
            // 验证输入参数
            if (base64Cipher == null || base64Cipher.trim().isEmpty()) {
                throw new IllegalArgumentException("待解密内容不能为空");
            }
            if (key == null || key.trim().isEmpty()) {
                throw new IllegalArgumentException("密钥不能为空");
            }
            
            byte[] keyBytes;
            // 判断密钥格式：如果是Base64格式则解码，否则直接使用字符串
            if (isBase64Key(key)) {
                keyBytes = Base64.getDecoder().decode(key);
            } else {
                keyBytes = key.getBytes(StandardCharsets.UTF_8);
            }
            
            SecretKeySpec keySpec = new SecretKeySpec(keyBytes, algorithm);
            IvParameterSpec iv = new IvParameterSpec(zeroIv16());
            
            String transformation;
            if (AES_ALGORITHM.equals(algorithm)) {
                transformation = "AES/CBC/PKCS5Padding";
            } else if (SM4_ALGORITHM.equals(algorithm)) {
                transformation = "SM4/CBC/PKCS5Padding";
            } else {
                throw new IllegalArgumentException("不支持的加密算法: " + algorithm);
            }
            
            Cipher cipher = Cipher.getInstance(transformation);
            cipher.init(Cipher.DECRYPT_MODE, keySpec, iv);
            byte[] decrypted = cipher.doFinal(Base64.getDecoder().decode(base64Cipher));
            return new String(decrypted, StandardCharsets.UTF_8);
        } catch (Exception e) {
            throw new RuntimeException(algorithm + " 解密失败: " + e.getMessage(), e);
        }
    }
    
    /**
     * 根据财资云算法标识获取Java加密算法
     */
    public static String getJavaEncryptionAlgorithm(String yocalAlgorithm) {
        switch (yocalAlgorithm.toUpperCase()) {
            case "AES":
                return AES_ALGORITHM;
            case "SM4":
                return SM4_ALGORITHM;
            default:
                throw new IllegalArgumentException("不支持的加密算法: " + yocalAlgorithm);
        }
    }
    
    /**
     * 判断字符串是否为Base64格式
     */
    private static boolean isBase64Key(String key) {
        try {
            Base64.getDecoder().decode(key);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
}
