package com.demandplatform.project.monitor.mapper;

import java.util.List;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.demandplatform.project.monitor.domain.SysOperLog;
import org.apache.ibatis.annotations.Param;

/**
 * 操作日志 数据层
 *
 * @author ruoyi
 */
public interface SysOperLogMapper extends BaseMapper<SysOperLog> {

    /**
     * 查询系统操作日志集合
     *
     * @param operLog 操作日志对象
     * @return 操作日志集合
     */
    public List<SysOperLog> selectOperLogList(@Param("operLog") SysOperLog operLog);

    /**
     * 查询系统操作日志集合(分页)
     *
     * @param page    分页信息
     * @param operLog 操作日志对象
     * @return 操作日志集合
     */
    public IPage<SysOperLog> selectOperLogList(IPage<SysOperLog> page, @Param("operLog") SysOperLog operLog);

}
