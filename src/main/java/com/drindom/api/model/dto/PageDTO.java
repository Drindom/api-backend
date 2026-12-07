package com.drindom.api.model.dto;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Data;

@Data
public class PageDTO {

    /** 当前页码，从 1 开始 */
    @Min(value = 1, message = "页码必须大于 0")
    private long current = 1L;

    /** 每页条数 */
    @Min(value = 1, message = "每页至少 1 条")
    @Max(value = 100, message = "每页最多 100 条")
    private long size = 10L;

    public <T> Page<T> asPage() {
        return new Page<>(current, size);
    }
}