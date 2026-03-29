package com.bigdata.scheduler.controller;

import com.bigdata.common.core.result.PageResult;
import com.bigdata.common.core.result.Result;
import com.bigdata.scheduler.dto.JobCreateDTO;
import com.bigdata.scheduler.dto.JobPageQuery;
import com.bigdata.scheduler.entity.JobEntity;
import com.bigdata.scheduler.service.JobService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 任务控制器
 *
 * @author bigdata
 * @since 1.0.0
 */
@Tag(name = "任务管理")
@RestController
@RequestMapping("/job")
@RequiredArgsConstructor
public class JobController {

    private final JobService jobService;

    @Operation(summary = "分页查询任务")
    @GetMapping("/page")
    public Result<PageResult<JobEntity>> page(JobPageQuery query) {
        return Result.success(jobService.page(query));
    }

    @Operation(summary = "根据ID查询任务")
    @GetMapping("/{id}")
    public Result<JobEntity> getById(@PathVariable Long id) {
        return Result.success(jobService.getById(id));
    }

    @Operation(summary = "创建任务")
    @PostMapping
    public Result<Long> create(@RequestBody JobCreateDTO dto) {
        return Result.success(jobService.create(dto));
    }

    @Operation(summary = "更新任务")
    @PutMapping
    public Result<Void> update(@RequestBody JobEntity entity) {
        jobService.update(entity);
        return Result.success();
    }

    @Operation(summary = "删除任务")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        jobService.delete(id);
        return Result.success();
    }

    @Operation(summary = "立即执行任务")
    @PostMapping("/{id}/execute")
    public Result<Void> execute(@PathVariable Long id) {
        jobService.execute(id);
        return Result.success();
    }

    @Operation(summary = "暂停任务")
    @PostMapping("/{id}/pause")
    public Result<Void> pause(@PathVariable Long id) {
        jobService.pause(id);
        return Result.success();
    }

    @Operation(summary = "恢复任务")
    @PostMapping("/{id}/resume")
    public Result<Void> resume(@PathVariable Long id) {
        jobService.resume(id);
        return Result.success();
    }
}
