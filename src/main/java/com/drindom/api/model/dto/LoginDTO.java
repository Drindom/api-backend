package com.drindom.api.model.dto;

import lombok.Data;

/**
 * 登录请求体。
 * {@link com.drindom.api.auth.filter.JsonUsernamePasswordAuthenticationFilter}
 * 用户名、密码的必填校验在 Filter 中手动完成
 */
@Data
public class LoginDTO {

    /** 用户名 */
    private String username;

    /** 明文密码 */
    private String password;
}
