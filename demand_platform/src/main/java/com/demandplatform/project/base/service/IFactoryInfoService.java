package com.demandplatform.project.base.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.demandplatform.project.base.domain.FactoryInfo;

import java.util.List;

/**
 * 项目归属 服务层
 *
 * @author shancf
 * @date 2022/03/02 09:47
 **/
public interface IFactoryInfoService {

    /**
     * 查询工厂信息
     *
     * @param factoryId 工厂信息ID
     * @return 工厂信息
     */
    public FactoryInfo selectFactoryInfoById(Long factoryId);

    /**
     * 获取工厂信息
     *
     * @param factoryInfo 工厂信息
     * @return 工厂信息集合
     */
    public List<FactoryInfo> selectFactoryInfoList(FactoryInfo factoryInfo);

    /**
     * 获取工厂信息(分页)
     *
     * @param page        分页信息
     * @param factoryInfo 工厂信息
     * @return 工厂信息集合
     */
    public IPage<FactoryInfo> selectFactoryInfoList(IPage<FactoryInfo> page, FactoryInfo factoryInfo);

    /**
     * 检查工厂信息是否重复
     *
     * @param factoryInfo
     * @return
     */
    public String checkFactoryInfoUnique(FactoryInfo factoryInfo);

    /**
     * 新增工厂信息
     *
     * @param factoryInfo 工厂信息
     * @return 结果
     */
    public int insertFactoryInfo(FactoryInfo factoryInfo);

    /**
     * 修改工厂信息
     *
     * @param factoryInfo 工厂信息
     * @return 结果
     */
    public int updateFactoryInfo(FactoryInfo factoryInfo);

    /**
     * 批量删除工厂信息
     *
     * @param factoryIds 需要删除的工厂信息ID
     * @return 结果
     */
    public int deleteFactoryInfoByIds(Long[] factoryIds);

    /**
     * 删除工厂信息
     *
     * @param factoryId 工厂信息ID
     * @return 结果
     */
    public int deleteFactoryInfoById(Long factoryId);

    /**
     * 根据角色id获取对应的工厂
     *
     * @param roleId
     * @return
     */
    public List<Long> selectFactoryIdListByRoleId(Long roleId);
}
