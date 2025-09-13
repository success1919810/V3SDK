package yocal.success.example;

import yocal.success.client.YocalV3Client;
import yocal.success.config.YocalV3Config;
import yocal.success.exception.YocalApiException;
import yocal.success.request.AccountTransQuery;
import yocal.success.response.BaseResponse;

/**
 * @author: success
 * @date: 2025/9/12 18:00
 * @version: v1.0.0
 * @description: Yocal V3 SDK 使用示例
 **/
public class YocalV3Example {

    public static void main(String[] args) {
        try {
            // 1. 创建配置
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

            // 2. 创建客户端
            YocalV3Client client = new YocalV3Client(config);

            // 3. 创建请求
            AccountTransQuery request = new AccountTransQuery();
            request.setStartDate("2024-01-01");
            request.setEndDate("2024-01-31");
            request.setPageNo(1);
            request.setPageSize(20);

            // 4. 执行请求
            BaseResponse response = client.execute(request);

            // 5. 处理响应
            if (response.isSuccess()) {
                System.out.println("请求成功！");
                System.out.println("响应数据: " + response.getRawJson());
                
                // 如果有具体的数据类型，可以这样解析：
                // YourDataType data = response.parseData(YourDataType.class);
                
            } else {
                System.out.println("请求失败: " + response.getErrorMessage());
            }

        } catch (YocalApiException e) {
            System.err.println("API异常: " + e.getErrorCode() + " - " + e.getErrorMsg());
            if (e.getRequestId() != null) {
                System.err.println("请求ID: " + e.getRequestId());
            }
        } catch (Exception e) {
            System.err.println("其他异常: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
