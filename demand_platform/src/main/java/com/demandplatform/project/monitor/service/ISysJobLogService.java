package com.demandplatform.project.monitor.service;

import java.util.List;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.demandplatform.project.monitor.domain.SysJobLog;

/**
 * 定时任务调度日志信息信息 服务层
 *
 * @author ruoyi
 */
public interface ISysJobLogService extends IService<SysJobLog> {
    /**
     * 获取quartz调度器日志的计划任务
     *
     * @param jobLog 调度日志信息
     * @return 调度任务日志集合
     */
    public List<SysJobLog> selectJobLogList(SysJobLog jobLog);

    /**
     * 获取quartz调度器日志的计划任务(分页)
     *
     * @param page   分页信息
     * @param jobLog 调度日志信息
     * @return 调度任务日志集合
     */
    public IPage<SysJobLog> selectJobLogList(IPage<SysJobLog> page, SysJobLog jobLog);
}
