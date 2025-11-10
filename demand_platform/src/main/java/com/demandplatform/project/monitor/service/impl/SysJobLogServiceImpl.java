package com.demandplatform.project.monitor.service.impl;

import java.util.List;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.demandplatform.project.monitor.domain.SysJobLog;
import com.demandplatform.project.monitor.mapper.SysJobLogMapper;
import com.demandplatform.project.monitor.service.ISysJobLogService;

/**
 * 定时任务调度日志信息 服务层
 *
 * @author ruoyi
 */
@Service
public class SysJobLogServiceImpl extends ServiceImpl<SysJobLogMapper, SysJobLog> implements ISysJobLogService {
    @Autowired
    private SysJobLogMapper jobLogMapper;

    /**
     * 获取quartz调度器日志的计划任务
     *
     * @param jobLog 调度日志信息
     * @return 调度任务日志集合
     */
    @Override
    public List<SysJobLog> selectJobLogList(SysJobLog jobLog) {
        return jobLogMapper.selectJobLogList(jobLog);
    }

    /**
     * 获取quartz调度器日志的计划任务(分页)
     *
     * @param page   分页信息
     * @param jobLog 调度日志信息
     * @return 调度任务日志集合
     */
    @Override
    public IPage<SysJobLog> selectJobLogList(IPage<SysJobLog> page, SysJobLog jobLog) {
        return jobLogMapper.selectJobLogList(page, jobLog);
    }

}
