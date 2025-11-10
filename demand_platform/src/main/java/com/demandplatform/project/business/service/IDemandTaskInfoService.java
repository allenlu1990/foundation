package com.demandplatform.project.business.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.demandplatform.project.business.domain.DemandTaskInfo;

import java.util.List;

/**
 * 需求任务信息Service接口
 * 
 * @author shancf
 * @date 2023-01-05
 */
public interface IDemandTaskInfoService extends IService<DemandTaskInfo>
{
    /**
     * 查询需求任务信息
     * 
     * @param id 需求任务信息ID
     * @return 需求任务信息
     */
    public DemandTaskInfo selectDemandTaskInfoById(Long id);

    /**
     * 查询需求任务信息列表(不分页)
     * 
     * @param demandTaskInfo 需求任务信息
     * @return 需求任务信息集合
     */
    public List<DemandTaskInfo> selectDemandTaskInfoList(DemandTaskInfo demandTaskInfo);

    /**
     * 查询需求任务信息列表(分页)
     *
     * @param page    分页信息
     * @param demandTaskInfo 需求任务信息
     * @return 需求任务信息集合
     */
    public IPage<DemandTaskInfo> selectDemandTaskInfoList(IPage<DemandTaskInfo> page, DemandTaskInfo demandTaskInfo);

    /**
     * 导入需求任务数据
     * @param dataList
     * @return
     */
    public String importData(List<DemandTaskInfo> dataList);
}
