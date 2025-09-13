package yocal.success.exception;

/**
 * @author: success
 * @date: 2025/9/11 17:20
 * @version: v1.0.0
 * @description: TODO
 **/
public class YocalApiException extends YocalException{
    private String errorCode;
    private String errorMsg;
    private String requestId;

    public YocalApiException(String message) {
        super(message);
    }

    public YocalApiException(String errorCode, String errorMsg) {
        super(errorCode + ": " + errorMsg);
        this.errorCode = errorCode;
        this.errorMsg = errorMsg;
    }

    public YocalApiException(String errorCode, String errorMsg, String requestId) {
        super(errorCode + ": " + errorMsg);
        this.errorCode = errorCode;
        this.errorMsg = errorMsg;
        this.requestId = requestId;
    }

    public YocalApiException(String errorCode, String errorMsg, String requestId, Throwable cause) {
        super(errorCode + ": " + errorMsg, cause);
        this.errorCode = errorCode;
        this.errorMsg = errorMsg;
        this.requestId = requestId;
    }

    public YocalApiException(String message, Throwable cause) {
        super(message, cause);
    }

    public String getErrorCode() {
        return errorCode;
    }

    public String getErrorMsg() {
        return errorMsg;
    }

    public String getRequestId() {
        return requestId;
    }
}
