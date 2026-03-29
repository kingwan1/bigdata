package com.bigdata.scheduler.service;

import com.bigdata.common.core.domain.PageRequest;
import com.bigdata.common.core.result.PageResult;
import com.bigdata.scheduler.dto.JobCreateDTO;
import com.bigdata.scheduler.dto.JobPageQuery;
import com.bigdata.scheduler.entity.JobEntity;

/**
 * 任务服务接口
 *
 * @author bigdata
 * @since 1.0.0
 */
public interface JobService {

    /**
     * 分页查询
     */
    PageResult<JobEntity> page(JobPageQuery query);

    /**
     * 根据ID查询
     */
    JobEntity getById(Long id);

    /**
     * 创建任务
     */
    Long create(JobCreateDTO dto);

    /**
     * 更新任务
     */
    void update(JobEntity entity);

    /**
     * 删除任务
     */
    void delete(Long id);

    /**
     * 立即执行任务
     */
    void execute(Long id);

    /**
     * 暂停任务
     */
    void pause(Long id);

    /**
     * 恢复任务
     */
    void resume(Long id);
}
