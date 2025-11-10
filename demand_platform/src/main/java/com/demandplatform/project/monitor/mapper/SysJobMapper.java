package com.demandplatform.project.monitor.mapper;

import java.util.List;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.demandplatform.project.monitor.domain.SysJob;
import org.apache.ibatis.annotations.Param;

/**
 * 调度任务信息 数据层
 *
 * @author ruoyi
 */
public interface SysJobMapper extends BaseMapper<SysJob> {
    /**
     * 查询调度任务日志集合
     *
     * @param job 调度信息
     * @return 操作日志集合
     */
    public List<SysJob> selectJobList(@Param("job") SysJob job);

    /**
     * 查询调度任务日志集合(分页)
     *
     * @param page 分页信息
     * @param job  调度信息
     * @return 操作日志集合
     */
    public IPage<SysJob> selectJobList(IPage<SysJob> page, @Param("job") SysJob job);
}
