package com.bigdata.scheduler.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.bigdata.common.core.exception.BusinessException;
import com.bigdata.common.core.result.PageResult;
import com.bigdata.scheduler.dto.JobCreateDTO;
import com.bigdata.scheduler.dto.JobPageQuery;
import com.bigdata.scheduler.entity.JobEntity;
import com.bigdata.scheduler.mapper.JobMapper;
import com.bigdata.scheduler.service.JobService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 任务服务实现
 *
 * @author bigdata
 * @since 1.0.0
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class JobServiceImpl implements JobService {

    private final JobMapper jobMapper;

    @Override
    public PageResult<JobEntity> page(JobPageQuery query) {
        Page<JobEntity> page = query.toPage();

        LambdaQueryWrapper<JobEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(query.getJobName() != null, JobEntity::getJobName, query.getJobName())
                .eq(query.getJobGroup() != null, JobEntity::getJobGroup, query.getJobGroup())
                .eq(query.getJobType() != null, JobEntity::getJobType, query.getJobType())
                .eq(query.getStatus() != null, JobEntity::getStatus, query.getStatus())
                .orderByDesc(JobEntity::getCreateTime);

        Page<JobEntity> result = jobMapper.selectPage(page, wrapper);
        return PageResult.of(result.getRecords(), result.getTotal(), result.getCurrent(), result.getSize());
    }

    @Override
    public JobEntity getById(Long id) {
        JobEntity entity = jobMapper.selectById(id);
        if (entity == null) {
            throw new BusinessException("任务不存在");
        }
        return entity;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long create(JobCreateDTO dto) {
        log.info("创建任务: {}", dto.getJobName());

        JobEntity entity = new JobEntity();
        entity.setJobName(dto.getJobName());
        entity.setJobGroup(dto.getJobGroup() != null ? dto.getJobGroup() : "DEFAULT");
        entity.setJobType(dto.getJobType());
        entity.setExecutor(dto.getExecutor());
        entity.setCronExpression(dto.getCronExpression());
        entity.setJobParams(dto.getJobParams());
        entity.setStatus(0);
        entity.setRemark(dto.getRemark());

        jobMapper.insert(entity);
        return entity.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(JobEntity entity) {
        log.info("更新任务: {}", entity.getId());
        jobMapper.updateById(entity);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Long id) {
        log.info("删除任务: {}", id);
        jobMapper.deleteById(id);
    }

    @Override
    public void execute(Long id) {
        log.info("立即执行任务: {}", id);
        // TODO: 实现任务执行逻辑
        JobEntity job = getById(id);
        executeJob(job);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void pause(Long id) {
        log.info("暂停任务: {}", id);
        JobEntity entity = new JobEntity();
        entity.setId(id);
        entity.setStatus(2);
        jobMapper.updateById(entity);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void resume(Long id) {
        log.info("恢复任务: {}", id);
        JobEntity entity = new JobEntity();
        entity.setId(id);
        entity.setStatus(1);
        jobMapper.updateById(entity);
    }

    /**
     * 执行任务
     */
    private void executeJob(JobEntity job) {
        // TODO: 根据任务类型执行不同的逻辑
        log.info("执行任务: {}, 类型: {}", job.getJobName(), job.getJobType());
    }
}
