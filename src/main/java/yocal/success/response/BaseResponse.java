package yocal.success.response;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

/**
 * @author: success
 * @date: 2025/9/12 14:13
 * @version: v1.0.0
 * @description: 基础响应类，用于统一返回格式
 **/
public class BaseResponse {
    private String code;
    private String msg;
    private String requestId;
    private String rawJson;
    private JsonObject data;

    // 成功状态码常量
    public static final String SUCCESS_CODE = "200";
    public static final String SUCCESS_CODE_ALT = "000000"; // 另一种成功状态码
    public static final String SUCCESS_MESSAGE = "SUCCESS";

    public BaseResponse() {
    }

    public BaseResponse(String code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    /**
     * 判断请求是否成功
     */
    public boolean isSuccess() {
        return SUCCESS_CODE.equals(code) || SUCCESS_CODE_ALT.equals(code);
    }

    /**
     * 判断请求是否失败
     */
    public boolean isFailure() {
        return !isSuccess();
    }

    /**
     * 获取错误信息，如果成功则返回null
     */
    public String getErrorMessage() {
        return isSuccess() ? null : msg;
    }

    /**
     * 解析JSON数据到指定类型
     */
    public <T> T parseData(Class<T> clazz) {
        if (data == null || !isSuccess()) {
            return null;
        }
        Gson gson = new Gson();
        return gson.fromJson(data, clazz);
    }

    /**
     * 从原始JSON字符串解析响应数据
     */
    public static BaseResponse fromJson(String json) {
        BaseResponse response = new BaseResponse();
        response.setRawJson(json);
        
        try {
            JsonObject jsonObject = JsonParser.parseString(json).getAsJsonObject();
            
            if (jsonObject.has("code")) {
                response.setCode(jsonObject.get("code").getAsString());
            }
            if (jsonObject.has("msg")) {
                response.setMsg(jsonObject.get("msg").getAsString());
            }
            if (jsonObject.has("request_id")) {
                response.setRequestId(jsonObject.get("request_id").getAsString());
            }
            if (jsonObject.has("data")) {
                response.setData(jsonObject.getAsJsonObject("data"));
            }
        } catch (Exception e) {
            // 如果解析失败，设置默认错误信息
            response.setCode("PARSE_ERROR");
            response.setMsg("响应数据解析失败: " + e.getMessage());
        }
        
        return response;
    }

    // Getter和Setter方法
    public String getCode() { 
        return code; 
    }
    
    public void setCode(String code) { 
        this.code = code; 
    }

    public String getMsg() { 
        return msg; 
    }
    
    public void setMsg(String msg) { 
        this.msg = msg; 
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getRawJson() { 
        return rawJson; 
    }
    
    public void setRawJson(String rawJson) { 
        this.rawJson = rawJson; 
    }

    public JsonObject getData() {
        return data;
    }

    public void setData(JsonObject data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return "BaseResponse{" +
                "code='" + code + '\'' +
                ", msg='" + msg + '\'' +
                ", requestId='" + requestId + '\'' +
                ", data=" + data +
                ", rawJson='" + rawJson + '\'' +
                '}';
    }
}
