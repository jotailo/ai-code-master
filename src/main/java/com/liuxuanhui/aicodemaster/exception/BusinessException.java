package com.liuxuanhui.aicodemaster.exception;

import lombok.Getter;

/**
 * @Author:Liu Xuanhui
 * @Description: 自定义业务异常
 * @DateTime: 2026/4/9 17:06
 * @Component:
 */
@Getter
public class BusinessException extends RuntimeException{
    /**
     * 错误码
     */
    private final int code;
    public BusinessException(int code, String message) {
        super(message);
        this.code = code;
    }

    public BusinessException(ErrorCode errorCode) {
        super(errorCode.getMessage());
        this.code = errorCode.getCode();
    }

    public BusinessException(ErrorCode errorCode, String message) {
        super(message);
        this.code = errorCode.getCode();
    }
}
