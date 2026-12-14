package com.pcxx.fullstack.common;

import lombok.Data;
import org.slf4j.MDC;

@Data
public class ApiResponse<T> {

    private int code;
    private String message;
    private T data;
    private String requestId;

    public static <T> ApiResponse<T> ok(T data) {
        ApiResponse<T> response = new ApiResponse<>();
        response.code = 0;
        response.message = "ok";
        response.data = data;
        response.requestId = MDC.get(RequestIdFilter.MDC_KEY);
        return response;
    }

    public static ApiResponse<Void> fail(int code, String message) {
        ApiResponse<Void> response = new ApiResponse<>();
        response.code = code;
        response.message = message;
        response.requestId = MDC.get(RequestIdFilter.MDC_KEY);
        return response;
    }
}
