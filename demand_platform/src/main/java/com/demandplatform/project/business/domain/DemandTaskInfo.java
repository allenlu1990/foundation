package com.demandplatform.project.business.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.demandplatform.framework.aspectj.lang.annotation.Excel;
import com.demandplatform.framework.web.domain.BaseEntity;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * 需求任务信息对象 demand_task_info
 * 
 * @author shancf
 * @date 2023-01-05
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "demand_task_info")
public class DemandTaskInfo extends BaseEntity
{

    @TableId(type = IdType.AUTO)
    /** ID */
    private Long id;

    /** 工厂 */
    private Long factoryId;

    @Excel(name = "工厂")
    @TableField(exist = false)
    private String factoryName;

    /** 标准工序 */
    @Excel(name = "标准工序")
    private String procedureName;

    /** 工位 */
    @Excel(name = "工位")
    private String workStationName;

    /** 分类 */
    @Excel(name = "分类")
    private String category;

    /** 任务名称 */
    @Excel(name = "任务名称")
    private String taskName;

    /** 需求描述 */
    @Excel(name = "需求描述")
    private String demandDesc;

    /** 需求上线时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "需求上线时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date onlineTime;

    /** 需求文档计划时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "需求文档计划时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date demandPlanTime;

    /** 需求文档实际时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "需求文档实际时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date demandActualTime;

    /** 功能文档计划时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "功能文档计划时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date functionPlanTime;

    /** 功能文档实际时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "功能文档实际时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date functionActualTime;

    /** 功能测试计划时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "功能测试计划时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date testPlanTime;

    /** 功能测试实际时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "功能测试实际时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date testActualTime;

    /** 开发上线计划时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "开发上线计划时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date onlinePlanTime;

    /** 开发上线实际时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "开发上线实际时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date onlineActualTime;

    /** 任务状态 */
    private String status;

    @TableField(exist = false)
    private String createName;
    @TableField(exist = false)
    private String updateName;

}
