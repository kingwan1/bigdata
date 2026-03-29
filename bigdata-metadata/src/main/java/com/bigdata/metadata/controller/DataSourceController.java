package com.bigdata.metadata.controller;

import com.bigdata.common.core.result.Result;
import com.bigdata.metadata.entity.DataSourceEntity;
import com.bigdata.metadata.service.DataSourceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 数据源控制器
 *
 * @author bigdata
 * @since 1.0.0
 */
@Tag(name = "数据源管理")
@RestController
@RequestMapping("/datasource")
@RequiredArgsConstructor
public class DataSourceController {

    private final DataSourceService dataSourceService;

    @Operation(summary = "获取所有数据源")
    @GetMapping("/list")
    public Result<List<DataSourceEntity>> list() {
        return Result.success(dataSourceService.list());
    }

    @Operation(summary = "根据ID查询数据源")
    @GetMapping("/{id}")
    public Result<DataSourceEntity> getById(@PathVariable Long id) {
        return Result.success(dataSourceService.getById(id));
    }

    @Operation(summary = "创建数据源")
    @PostMapping
    public Result<Long> create(@RequestBody DataSourceEntity entity) {
        return Result.success(dataSourceService.create(entity));
    }

    @Operation(summary = "更新数据源")
    @PutMapping
    public Result<Void> update(@RequestBody DataSourceEntity entity) {
        dataSourceService.update(entity);
        return Result.success();
    }

    @Operation(summary = "删除数据源")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        dataSourceService.delete(id);
        return Result.success();
    }

    @Operation(summary = "测试连接")
    @PostMapping("/{id}/test")
    public Result<Boolean> testConnection(@PathVariable Long id) {
        return Result.success(dataSourceService.testConnection(id));
    }

    @Operation(summary = "同步元数据")
    @PostMapping("/{id}/sync")
    public Result<Void> syncMetadata(@PathVariable Long id) {
        dataSourceService.syncMetadata(id);
        return Result.success();
    }
}
