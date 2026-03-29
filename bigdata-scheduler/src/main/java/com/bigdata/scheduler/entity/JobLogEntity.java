package com.bigdata.scheduler.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.bigdata.common.mybatis.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 任务执行日志实体
 *
 * @author bigdata
 * @since 1.0.0
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_job_log")
@Schema(description = "任务执行日志")
public class JobLogEntity extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 任务ID
     */
    @Schema(description = "任务ID")
    private Long jobId;

    /**
     * 任务名称
     */
    @Schema(description = "任务名称")
    private String jobName;

    /**
     * 执行开始时间
     */
    @Schema(description = "执行开始时间")
    private LocalDateTime startTime;

    /**
     * 执行结束时间
     */
    @Schema(description = "执行结束时间")
    private LocalDateTime endTime;

    /**
     * 执行耗时（毫秒）
     */
    @Schema(description = "执行耗时")
    private Long duration;

    /**
     * 执行状态：0失败，1成功
     */
    @Schema(description = "执行状态")
    private Integer status;

    /**
     * 执行结果
     */
    @Schema(description = "执行结果")
    private String result;

    /**
     * 错误信息
     */
    @Schema(description = "错误信息")
    private String errorMsg;
}
