package com.demandplatform.project.base.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.demandplatform.project.base.domain.FactoryInfo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 工厂信息 数据层
 *
 * @author shancf
 * @date 2022/03/02 10:40
 **/
public interface FactoryInfoMapper {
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
    public List<FactoryInfo> selectFactoryInfoList(@Param("factoryInfo") FactoryInfo factoryInfo);

    /**
     * 获取工厂信息(分页)
     *
     * @param page        分页信息
     * @param factoryInfo 工厂信息
     * @return 工厂信息集合
     */
    public IPage<FactoryInfo> selectFactoryInfoList(IPage<FactoryInfo> page, @Param("factoryInfo") FactoryInfo factoryInfo);

    /**
     * 检查工厂信息是否重复
     *
     * @param factoryInfo
     * @return
     */
    public FactoryInfo checkFactoryInfoUnique(FactoryInfo factoryInfo);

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
}
