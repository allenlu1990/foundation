package com.demandplatform.project.base.domain;

import com.demandplatform.framework.web.domain.BaseEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 工厂信息对象 base_factory_info
 *
 * @author shancf
 * @date 2022/03/01 16:26
 **/
@Data
@AllArgsConstructor
@NoArgsConstructor
public class FactoryInfo extends BaseEntity {

    /**
     * ID
     */
    private Long factoryId;

    /**
     * 工厂名称
     */
    private String factoryName;

    /**
     * 工厂编码
     */
    private String factoryCode;

    /**
     * 工厂对应部门ID
     */
    private Long deptId;

    /**
     * 工厂全称
     */
    private String factoryWholeName;

}