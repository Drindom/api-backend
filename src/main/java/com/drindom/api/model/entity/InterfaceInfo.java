package com.drindom.api.model.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.drindom.api.model.entity.base.TimedEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@EqualsAndHashCode(callSuper = true)
@Data
@SuperBuilder
@NoArgsConstructor
@TableName("interface_info")
public class InterfaceInfo extends TimedEntity {
    /** 接口名称 */
    private String name;

    /** 接口描述 */
    private String description;

    /** 对外方法 GET/POST/PUT/DELETE */
    private String method;

    /** 后端真实地址 */
    private String url;

    /** 请求参数定义 */
    private String requestParams;

    /** 响应参数定义 */
    private String responseParams;

    /** 请求示例 */
    private String requestExample;

    /** 响应示例 */
    private String responseExample;

    /** 0未发布 1已发布 */
    private Integer status;

    /** 负责人 */
    private Long ownerId;
}
