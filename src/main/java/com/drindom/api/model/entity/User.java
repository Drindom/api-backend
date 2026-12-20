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
@TableName("`user`")
public class User extends TimedEntity {
    /** 昵称 */
    private String name;

    /** 用户名 */
    private String username;

    /** BCrypt 密码哈希 */
    private String password;

    /** 手机号 */
    private String phone;

    /** 头像 URL */
    private String avatar;

    /** 角色标识 */
    private String role;

    /** 1启用 0禁用 */
    private Integer status;
}
