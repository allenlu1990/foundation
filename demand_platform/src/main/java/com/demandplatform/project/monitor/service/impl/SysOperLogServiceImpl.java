package com.demandplatform.project.monitor.service.impl;

import java.util.List;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.demandplatform.project.monitor.domain.SysOperLog;
import com.demandplatform.project.monitor.mapper.SysOperLogMapper;
import com.demandplatform.project.monitor.service.ISysOperLogService;

/**
 * 操作日志 服务层处理
 *
 * @author ruoyi
 */
@Service
public class SysOperLogServiceImpl extends ServiceImpl<SysOperLogMapper, SysOperLog> implements ISysOperLogService {
    @Autowired
    private SysOperLogMapper operLogMapper;

    /**
     * 查询系统操作日志集合
     *
     * @param operLog 操作日志对象
     * @return 操作日志集合
     */
    @Override
    public List<SysOperLog> selectOperLogList(SysOperLog operLog) {
        return operLogMapper.selectOperLogList(operLog);
    }

    /**
     * 查询系统操作日志集合(分页)
     *
     * @param page    分页信息
     * @param operLog 操作日志对象
     * @return 操作日志集合
     */
    public IPage<SysOperLog> selectOperLogList(IPage<SysOperLog> page, SysOperLog operLog) {
        return operLogMapper.selectOperLogList(page, operLog);
    }

    /**
     * 清空操作日志
     */
    @Override
    public void cleanOperLog() {
        operLogMapper.delete(Wrappers.emptyWrapper());
    }
}
