package com.bigdata.common.core.result;

import lombok.Data;

import java.io.Serializable;
import java.util.Collections;
import java.util.List;

/**
 * 分页结果
 *
 * @param <T> 数据类型
 * @author bigdata
 * @since 1.0.0
 */
@Data
public class PageResult<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 数据列表
     */
    private List<T> records;

    /**
     * 总数
     */
    private Long total;

    /**
     * 当前页
     */
    private Long pageNum;

    /**
     * 每页大小
     */
    private Long pageSize;

    /**
     * 总页数
     */
    private Long pages;

    public PageResult() {
    }

    public PageResult(List<T> records, Long total, Long pageNum, Long pageSize) {
        this.records = records;
        this.total = total;
        this.pageNum = pageNum;
        this.pageSize = pageSize;
        this.pages = (total + pageSize - 1) / pageSize;
    }

    /**
     * 空分页结果
     *
     * @param <T> 数据类型
     * @return PageResult
     */
    public static <T> PageResult<T> empty() {
        return new PageResult<>(Collections.emptyList(), 0L, 1L, 10L);
    }

    /**
     * 构建分页结果
     *
     * @param records  数据列表
     * @param total    总数
     * @param pageNum  当前页
     * @param pageSize 每页大小
     * @param <T>      数据类型
     * @return PageResult
     */
    public static <T> PageResult<T> of(List<T> records, Long total, Long pageNum, Long pageSize) {
        return new PageResult<>(records, total, pageNum, pageSize);
    }

    /**
     * 从 MyBatis Plus Page 转换
     *
     * @param page MyBatis Plus 分页对象
     * @param <T>  数据类型
     * @return PageResult
     */
    public static <T> PageResult<T> from(com.baomidou.mybatisplus.extension.plugins.pagination.Page<T> page) {
        return new PageResult<>(page.getRecords(), page.getTotal(), page.getCurrent(), page.getSize());
    }
}
