package com.drindom.api.model.dto;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.drindom.api.model.entity.InterfaceInfo;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Data
public class InterfaceInfoQueryDTO {

    /** 接口名称，模糊匹配 */
    private String name;

    /** 请求方法，精确匹配 */
    private String method;

    /** 状态：0未发布 1已发布 */
    private Integer status;

    /** 负责人 */
    private Long ownerId;

    /** 创建时间范围 */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTimeStart;
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTimeEnd;

    public LambdaQueryWrapper<InterfaceInfo> getQueryWrapper() {
        return new LambdaQueryWrapper<InterfaceInfo>()
                .like(StrUtil.isNotBlank(name), InterfaceInfo::getName, escapeLike(name))
                .eq(StrUtil.isNotBlank(method), InterfaceInfo::getMethod, method)
                .eq(status != null, InterfaceInfo::getStatus, status)
                .eq(ownerId != null, InterfaceInfo::getOwnerId, ownerId)
                .ge(createTimeStart != null, InterfaceInfo::getCreateTime, createTimeStart)
                .le(createTimeEnd != null, InterfaceInfo::getCreateTime, createTimeEnd)
                .orderByDesc(InterfaceInfo::getId);
    }

    private static String escapeLike(String value) {
        return value == null ? null :
                value.replace("\\", "\\\\")
                .replace("%", "\\%")
                .replace("_", "\\_");
    }
}
