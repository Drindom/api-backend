package com.drindom.api.exception;

import com.drindom.api.common.ApiResult;
import lombok.Getter;

/**
 * 业务异常
 */
@Getter
public class BusinessException extends RuntimeException {
    private final ApiResult.HttpStatus code;
    private final Object[] args;

    public BusinessException(ApiResult.HttpStatus code) {
        super(code.getMessage());
        this.code = code;
        this.args = null;
    }

    public BusinessException(String message) {
        super(message);
        this.code = ApiResult.HttpStatus.BAD_REQUEST;
        this.args = null;
    }

    public BusinessException(ApiResult.HttpStatus code, String message) {
        super(message);
        this.code = code;
        this.args = null;
    }

    public BusinessException(String message, Object... args) {
        super(String.format(message, args));
        this.code = ApiResult.HttpStatus.BAD_REQUEST;
        this.args = args;
    }
}
