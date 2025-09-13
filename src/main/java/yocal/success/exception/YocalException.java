package yocal.success.exception;

/**
 * @author: success
 * @date: 2025/9/11 17:19
 * @version: v1.0.0
 * @description: TODO
 **/
public class YocalException extends Exception {
    public YocalException(String message) {
        super(message);
    }

    public YocalException(String message, Throwable cause) {
        super(message, cause);
    }
}
