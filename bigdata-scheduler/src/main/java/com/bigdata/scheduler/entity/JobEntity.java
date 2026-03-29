package com.bigdata.scheduler.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.bigdata.common.mybatis.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 任务实体
 *
 * @author bigdata
 * @since 1.0.0
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_job")
@Schema(description = "任务实体")
public class JobEntity extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 任务名称
     */
    @Schema(description = "任务名称")
    private String jobName;

    /**
     * 任务组
     */
    @Schema(description = "任务组")
    private String jobGroup;

    /**
     * 任务类型：SQL, PYTHON, SHELL, FLINK, SPARK
     */
    @Schema(description = "任务类型")
    private String jobType;

    /**
     * 执行器
     */
    @Schema(description = "执行器")
    private String executor;

    /**
     * Cron表达式
     */
    @Schema(description = "Cron表达式")
    private String cronExpression;

    /**
     * 执行参数（JSON格式）
     */
    @Schema(description = "执行参数")
    private String jobParams;

    /**
     * 任务状态：0停止，1运行，2暂停
     */
    @Schema(description = "任务状态")
    private Integer status;

    /**
     * 备注
     */
    @Schema(description = "备注")
    private String remark;
}
