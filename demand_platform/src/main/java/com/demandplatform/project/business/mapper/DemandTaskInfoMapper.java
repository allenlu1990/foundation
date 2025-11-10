package com.demandplatform.project.business.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.demandplatform.project.business.domain.DemandTaskInfo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 需求任务信息Mapper接口
 * 
 * @author shancf
 * @date 2023-01-05
 */
public interface DemandTaskInfoMapper extends BaseMapper<DemandTaskInfo>
{
    /**
     * 查询需求任务信息
     * 
     * @param id 需求任务信息ID
     * @return 需求任务信息
     */
    DemandTaskInfo selectDemandTaskInfoById(Long id);

    /**
     * 查询需求任务信息列表(不分页)
     * 
     * @param demandTaskInfo 需求任务信息
     * @return 需求任务信息集合
     */
    List<DemandTaskInfo> selectDemandTaskInfoList(@Param("demandTaskInfo") DemandTaskInfo demandTaskInfo);

    /**
     * 查询需求任务信息列表(不分页)
     *
     * @param page    分页信息
     * @param demandTaskInfo 需求任务信息
     * @return 需求任务信息集合
     */
    IPage<DemandTaskInfo> selectDemandTaskInfoList(IPage<DemandTaskInfo> page, @Param("demandTaskInfo") DemandTaskInfo demandTaskInfo);

}
