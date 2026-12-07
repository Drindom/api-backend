package com.drindom.api.model.vo;

import lombok.Data;

@Data
public class InterfaceInfoListVO {
    private Long id;
    private String name;
    private String description;
    private String method;
    private String url;
    private Integer status;
}
