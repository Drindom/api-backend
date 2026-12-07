package com.drindom.api.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class InterfaceInfoCreateDTO {
    /** 接口名称 */
    @NotBlank(message = "接口名称不能为空")
    @Size(max = 128, message = "接口名称不能超过128个字符")
    private String name;

    /** 接口描述 */
    @Size(max = 512, message = "接口描述不能超过512个字符")
    private String description;

    /** 对外方法 GET/POST/PUT/DELETE */
    @NotBlank(message = "请求方法不能为空")
    @Pattern(regexp = "GET|POST|PUT|DELETE",
            message = "请求方法只能是 GET、POST、PUT、DELETE")
    private String method;

    /** 后端真实地址 */
    @NotBlank(message = "地址不能为空")
    @Size(max = 512, message = "地址不能超过512个字符")
    private String url;

    /** 请求参数定义 */
    private String requestParams;
    /** 响应参数定义 */
    private String responseParams;

    /** 请求示例 */
    private String requestExample;
    /** 响应示例 */
    private String responseExample;
}
