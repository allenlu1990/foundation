package com.demandplatform.project.monitor.mapper;

import java.util.List;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.demandplatform.project.monitor.domain.SysJobLog;
import org.apache.ibatis.annotations.Param;

/**
 * 调度任务日志信息 数据层
 *
 * @author ruoyi
 */
public interface SysJobLogMapper extends BaseMapper<SysJobLog> {
    /**
     * 获取quartz调度器日志的计划任务
     *
     * @param jobLog 调度日志信息
     * @return 调度任务日志集合
     */
    public List<SysJobLog> selectJobLogList(@Param("jobLog") SysJobLog jobLog);

    /**
     * 获取quartz调度器日志的计划任务(分页)
     *
     * @param page   分页信息
     * @param jobLog 调度日志信息
     * @return 调度任务日志集合
     */
    public IPage<SysJobLog> selectJobLogList(IPage<SysJobLog> page, @Param("jobLog") SysJobLog jobLog);
}
