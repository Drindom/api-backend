package com.drindom.api.common;

import lombok.*;
import lombok.experimental.SuperBuilder;

import static com.drindom.api.common.ApiResult.HttpStatus.*;

@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class ApiResult<T> {

    private Integer code;

    private String message;

    private T data;

    public static <T> ApiResult<T> ok(Integer code, String message, T data) {
        return ApiResult.<T>builder()
                .code(code)
                .message(message)
                .data(data)
                .build();
    }

    public static <T> ApiResult<T> ok() {
        return ApiResult.<T>builder()
                .code(SUCCESS.code)
                .message(SUCCESS.message)
                .data(null)
                .build();
    }

    public static <T> ApiResult<T> ok(T data) {
        return ApiResult.<T>builder()
                .code(SUCCESS.code)
                .message(SUCCESS.message)
                .data(data)
                .build();
    }

    public static <T> ApiResult<T> ok(HttpStatus status, T data) {
        return ApiResult.<T>builder()
                .code(status.getCode())
                .message(status.getMessage())
                .data(data)
                .build();
    }

    public static <T> ApiResult<T> ok(HttpStatus status) {
        return ApiResult.<T>builder()
                .code(status.getCode())
                .message(status.getMessage())
                .build();
    }

    public static <T> ApiResult<T> ok(String message, T data) {
        return ApiResult.<T>builder()
                .code(SUCCESS.code)
                .message(message)
                .data(data)
                .build();
    }

    public static <T> ApiResult<T> fail(Integer code, String message) {
        return ApiResult.<T>builder()
                .code(code)
                .message(message)
                .data(null)
                .build();
    }

    public static <T> ApiResult<T> fail(String message) {
        return ApiResult.<T>builder()
                .code(BAD_REQUEST.code)
                .message(message)
                .data(null)
                .build();
    }

    public static ApiResult fail(HttpStatus httpStatus) {
        return ApiResult.builder()
                .code(httpStatus.getCode())
                .message(httpStatus.getMessage())
                .build();
    }

    public static <T> ApiResult<T> unauthorized() {
        return fail(UNAUTHORIZED.code, UNAUTHORIZED.message);
    }

    public static <T> ApiResult<T> loginSuccess() {
        return ok(LOGIN_SUCCESS);
    }

    public static <T> ApiResult<T> loginSuccess(T data) {
        return ok(LOGIN_SUCCESS, data);
    }

    public static <T> ApiResult<T> forbidden() {
        return fail(FORBIDDEN.code, FORBIDDEN.message);
    }

    public static <T> ApiResult<T> unauthorized(String message) {
        return fail(UNAUTHORIZED.code, message);
    }

    public static <T> ApiResult<T> forbidden(String message) {
        return fail(FORBIDDEN.code, message);
    }

    public static <T> ApiResult<T> loginFailure(String message) {
        return fail(LOGIN_FAILURE.code, message);
    }

    @Getter
    @AllArgsConstructor
    public enum HttpStatus {
        SUCCESS(200, "成功"),
        BAD_REQUEST(400, "请求参数错误"),
        FORBIDDEN(403, "无访问权限"),
        NOT_FOUND(404, "资源不存在"),
        UNAUTHORIZED(401, "未登录或登录已过期"),
        INTERNAL_ERROR(500, "系统内部错误"),
        GET_TOKEN_KEY_ERROR(601, "获取令牌密钥失败"),
        GEN_PUBLIC_KEY_ERROR(602, "生成公钥失败"),
        TOO_MANY_REQUEST(429, "请求过于频繁"),
        SERVICE_DEGRADE(604, "服务已降级"),
        BAD_GATEWAY(502, "网关错误"),

        LOGIN_SUCCESS(200, "登录成功"),
        LOGIN_FAILURE(10000, "登录失败"),
        NOT_BIND_PHONE(10001, "手机号未绑定"),
        LOGIN_EXPIRED(11000, "登录已过期"),
        LOGIN_DISABLE(11010, "账号已被禁用"),

        REGISTER_USERNAME_EXIST(13001, "用户名已存在"),
        REGISTER_EMAIL_BINDED(13101, "邮箱已被绑定"),
        REGISTER_PHONE_BINDED(13102, "手机号已被绑定"),
        REGISTER_INVITE_CODE_INVALID(13201, "邀请码无效"),

        SIGN_IN_TASK_NOT_AVAILABLE(14001, "签到任务不可用"),

        ;

        final int code;
        final String message;
    }
}
