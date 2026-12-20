create database api_open_platform;
use api_open_platform;

CREATE TABLE `user`
(
    `id`          BIGINT UNSIGNED   NOT NULL AUTO_INCREMENT COMMENT '主键',
    `name`        VARCHAR(64)       NOT NULL DEFAULT '' COMMENT '昵称',
    `username`    VARCHAR(64)       NOT NULL COMMENT '用户名',
    `password`    VARCHAR(255)      NOT NULL COMMENT 'BCrypt 密码哈希',
    `phone`       VARCHAR(20)       NULL DEFAULT NULL COMMENT '手机号',
    `avatar`      VARCHAR(512)      NULL DEFAULT NULL COMMENT '头像 URL',
    `role`        VARCHAR(32)       NOT NULL DEFAULT 'USER' COMMENT '角色标识',
    `status`      TINYINT UNSIGNED  NOT NULL DEFAULT 1 COMMENT '1启用 0禁用',
    `is_deleted`  TINYINT UNSIGNED  NOT NULL DEFAULT 0 COMMENT '0正常 1已删除',
    `create_time` DATETIME          NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME          NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',

    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_user_username` (`username`),
    UNIQUE KEY `uk_user_phone` (`phone`)
);

CREATE TABLE `interface_info`
(
    `id`               BIGINT UNSIGNED  NOT NULL AUTO_INCREMENT COMMENT '主键',
    `name`             VARCHAR(128)     NOT NULL COMMENT '接口名称',
    `description`      VARCHAR(512)     NOT NULL DEFAULT '' COMMENT '接口描述',

    `method`           VARCHAR(8)       NOT NULL COMMENT '对外方法 GET/POST/PUT/DELETE',
    `url`              VARCHAR(512)     NOT NULL COMMENT '后端真实地址',

    `request_params`   TEXT             NULL COMMENT '请求参数定义',
    `response_params`  TEXT             NULL COMMENT '响应参数定义',
    `request_example`  TEXT             NULL COMMENT '请求示例',
    `response_example` TEXT             NULL COMMENT '响应示例',

    `status`           TINYINT UNSIGNED NOT NULL DEFAULT 0 COMMENT '0未发布 1已发布',
    `is_deleted`       TINYINT UNSIGNED NOT NULL DEFAULT 0 COMMENT '0正常 1已删除',

    `owner_id`          BIGINT UNSIGNED  NOT NULL COMMENT '负责人',
    `create_time`      DATETIME         NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time`      DATETIME         NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',

    PRIMARY KEY (`id`)
) COMMENT ='接口信息';