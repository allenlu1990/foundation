package com.demandplatform.project.monitor.service.impl;

import java.util.List;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.demandplatform.project.monitor.domain.DayStatisticBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.demandplatform.project.monitor.domain.SysLogininfor;
import com.demandplatform.project.monitor.mapper.SysLogininforMapper;
import com.demandplatform.project.monitor.service.ISysLogininforService;

/**
 * 系统访问日志情况信息 服务层处理
 *
 * @author ruoyi
 */
@Service
public class SysLogininforServiceImpl extends ServiceImpl<SysLogininforMapper, SysLogininfor> implements ISysLogininforService {

    @Autowired
    private SysLogininforMapper logininforMapper;

    /**
     * 查询系统登录日志集合
     *
     * @param logininfor 访问日志对象
     * @return 登录记录集合
     */
    @Override
    public List<SysLogininfor> selectLogininforList(SysLogininfor logininfor) {
        return logininforMapper.selectLogininforList(logininfor);
    }

    /**
     * 查询系统登录日志集合(分页)
     *
     * @param page       分页信息
     * @param logininfor 访问日志对象
     * @return 登录记录集合
     */
    @Override
    public IPage<SysLogininfor> selectLogininforList(IPage<SysLogininfor> page, SysLogininfor logininfor) {
        return logininforMapper.selectLogininforList(page, logininfor);
    }

    /**
     * 按日期获取每天用户访问量
     * @param logininfor
     * @return
     */
    @Override
    public List<DayStatisticBean> countLoginNumberByDate(SysLogininfor logininfor) {
        return logininforMapper.countLoginNumberByDate(logininfor);
    }

    /**
     * 清空系统登录日志
     */
    @Override
    public void cleanLogininfor() {
        logininforMapper.delete(Wrappers.emptyWrapper());
    }
}
