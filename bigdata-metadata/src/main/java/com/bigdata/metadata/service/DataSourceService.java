package com.bigdata.metadata.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.bigdata.metadata.entity.DataSourceEntity;

import java.util.List;

/**
 * 数据源服务接口
 *
 * @author bigdata
 * @since 1.0.0
 */
public interface DataSourceService extends IService<DataSourceEntity> {

    /**
     * 获取所有数据源
     */
    List<DataSourceEntity> list();

    /**
     * 根据ID获取数据源
     */
    DataSourceEntity getById(Long id);

    /**
     * 创建数据源
     */
    Long create(DataSourceEntity entity);

    /**
     * 更新数据源
     */
    void update(DataSourceEntity entity);

    /**
     * 删除数据源
     */
    void delete(Long id);

    /**
     * 测试连接
     */
    boolean testConnection(Long id);

    /**
     * 同步元数据
     */
    void syncMetadata(Long id);
}
