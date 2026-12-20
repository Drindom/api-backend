package com.drindom.api.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterDTO {
    /** 昵称 */
    @NotBlank(message = "昵称不能为空")
    @Size(max = 20, message = "昵称长度不能超过20个字符")
    private String name;

    /** 用户名 */
    @NotBlank(message = "用户名不能为空")
    @Size(max = 32, message = "用户名长度不能超过32个字符")
    private String username;

    /** 明文密码 */
    @NotBlank(message = "密码不能为空")
    @Size(min = 6, max = 20, message = "密码长度不能超过20个字符")
    private String password;

//    /** 手机号 */
//    @NotBlank(message = "手机号不能为空")
//    @Size(max = 11, message = "手机号长度不能超过11个字符")
//    private String phone;
}
