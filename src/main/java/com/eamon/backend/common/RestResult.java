package com.eamon.backend.common;

import lombok.Data;

@Data
public class RestResult<T> {
    private static final String SUCCESS_CODE = "200";
    private static final String SUCCESS_MSG = "success";
    private static final String FAILURE_CODE = "500";
    private T data;
    private String message;
    private String code;

    private RestResult(T data) {
        this.data = data;
    }

    private RestResult(String message) {
        this.message = message;
    }

    private RestResult(String code, String message) {
        this.code = code;
        this.message = message;
    }

    public static <T> RestResult<T> success() {
        return new RestResult<T>(SUCCESS_CODE, SUCCESS_MSG);
    }

    public static <T> RestResult<T> success(T data, String message) {
        RestResult<T> restResult = new RestResult<T>(data);
        restResult.setMessage(message);
        restResult.setCode(SUCCESS_CODE);
        return restResult;
    }

    public static <T> RestResult<T> success(T data) {
        RestResult<T> restResult = new RestResult<T>(data);
        restResult.setCode(SUCCESS_CODE);
        restResult.setMessage(SUCCESS_MSG);
        return restResult;
    }

    public static <T> RestResult<T> failure(String code, String message) {
        return new RestResult<T>(code, message);
    }

    public static <T> RestResult<T> failure(String message) {
        RestResult<T> restResult = new RestResult<T>(message);
        restResult.setCode(FAILURE_CODE);
        return restResult;
    }
}
