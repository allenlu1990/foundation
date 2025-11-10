package com.demandplatform.project.business.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.demandplatform.common.exception.CustomException;
import com.demandplatform.common.utils.DateUtils;
import com.demandplatform.common.utils.SecurityUtils;
import com.demandplatform.common.utils.StringUtils;
import com.demandplatform.project.base.domain.FactoryInfo;
import com.demandplatform.project.base.service.IFactoryInfoService;
import com.demandplatform.project.business.domain.DemandTaskInfo;
import com.demandplatform.project.business.mapper.DemandTaskInfoMapper;
import com.demandplatform.project.business.service.IDemandTaskInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 需求任务信息Service业务层处理
 * 
 * @author shancf
 * @date 2023-01-05
 */
@Service
public class DemandTaskInfoServiceImpl extends ServiceImpl<DemandTaskInfoMapper, DemandTaskInfo> implements IDemandTaskInfoService
{
    @Autowired
    private DemandTaskInfoMapper demandTaskInfoMapper;
    @Autowired
    private IFactoryInfoService factoryInfoService;

    /**
     * 查询需求任务信息
     * 
     * @param id 需求任务信息ID
     * @return 需求任务信息
     */
    @Override
    public DemandTaskInfo selectDemandTaskInfoById(Long id)
    {
        return demandTaskInfoMapper.selectDemandTaskInfoById(id);
    }

    /**
     * 查询需求任务信息列表(不分页)
     * 
     * @param demandTaskInfo 需求任务信息
     * @return 需求任务信息
     */
    @Override
    public List<DemandTaskInfo> selectDemandTaskInfoList(DemandTaskInfo demandTaskInfo)
    {
        return demandTaskInfoMapper.selectDemandTaskInfoList(demandTaskInfo);
    }

    /**
     * 查询需求任务信息列表(分页)
     *
     * @param page    分页信息
     * @param demandTaskInfo 需求任务信息
     * @return 需求任务信息
     */
    @Override
    public IPage<DemandTaskInfo> selectDemandTaskInfoList(IPage<DemandTaskInfo> page, DemandTaskInfo demandTaskInfo)
    {
        return demandTaskInfoMapper.selectDemandTaskInfoList(page, demandTaskInfo);
    }

    /**
     * 导入需求任务数据
     * @param dataList
     * @return
     */
    public String importData(List<DemandTaskInfo> dataList) {
        if(StringUtils.isNull(dataList) || dataList.size() == 0){
            throw new CustomException("导入数据不能为空！");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        List<FactoryInfo> factoryInfoList = factoryInfoService.selectFactoryInfoList(new FactoryInfo());
        Map<String, Long> factoryMap = factoryInfoList.stream().collect(Collectors.toMap(FactoryInfo::getFactoryName, FactoryInfo::getFactoryId));

        for(DemandTaskInfo data:dataList){
            try {
                if (StringUtils.isNotEmpty(data.getFactoryName()) && factoryMap.get(data.getFactoryName()) != null) {
                    data.setFactoryId(factoryMap.get(data.getFactoryName()));
                    data.setCreateBy(SecurityUtils.getUsername());
                    data.setCreateTime(DateUtils.getNowDate());
                    demandTaskInfoMapper.insert(data);
                    successNum++;
                } else {
                    failureNum++;
                }

            }
            catch (Exception e) {
                e.printStackTrace();
                failureNum++;
            }
        }

        if (failureNum > 0 && successNum == 0) {
            failureMsg.insert(0, "很抱歉，导入失败！共 " + failureNum + " 条数据格式不正确");
            throw new CustomException(failureMsg.toString());
        } else if (failureNum == 0 && successNum > 0) {
            successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条");
        } else {
            successMsg.insert(0, "数据已导入完成！导入成功数据共 " + successNum + " 条，导入失败数据共 " + failureNum + " 条");
        }
        return successMsg.toString();
    }

}
