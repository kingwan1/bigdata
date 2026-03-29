package com.bigdata.metadata.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bigdata.common.core.exception.BusinessException;
import com.bigdata.metadata.entity.DataSourceEntity;
import com.bigdata.metadata.mapper.DataSourceMapper;
import com.bigdata.metadata.service.DataSourceService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.List;

/**
 * 数据源服务实现
 *
 * @author bigdata
 * @since 1.0.0
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class DataSourceServiceImpl extends ServiceImpl<DataSourceMapper, DataSourceEntity> implements DataSourceService {

    @Override
    public List<DataSourceEntity> list() {
        return baseMapper.selectList(null);
    }

    @Override
    public DataSourceEntity getById(Long id) {
        DataSourceEntity entity = baseMapper.selectById(id);
        if (entity == null) {
            throw new BusinessException("数据源不存在");
        }
        return entity;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long create(DataSourceEntity entity) {
        log.info("创建数据源: {}", entity.getName());
        baseMapper.insert(entity);
        return entity.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(DataSourceEntity entity) {
        log.info("更新数据源: {}", entity.getId());
        baseMapper.updateById(entity);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Long id) {
        log.info("删除数据源: {}", id);
        baseMapper.deleteById(id);
    }

    @Override
    public boolean testConnection(Long id) {
        DataSourceEntity dataSource = getById(id);

        try {
            String url = buildJdbcUrl(dataSource);
            String driverClass = getDriverClass(dataSource.getType());

            Class.forName(driverClass);
            try (Connection conn = DriverManager.getConnection(
                    url, dataSource.getUsername(), dataSource.getPassword())) {
                return conn.isValid(5);
            }
        } catch (Exception e) {
            log.error("测试连接失败: {}", e.getMessage());
            throw new BusinessException("连接失败: " + e.getMessage());
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void syncMetadata(Long id) {
        log.info("同步元数据: {}", id);
        // TODO: 实现元数据同步逻辑
        // 1. 连接数据源
        // 2. 获取表结构信息
        // 3. 获取列信息
        // 4. 保存到元数据表
    }

    private String buildJdbcUrl(DataSourceEntity ds) {
        return switch (ds.getType().toUpperCase()) {
            case "MYSQL" -> String.format("jdbc:mysql://%s:%d/%s", ds.getHost(), ds.getPort(), ds.getDatabaseName());
            case "POSTGRESQL" -> String.format("jdbc:postgresql://%s:%d/%s", ds.getHost(), ds.getPort(), ds.getDatabaseName());
            case "ORACLE" -> String.format("jdbc:oracle:thin:@%s:%d:%s", ds.getHost(), ds.getPort(), ds.getDatabaseName());
            default -> throw new BusinessException("不支持的数据源类型: " + ds.getType());
        };
    }

    private String getDriverClass(String type) {
        return switch (type.toUpperCase()) {
            case "MYSQL" -> "com.mysql.cj.jdbc.Driver";
            case "POSTGRESQL" -> "org.postgresql.Driver";
            case "ORACLE" -> "oracle.jdbc.OracleDriver";
            default -> throw new BusinessException("不支持的数据源类型: " + type);
        };
    }
}
