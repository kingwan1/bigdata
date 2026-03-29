package com.bigdata.scheduler.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.io.Serializable;

/**
 * 任务创建DTO
 *
 * @author bigdata
 * @since 1.0.0
 */
@Data
@Schema(description = "任务创建请求")
public class JobCreateDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank(message = "任务名称不能为空")
    @Schema(description = "任务名称")
    private String jobName;

    @Schema(description = "任务组")
    private String jobGroup;

    @NotBlank(message = "任务类型不能为空")
    @Schema(description = "任务类型：SQL, PYTHON, SHELL, FLINK, SPARK")
    private String jobType;

    @Schema(description = "执行器")
    private String executor;

    @Schema(description = "Cron表达式")
    private String cronExpression;

    @Schema(description = "执行参数（JSON格式）")
    private String jobParams;

    @Schema(description = "备注")
    private String remark;
}
