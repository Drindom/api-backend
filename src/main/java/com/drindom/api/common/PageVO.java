package com.drindom.api.common;

import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;
import java.util.function.Function;

@Data
@AllArgsConstructor
public class PageVO<T> {

    /** 当前页码 */
    private long current;
    /** 每页大小 */
    private long size;
    /** 总条数 */
    private long total;
    /** 数据列表 */
    private List<T> content;

    public static <T> PageVO<T> of(long current, long size, long total, List<T> content) {
        return new PageVO<>(current, size, total, content == null ? List.of() : content);
    }

    public static <E, T> PageVO<T> of(IPage<E> source, Function<? super E, ? extends T> mapper) {
        List<T> content = source.getRecords().stream()
                .<T>map(mapper)
                .toList();
        return new PageVO<>(source.getCurrent(), source.getSize(), source.getTotal(), content);
    }

}
