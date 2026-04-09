package com.liuxuanhui.aicodemaster.common;

import com.liuxuanhui.aicodemaster.exception.ErrorCode;
import lombok.Data;

import java.io.Serializable;

/**
 * @Author:Liu Xuanhui
 * @Description:通过响应类
 * @DateTime: 2026/4/9 17:18
 * @Component:
 */

@Data
public class BaseResponse<T> implements Serializable {

    private int code;

    private T data;

    private String message;

    public BaseResponse(int code, T data, String message) {
        this.code = code;
        this.data = data;
        this.message = message;
    }

    public BaseResponse(int code, T data) {
        this(code, data, "");
    }

    public BaseResponse(ErrorCode errorCode) {
        this(errorCode.getCode(), null, errorCode.getMessage());
    }
}