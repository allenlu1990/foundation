package com.demandplatform.project.monitor.service;

import java.util.List;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.demandplatform.project.monitor.domain.DayStatisticBean;
import com.demandplatform.project.monitor.domain.SysLogininfor;

/**
 * 系统访问日志情况信息 服务层
 *
 * @author ruoyi
 */
public interface ISysLogininforService extends IService<SysLogininfor> {
    /**
     * 查询系统登录日志集合
     *
     * @param logininfor 访问日志对象
     * @return 登录记录集合
     */
    public List<SysLogininfor> selectLogininforList(SysLogininfor logininfor);

    /**
     * 查询系统登录日志集合(分页)
     *
     * @param page       分页信息
     * @param logininfor 访问日志对象
     * @return 登录记录集合
     */
    public IPage<SysLogininfor> selectLogininforList(IPage<SysLogininfor> page, SysLogininfor logininfor);

    /**
     * 按日期获取每天用户访问量
     * @param logininfor
     * @return
     */
    public List<DayStatisticBean> countLoginNumberByDate(SysLogininfor logininfor);

    /**
     * 清空系统登录日志
     */
    public void cleanLogininfor();
}
