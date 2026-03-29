package com.bigdata.common.core.domain;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Data;

import java.io.Serializable;

/**
 * 分页请求参数
 *
 * @author bigdata
 * @since 1.0.0
 */
@Data
public class PageRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 默认页码
     */
    private static final int DEFAULT_PAGE_NUM = 1;

    /**
     * 默认每页大小
     */
    private static final int DEFAULT_PAGE_SIZE = 10;

    /**
     * 最大每页大小
     */
    private static final int MAX_PAGE_SIZE = 100;

    /**
     * 页码（从1开始）
     */
    @Min(value = 1, message = "页码最小为1")
    private Integer pageNum = DEFAULT_PAGE_NUM;

    /**
     * 每页大小
     */
    @Min(value = 1, message = "每页条数最小为1")
    @Max(value = MAX_PAGE_SIZE, message = "每页条数最大为100")
    private Integer pageSize = DEFAULT_PAGE_SIZE;

    /**
     * 排序字段
     */
    private String orderBy;

    /**
     * 是否升序
     */
    private Boolean isAsc = true;

    /**
     * 搜索关键字
     */
    private String keyword;

    /**
     * 开始时间（用于时间范围查询）
     */
    private String startTime;

    /**
     * 结束时间（用于时间范围查询）
     */
    private String endTime;

    /**
     * 获取 MyBatis Plus 分页对象
     *
     * @param <T> 数据类型
     * @return Page
     */
    public <T> com.baomidou.mybatisplus.extension.plugins.pagination.Page<T> toPage() {
        return new com.baomidou.mybatisplus.extension.plugins.pagination.Page<>(pageNum, pageSize);
    }
}
