package com.drindom.api.model.vo;

import lombok.Data;

@Data
public class InterfaceInfoDetailVO {
    private Long id;
    private String name;
    private String description;
    private String method;
    private String url;
    private String requestParams;
    private String responseParams;
    private String requestExample;
    private String responseExample;
    private Integer status;
    private Long ownerId;
    private String createTime;
    private String updateTime;
}
